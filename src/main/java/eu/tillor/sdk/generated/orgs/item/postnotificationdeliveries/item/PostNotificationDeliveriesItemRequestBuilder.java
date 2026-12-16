package eu.tillor.sdk.generated.orgs.item.postnotificationdeliveries.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.postnotificationdeliveries.item.pdfpreview.PdfPreviewRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/post-notification-deliveries/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PostNotificationDeliveriesItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The pdfPreview property
     * @return a {@link PdfPreviewRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PdfPreviewRequestBuilder pdfPreview() {
        return new PdfPreviewRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link PostNotificationDeliveriesItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PostNotificationDeliveriesItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/post-notification-deliveries/{id}", pathParameters);
    }
    /**
     * Instantiates a new {@link PostNotificationDeliveriesItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PostNotificationDeliveriesItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/post-notification-deliveries/{id}", rawUrl);
    }
}
