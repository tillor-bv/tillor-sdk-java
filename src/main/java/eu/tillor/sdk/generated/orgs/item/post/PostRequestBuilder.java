package eu.tillor.sdk.generated.orgs.item.post;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.post.registeredquote.RegisteredQuoteRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/post
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PostRequestBuilder extends BaseRequestBuilder {
    /**
     * The registeredQuote property
     * @return a {@link RegisteredQuoteRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RegisteredQuoteRequestBuilder registeredQuote() {
        return new RegisteredQuoteRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link PostRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PostRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/post", pathParameters);
    }
    /**
     * Instantiates a new {@link PostRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PostRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/post", rawUrl);
    }
}
