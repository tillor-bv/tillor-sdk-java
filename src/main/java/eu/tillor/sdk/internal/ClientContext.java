package eu.tillor.sdk.internal;

import com.microsoft.kiota.ApiException;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.MultipartBody;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.http.middleware.options.HeadersInspectionOption;
import com.microsoft.kiota.http.middleware.options.RedirectHandlerOption;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.FileInput;
import eu.tillor.sdk.Page;
import eu.tillor.sdk.PageIterable;
import eu.tillor.sdk.PaginationInfo;
import eu.tillor.sdk.RequestOptions;
import eu.tillor.sdk.TillorApiException;
import eu.tillor.sdk.TillorConfigurationException;
import eu.tillor.sdk.TillorCredentials;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

/** Internal: what a client instance shares with its resources: transport, organization, credentials. */
public final class ClientContext {
    /** Describes one operation for the runtime; the generated resources pass it. */
    public record Operation(String key, String method, boolean orgScoped, boolean idempotent, String[] placeholders, String organizationPlaceholder) {}

    /** Runs a Kiota builder method with the SDK's request configuration (headers and the request context). */
    @FunctionalInterface
    public interface Call<B, R> {
        R run(B builder, Consumer<BaseRequestConfiguration> configure);
    }

    /** A new query object filled in by the caller's lambda. */
    public static <Q extends TillorQuery> Q query(Q query, Consumer<Q> options) {
        if (options != null) options.accept(query);
        return query;
    }

    private final RequestAdapter adapter;
    private final String organizationId;
    private final TillorCredentials credentials;
    private final Map<String, Object> resources = new ConcurrentHashMap<>();

    public ClientContext(RequestAdapter adapter, String organizationId, TillorCredentials credentials) {
        this.adapter = adapter;
        this.organizationId = organizationId;
        this.credentials = credentials;
    }

    public RequestAdapter adapter() { return adapter; }
    public String organizationId() { return organizationId; }
    public TillorCredentials credentials() { return credentials; }

    @SuppressWarnings("unchecked")
    public <T> T resource(String name, Function<ClientContext, T> create) {
        return (T) resources.computeIfAbsent(name, n -> create.apply(this));
    }

    /** Builds Kiota's MultipartBody from form fields; a FileInput is sent as a file, other values as text. */
    public static MultipartBody multipart(Map<String, ?> input) {
        MultipartBody body = new MultipartBody();
        input.forEach((name, value) -> {
            if (value == null) return;
            if (value instanceof FileInput f) {
                body.addOrReplacePart(name, f.contentType() == null ? "application/octet-stream" : f.contentType(), new ByteArrayInputStream(f.content()), f.fileName());
            } else if (value instanceof byte[] bytes) {
                body.addOrReplacePart(name, "application/octet-stream", new ByteArrayInputStream(bytes), name);
            } else if (value instanceof InputStream stream) {
                body.addOrReplacePart(name, "application/octet-stream", stream, name);
            } else {
                body.addOrReplacePart(name, "text/plain", String.valueOf(value));
            }
        });
        return body;
    }

    /** Sends a request the API answers with a redirect and returns the file at its Location (OkHttp follows it). */
    public InputStream file(RequestInformation info, HashMap<String, ParsableFactory<? extends Parsable>> errorMapping) {
        InputStream stream = adapter.sendPrimitive(info, errorMapping, InputStream.class);
        return stream == null ? InputStream.nullInputStream() : stream;
    }

    /**
     * Sends the request without following its redirect and returns the URL it points at (a page for a browser).
     * An error status throws as usual; an answer without a redirect throws too.
     */
    public String location(RequestInformation info, HashMap<String, ParsableFactory<? extends Parsable>> errorMapping) {
        HeadersInspectionOption headers = new HeadersInspectionOption(false, true);
        info.addRequestOptions(List.<com.microsoft.kiota.RequestOption>of(new RedirectHandlerOption(RedirectHandlerOption.DEFAULT_MAX_REDIRECTS, response -> false), headers));
        String location;
        try {
            adapter.sendPrimitive(info, errorMapping, Void.class);
            location = first(headers.getResponseHeaders(), "Location");
        } catch (ApiException e) {
            location = e.getResponseStatusCode() >= 300 && e.getResponseStatusCode() < 400 ? first(e.getResponseHeaders(), "Location") : null;
            if (location == null) throw e;
        }
        if (location == null) throw new ApiException("The API answered without the redirect this operation returns.");
        try {
            return info.getUri().resolve(location).toString();
        } catch (java.net.URISyntaxException e) {
            throw new ApiException("The API redirected to an invalid URL: " + location, e);
        }
    }

    private static String first(Map<String, java.util.Set<String>> headers, String name) {
        for (Map.Entry<String, java.util.Set<String>> e : headers.entrySet()) {
            if (!e.getKey().equalsIgnoreCase(name)) continue;
            for (String v : e.getValue()) if (v != null && !v.isEmpty()) return v;
        }
        return null;
    }

    /** An error mapping from status code and factory pairs, as the generated builders build it. */
    @SuppressWarnings("unchecked")
    public static HashMap<String, ParsableFactory<? extends Parsable>> errors(Object... pairs) {
        HashMap<String, ParsableFactory<? extends Parsable>> map = new HashMap<>();
        for (int i = 0; i < pairs.length; i += 2) map.put((String) pairs[i], (ParsableFactory<? extends Parsable>) pairs[i + 1]);
        return map;
    }

    public <B, R> R send(Operation op, String[] pathValues, BiFunction<RequestAdapter, HashMap<String, Object>, B> build, Call<B, R> call, TillorQuery query, RequestOptions request) {
        return send(op, pathValues, build, call, query, request, null);
    }

    private <B, R> R send(Operation op, String[] pathValues, BiFunction<RequestAdapter, HashMap<String, Object>, B> build, Call<B, R> call, TillorQuery query, RequestOptions request, Integer page) {
        RequestOptions r = request == null ? RequestOptions.NONE : request;
        String org = null;
        if (op.orgScoped()) {
            org = r.organization() != null ? r.organization() : organizationId;
            if (org == null || org.isEmpty()) {
                throw new TillorConfigurationException(op.key() + " needs an organization. Call Tillor.builder().organization(\"<id or slug>\"), "
                        + "tillor.organization(\"<id or slug>\"), or pass RequestOptions.builder().organization(...).");
            }
        }
        HashMap<String, Object> pathParameters = new HashMap<>();
        pathParameters.put("baseurl", adapter.getBaseUrl());
        if (op.organizationPlaceholder() != null) pathParameters.put(op.organizationPlaceholder(), org);
        for (int i = 0; i < op.placeholders().length; i++) {
            if (pathValues[i] == null || pathValues[i].isEmpty()) throw new TillorConfigurationException(op.key() + ": path parameter " + op.placeholders()[i] + " is empty");
            pathParameters.put(op.placeholders()[i], pathValues[i]);
        }
        Map<String, String> headers = new HashMap<>(r.headers() == null ? Map.of() : r.headers());
        if (r.idempotencyKey() != null) headers.put("Idempotency-Key", r.idempotencyKey());
        boolean retryable = op.idempotent() || headers.keySet().stream().anyMatch(h -> h.equalsIgnoreCase("Idempotency-Key"));
        LinkedHashMap<String, Object> params = query == null ? new LinkedHashMap<>() : query.toQueryMap();
        if (page != null) params.put("page", page);
        String queryString = QueryString.encode(op.key(), params);
        RequestContext ctx = new RequestContext(op.method(), org, retryable, credentials, r.timeout(), r.maxRetries(), queryString);
        Consumer<BaseRequestConfiguration> configure = c -> {
            headers.forEach((k, v) -> c.headers.add(k, v));
            c.options.add(ctx);
        };
        try {
            return call.run(build.apply(adapter, pathParameters), configure);
        } catch (RuntimeException e) {
            for (Throwable t = e; t != null; t = t.getCause()) {
                if (t instanceof TillorInterceptor.TillorConnectionIOException io) throw io.error();
            }
            throw TillorApiException.from(e, org);
        }
    }

    public <B, R, T> Page<T> page(Operation op, String[] pathValues, BiFunction<RequestAdapter, HashMap<String, Object>, B> build, Call<B, R> call,
                                  Function<R, List<T>> items, Function<R, Object> meta, TillorQuery query, RequestOptions request) {
        return load(op, pathValues, build, call, items, meta, query, request, null);
    }

    private <B, R, T> Page<T> load(Operation op, String[] pathValues, BiFunction<RequestAdapter, HashMap<String, Object>, B> build, Call<B, R> call,
                                   Function<R, List<T>> items, Function<R, Object> meta, TillorQuery query, RequestOptions request, Integer page) {
        R response = send(op, pathValues, build, call, query, request, page);
        return new Page<>(response == null ? List.of() : items.apply(response), PaginationInfo.from(response == null ? null : meta.apply(response)),
                p -> load(op, pathValues, build, call, items, meta, query, request, p));
    }

    public <B, R, T> PageIterable<T> iterate(Operation op, String[] pathValues, BiFunction<RequestAdapter, HashMap<String, Object>, B> build, Call<B, R> call,
                                             Function<R, List<T>> items, Function<R, Object> meta, TillorQuery query, RequestOptions request) {
        return new PageIterable<>(() -> page(op, pathValues, build, call, items, meta, query, request));
    }
}
