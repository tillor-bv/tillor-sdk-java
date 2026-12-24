package eu.tillor.sdk;

import com.microsoft.kiota.authentication.AnonymousAuthenticationProvider;
import com.microsoft.kiota.bundle.DefaultRequestAdapter;
import com.microsoft.kiota.http.KiotaClientFactory;
import com.microsoft.kiota.http.middleware.ParametersNameDecodingHandler;
import com.microsoft.kiota.http.middleware.HeadersInspectionHandler;
import com.microsoft.kiota.http.middleware.RedirectHandler;
import eu.tillor.sdk.internal.ClientContext;
import eu.tillor.sdk.internal.TillorInterceptor;
import eu.tillor.sdk.resources.TillorResources;
import java.time.Duration;
import java.util.Objects;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/**
 * The Tillor API client. Build it once and share it (it is thread-safe): {@link #organization(String)} returns a
 * light, immutable copy bound to another organization that reuses the same connections and settings.
 *
 * <pre>{@code
 * Tillor tillor = Tillor.builder().apiKey(System.getenv("TILLOR_API_KEY")).organization("camping-de-vlasaard").build();
 * Page<Customer> page = tillor.customers().page(q -> q.search = "jan");
 * }</pre>
 */
public final class Tillor extends TillorResources {
    public static final String DEFAULT_BASE_URL = "https://api.tillor.eu";
    public static final String VERSION = "0.12.1";

    private Tillor(ClientContext ctx) {
        super(ctx);
    }

    ClientContext context() {
        return ctx;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** The organization this client calls by default, or null. */
    public String getOrganizationId() {
        return ctx.organizationId();
    }

    /**
     * A client bound to {@code organization} (id or slug). It shares this client's connections, retries, timeouts
     * and hooks. Never changes this client.
     */
    public Tillor organization(String organization) {
        return organization(organization, null);
    }

    /** A client bound to {@code organization} (id or slug) that calls with {@code credentials}, e.g. a tenant's token. */
    public Tillor organization(String organization, TillorCredentials credentials) {
        if (organization == null || organization.isEmpty()) throw new TillorConfigurationException("organization(id) needs an id or slug.");
        return new Tillor(new ClientContext(ctx.adapter(), organization, credentials == null || credentials.isEmpty() ? ctx.credentials() : credentials));
    }

    public static final class Builder {
        private String apiKey;
        private String accessToken;
        private CredentialProvider credentials;
        private String organization;
        private String baseUrl = DEFAULT_BASE_URL;
        private Duration timeout = Duration.ofSeconds(30);
        private RetryOptions retry = RetryOptions.DEFAULT;
        private TillorHooks hooks = TillorHooks.NONE;
        private String appInfo;
        private OkHttpClient httpClient;

        /** An API key, sent as {@code x-api-key}. */
        public Builder apiKey(String apiKey) { this.apiKey = apiKey; return this; }
        /** A fixed OAuth access token, sent as {@code Authorization: Bearer}. */
        public Builder accessToken(String accessToken) { this.accessToken = accessToken; return this; }
        /** A callback that returns the access token for an organization. */
        public Builder credentials(CredentialProvider credentials) { this.credentials = credentials; return this; }
        /** Default organization for organization calls: its id or its slug. */
        public Builder organization(String organization) { this.organization = organization; return this; }
        /** Default https://api.tillor.eu. A base with a path works too, e.g. https://tillor.eu/api; a trailing slash is ignored. */
        public Builder baseUrl(String baseUrl) { this.baseUrl = baseUrl; return this; }
        /** Timeout per attempt (connect, read and write). Default 30 s. */
        public Builder timeout(Duration timeout) { this.timeout = timeout; return this; }
        /** Retries for 429, 5xx and network errors on idempotent calls. */
        public Builder retry(RetryOptions retry) { this.retry = retry; return this; }
        /** Observe requests, responses and retries. */
        public Builder hooks(TillorHooks hooks) { this.hooks = hooks; return this; }
        /** Your app's name and version, appended to the User-Agent, e.g. {@code my-app/1.2.0}. */
        public Builder appInfo(String appInfo) { this.appInfo = appInfo; return this; }
        /** Share an existing OkHttpClient's connection pool and dispatcher; the SDK adds its interceptors to a copy. */
        public Builder httpClient(OkHttpClient httpClient) { this.httpClient = httpClient; return this; }

        public Tillor build() {
            TillorCredentials creds = new TillorCredentials(apiKey, accessToken, credentials);
            if (creds.isEmpty()) throw new TillorConfigurationException("Set apiKey, accessToken or credentials on Tillor.builder().");
            String ua = "tillor-sdk-java/" + VERSION + " java/" + System.getProperty("java.version") + (appInfo == null ? "" : " " + appInfo);
            String base = normalizeBaseUrl(baseUrl);
            Interceptor[] interceptors = {new ParametersNameDecodingHandler(), new HeadersInspectionHandler(), new RedirectHandler(), new TillorInterceptor(retry, timeout, ua, hooks, base)};
            OkHttpClient.Builder http = httpClient == null ? KiotaClientFactory.create(interceptors) : httpClient.newBuilder();
            if (httpClient != null) for (Interceptor i : interceptors) http.addInterceptor(i);
            // RedirectHandler follows redirects and keeps credentials on the API host; OkHttp's own would not.
            http.followRedirects(false).followSslRedirects(false);
            http.callTimeout(Duration.ZERO);
            DefaultRequestAdapter adapter = new DefaultRequestAdapter(new AnonymousAuthenticationProvider(), null, null, http.build());
            adapter.setBaseUrl(base);
            return new Tillor(new ClientContext(adapter, organization, creds));
        }

        static String normalizeBaseUrl(String baseUrl) {
            String base = baseUrl == null ? "" : baseUrl.trim().replaceAll("/+$", "");
            okhttp3.HttpUrl url = okhttp3.HttpUrl.parse(base);
            if (url == null || url.encodedQuery() != null || url.encodedFragment() != null) {
                throw new TillorConfigurationException("baseUrl must be an http(s) URL without query, like https://api.tillor.eu or https://tillor.eu/api; got " + baseUrl);
            }
            // The API root as given; only the bare tillor.eu site gets the /api it serves the API under.
            boolean site = url.host().equals("tillor.eu") || url.host().equals("www.tillor.eu");
            return site && "/".equals(url.encodedPath()) ? base + "/api" : base;
        }
    }
}
