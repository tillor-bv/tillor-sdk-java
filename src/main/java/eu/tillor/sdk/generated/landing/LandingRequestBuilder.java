package eu.tillor.sdk.generated.landing;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.landing.contact.ContactRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /landing
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LandingRequestBuilder extends BaseRequestBuilder {
    /**
     * The contact property
     * @return a {@link ContactRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ContactRequestBuilder contact() {
        return new ContactRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link LandingRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public LandingRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/landing", pathParameters);
    }
    /**
     * Instantiates a new {@link LandingRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public LandingRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/landing", rawUrl);
    }
}
