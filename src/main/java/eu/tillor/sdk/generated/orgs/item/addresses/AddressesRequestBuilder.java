package eu.tillor.sdk.generated.orgs.item.addresses;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.addresses.suggestions.SuggestionsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/addresses
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AddressesRequestBuilder extends BaseRequestBuilder {
    /**
     * The suggestions property
     * @return a {@link SuggestionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SuggestionsRequestBuilder suggestions() {
        return new SuggestionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link AddressesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AddressesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/addresses", pathParameters);
    }
    /**
     * Instantiates a new {@link AddressesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AddressesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/addresses", rawUrl);
    }
}
