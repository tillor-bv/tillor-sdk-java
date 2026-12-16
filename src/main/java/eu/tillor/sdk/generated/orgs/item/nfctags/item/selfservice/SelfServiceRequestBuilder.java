package eu.tillor.sdk.generated.orgs.item.nfctags.item.selfservice;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.selfservice.blocked.BlockedRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tags/{-id}/self-service
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SelfServiceRequestBuilder extends BaseRequestBuilder {
    /**
     * The blocked property
     * @return a {@link BlockedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BlockedRequestBuilder blocked() {
        return new BlockedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link SelfServiceRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SelfServiceRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}/self-service", pathParameters);
    }
    /**
     * Instantiates a new {@link SelfServiceRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SelfServiceRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}/self-service", rawUrl);
    }
}
