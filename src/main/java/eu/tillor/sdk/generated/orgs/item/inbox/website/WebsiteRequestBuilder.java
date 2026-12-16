package eu.tillor.sdk.generated.orgs.item.inbox.website;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.inbox.website.embed.EmbedRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/inbox/website
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WebsiteRequestBuilder extends BaseRequestBuilder {
    /**
     * The embed property
     * @return a {@link EmbedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EmbedRequestBuilder embed() {
        return new EmbedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WebsiteRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WebsiteRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/website", pathParameters);
    }
    /**
     * Instantiates a new {@link WebsiteRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WebsiteRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/website", rawUrl);
    }
}
