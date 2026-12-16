package eu.tillor.sdk.generated.orgs.item.audit.entries.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.audit.entries.item.integrity.IntegrityRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/audit/entries/{auditLogId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithAuditLogItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The integrity property
     * @return a {@link IntegrityRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntegrityRequestBuilder integrity() {
        return new IntegrityRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithAuditLogItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithAuditLogItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/audit/entries/{auditLogId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithAuditLogItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithAuditLogItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/audit/entries/{auditLogId}", rawUrl);
    }
}
