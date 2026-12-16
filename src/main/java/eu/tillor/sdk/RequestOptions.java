package eu.tillor.sdk;

import java.time.Duration;
import java.util.Map;

/**
 * Per-call settings, the optional last argument of every method. Build with {@code RequestOptions.builder()}.
 *
 * @param timeout        timeout per attempt, overriding the client's
 * @param maxRetries     retries for this call, overriding the client's
 * @param idempotencyKey sent as {@code Idempotency-Key}; makes a POST or PATCH retryable. The Tillor API does not
 *                       dedupe on this header today, so only pass it for calls that are safe to repeat.
 * @param headers        extra request headers
 * @param organization   organization (id or slug) for this call, overriding the client's
 */
public record RequestOptions(Duration timeout, Integer maxRetries, String idempotencyKey, Map<String, String> headers, String organization) {
    public static final RequestOptions NONE = new RequestOptions(null, null, null, Map.of(), null);

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private Duration timeout;
        private Integer maxRetries;
        private String idempotencyKey;
        private Map<String, String> headers = Map.of();
        private String organization;

        public Builder timeout(Duration timeout) { this.timeout = timeout; return this; }
        public Builder maxRetries(int maxRetries) { this.maxRetries = maxRetries; return this; }
        public Builder idempotencyKey(String key) { this.idempotencyKey = key; return this; }
        public Builder headers(Map<String, String> headers) { this.headers = Map.copyOf(headers); return this; }
        public Builder organization(String organization) { this.organization = organization; return this; }
        public RequestOptions build() { return new RequestOptions(timeout, maxRetries, idempotencyKey, headers, organization); }
    }
}
