package eu.tillor.sdk.generated.orgs.item.nfctags.item.assign;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.assign.item.WithCustomerItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tags/{-id}/assign
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AssignRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.nfcTags.item.assign.item collection
     * @param customerId Unique identifier of the item
     * @return a {@link WithCustomerItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithCustomerItemRequestBuilder byCustomerId(@jakarta.annotation.Nonnull final String customerId) {
        Objects.requireNonNull(customerId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("customerId", customerId);
        return new WithCustomerItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AssignRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AssignRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}/assign", pathParameters);
    }
    /**
     * Instantiates a new {@link AssignRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AssignRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}/assign", rawUrl);
    }
}
