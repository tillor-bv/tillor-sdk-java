package eu.tillor.sdk.generated.orgs.item.audit.entries;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.audit.entries.item.WithAuditLogItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/audit/entries
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EntriesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.audit.entries.item collection
     * @param auditLogId Unique identifier of the item
     * @return a {@link WithAuditLogItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithAuditLogItemRequestBuilder byAuditLogId(@jakarta.annotation.Nonnull final String auditLogId) {
        Objects.requireNonNull(auditLogId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("auditLogId", auditLogId);
        return new WithAuditLogItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link EntriesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EntriesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/audit/entries", pathParameters);
    }
    /**
     * Instantiates a new {@link EntriesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EntriesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/audit/entries", rawUrl);
    }
}
