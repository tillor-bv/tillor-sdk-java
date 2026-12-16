package eu.tillor.sdk.generated.orgs.item.emailnotificationdeliveries.item.attachments.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.emailnotificationdeliveries.item.attachments.item.url.UrlRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/email-notification-deliveries/{id}/attachments/{index}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithIndexItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The url property
     * @return a {@link UrlRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UrlRequestBuilder url() {
        return new UrlRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithIndexItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithIndexItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/email-notification-deliveries/{id}/attachments/{index}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithIndexItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithIndexItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/email-notification-deliveries/{id}/attachments/{index}", rawUrl);
    }
}
