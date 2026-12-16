package eu.tillor.sdk.internal;

import eu.tillor.sdk.AccessToken;
import eu.tillor.sdk.CredentialProvider;
import eu.tillor.sdk.RetryOptions;
import eu.tillor.sdk.TillorConnectionException;
import eu.tillor.sdk.TillorCredentials;
import eu.tillor.sdk.TillorException;
import eu.tillor.sdk.TillorHooks;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Auth, User-Agent, timeouts, retries with backoff and hooks, as one OkHttp interceptor.
 * Holds no per-tenant state except the token cache, so one tenant's 429 never delays another.
 */
public final class TillorInterceptor implements Interceptor {
    private static final Set<Integer> RETRY_STATUS = Set.of(429, 500, 502, 503, 504);
    private final RetryOptions retry;
    private final Duration timeout;
    private final String userAgent;
    private final TillorHooks hooks;
    private final Map<CredentialProvider, Map<String, CompletableFuture<AccessToken>>> tokens = new WeakHashMap<>();

    private final okhttp3.HttpUrl apiBase;

    public TillorInterceptor(RetryOptions retry, Duration timeout, String userAgent, TillorHooks hooks, String apiBase) {
        this.apiBase = okhttp3.HttpUrl.get(apiBase);
        this.retry = retry;
        this.timeout = timeout;
        this.userAgent = userAgent;
        this.hooks = hooks;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request original = chain.request();
        RequestContext ctx = original.tag(RequestContext.class);
        // RedirectHandler sends every hop through here: only the API's own origin gets credentials.
        okhttp3.HttpUrl target = original.url();
        boolean trusted = target.scheme().equals(apiBase.scheme()) && target.host().equalsIgnoreCase(apiBase.host()) && target.port() == apiBase.port();
        // The SDK writes the query itself (Kiota cannot write deepObject); a redirect's own URL is left as it is.
        if (ctx != null && ctx.query() != null && trusted && target.encodedQuery() == null) {
            original = original.newBuilder().url(target.newBuilder().encodedQuery(ctx.query()).build()).build();
        }
        String method = original.method();
        String url = original.url().toString();
        String org = ctx == null ? null : ctx.organizationId();
        int maxRetries = ctx != null && ctx.retryable() ? (ctx.maxRetries() != null ? ctx.maxRetries() : retry.maxRetries()) : 0;
        Duration attemptTimeout = ctx != null && ctx.timeout() != null ? ctx.timeout() : timeout;
        int ms = (int) Math.min(Integer.MAX_VALUE, attemptTimeout.toMillis());
        Chain timed = chain.withConnectTimeout(ms, TimeUnit.MILLISECONDS).withReadTimeout(ms, TimeUnit.MILLISECONDS).withWriteTimeout(ms, TimeUnit.MILLISECONDS);
        boolean refreshed = false;

        for (int attempt = 0; ; attempt++) {
            Request.Builder builder = original.newBuilder().header("User-Agent", userAgent);
            if (ctx != null && trusted) authenticate(builder, ctx, refreshed);
            else if (!trusted) builder.removeHeader("x-api-key").removeHeader("Authorization");
            Request request = builder.build();
            int a = attempt;
            safely(() -> hooks.onRequest(new TillorHooks.RequestEvent(method, url, org, a)));
            Instant started = Instant.now();
            Response response;
            try {
                response = timed.proceed(request);
            } catch (IOException e) {
                boolean timedOut = e instanceof SocketTimeoutException || (e instanceof InterruptedIOException && "timeout".equals(e.getMessage()));
                if (attempt < maxRetries) {
                    Duration delay = backoff(attempt);
                    safely(() -> hooks.onRetry(new TillorHooks.RetryEvent(method, url, org, a, delay, timedOut ? "timeout" : "network error")));
                    sleep(delay);
                    continue;
                }
                throw new TillorConnectionIOException(new TillorConnectionException(
                        method + " " + url + ": " + (timedOut ? "timed out after " + ms + " ms" : e.getMessage()), e, org, timedOut));
            }
            int status = response.code();
            safely(() -> hooks.onResponse(new TillorHooks.ResponseEvent(method, url, org, a, status, Duration.between(started, Instant.now()))));

            if (status == 401 && trusted && ctx != null && ctx.credentials().provider() != null && ctx.credentials().accessToken() == null && !refreshed) {
                refreshed = true;
                response.close();
                attempt--;
                continue;
            }
            if (RETRY_STATUS.contains(status) && attempt < maxRetries) {
                Duration retryAfter = RetryAfter.parse(response.header("Retry-After"));
                if (retryAfter != null && retryAfter.compareTo(retry.maxRetryAfter()) > 0) return response;
                Duration delay = retryAfter != null ? retryAfter : backoff(attempt);
                safely(() -> hooks.onRetry(new TillorHooks.RetryEvent(method, url, org, a, delay, "HTTP " + status)));
                response.close();
                sleep(delay);
                continue;
            }
            return response;
        }
    }

    private Duration backoff(int attempt) {
        double cap = Math.min(retry.maxDelay().toMillis(), retry.baseDelay().toMillis() * Math.pow(2, attempt));
        return Duration.ofMillis((long) (ThreadLocalRandom.current().nextDouble() * cap));
    }

    private static void sleep(Duration delay) throws IOException {
        try {
            Thread.sleep(delay.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted while waiting to retry");
        }
    }

    private void authenticate(Request.Builder builder, RequestContext ctx, boolean forceRefresh) throws IOException {
        TillorCredentials c = ctx.credentials();
        builder.removeHeader("x-api-key").removeHeader("Authorization");
        if (c.accessToken() != null) builder.header("Authorization", "Bearer " + c.accessToken());
        else if (c.provider() != null) builder.header("Authorization", "Bearer " + token(c.provider(), ctx.organizationId(), forceRefresh));
        else if (c.apiKey() != null) builder.header("x-api-key", c.apiKey());
    }

    /** Cached per provider and organization; concurrent callers share one fetch. */
    private String token(CredentialProvider provider, String organizationId, boolean forceRefresh) throws IOException {
        Map<String, CompletableFuture<AccessToken>> perOrg;
        synchronized (tokens) {
            perOrg = tokens.computeIfAbsent(provider, p -> new ConcurrentHashMap<>());
        }
        String key = organizationId == null ? "" : organizationId;
        CompletableFuture<AccessToken> cached = perOrg.get(key);
        if (cached != null && !forceRefresh) {
            try {
                AccessToken t = cached.get();
                if (t.expiresAt() == null || t.expiresAt().minusSeconds(30).isAfter(Instant.now())) return t.token();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted while waiting for a token");
            } catch (ExecutionException ignored) {
                // Fetch again below.
            }
        }
        boolean refresh = forceRefresh || cached != null;
        CompletableFuture<AccessToken> fresh = new CompletableFuture<>();
        perOrg.put(key, fresh);
        try {
            AccessToken t = provider.get(organizationId, refresh);
            fresh.complete(t);
            return t.token();
        } catch (Exception e) {
            perOrg.remove(key, fresh);
            fresh.completeExceptionally(e);
            throw new TillorConnectionIOException(new TillorException("credential provider failed for " + organizationId, e));
        }
    }

    private static void safely(Runnable r) {
        try {
            r.run();
        } catch (RuntimeException ignored) {
            // A failing hook must not fail the request.
        }
    }

    /** Carries an SDK exception through OkHttp, which only lets IOExceptions out of an interceptor. */
    public static final class TillorConnectionIOException extends IOException {
        private final TillorException error;

        TillorConnectionIOException(TillorException error) {
            super(error.getMessage(), error);
            this.error = error;
        }

        public TillorException error() {
            return error;
        }
    }
}
