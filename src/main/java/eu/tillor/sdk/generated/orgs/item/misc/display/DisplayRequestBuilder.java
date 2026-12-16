package eu.tillor.sdk.generated.orgs.item.misc.display;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.misc.display.current.CurrentRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.misc.display.sendimage.SendImageRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.misc.display.sendpdf.SendPdfRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/misc/display
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DisplayRequestBuilder extends BaseRequestBuilder {
    /**
     * The current property
     * @return a {@link CurrentRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CurrentRequestBuilder current() {
        return new CurrentRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendImage property
     * @return a {@link SendImageRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendImageRequestBuilder sendImage() {
        return new SendImageRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendPdf property
     * @return a {@link SendPdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendPdfRequestBuilder sendPdf() {
        return new SendPdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link DisplayRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DisplayRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/misc/display", pathParameters);
    }
    /**
     * Instantiates a new {@link DisplayRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DisplayRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/misc/display", rawUrl);
    }
}
