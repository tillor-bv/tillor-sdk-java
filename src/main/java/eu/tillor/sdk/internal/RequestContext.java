package eu.tillor.sdk.internal;

import com.microsoft.kiota.RequestOption;
import eu.tillor.sdk.TillorCredentials;
import java.time.Duration;

/**
 * Per-call settings the facade hands to the transport as a Kiota request option (an OkHttp request tag).
 * {@code query} is the encoded query string the SDK wrote itself; the interceptor puts it on the API request.
 */
public record RequestContext(String method, String organizationId, boolean retryable, TillorCredentials credentials, Duration timeout, Integer maxRetries, String query)
        implements RequestOption {
    @Override
    @SuppressWarnings("unchecked")
    public <T extends RequestOption> Class<T> getType() {
        return (Class<T>) RequestContext.class;
    }
}
