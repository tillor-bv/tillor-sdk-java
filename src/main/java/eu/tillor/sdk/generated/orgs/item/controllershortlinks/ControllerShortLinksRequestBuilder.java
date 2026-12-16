package eu.tillor.sdk.generated.orgs.item.controllershortlinks;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.controllershortlinks.item.WithTargetTypeItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/controller-short-links
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllerShortLinksRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.controllerShortLinks.item collection
     * @param targetType Unique identifier of the item
     * @return a {@link WithTargetTypeItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithTargetTypeItemRequestBuilder byTargetType(@jakarta.annotation.Nonnull final String targetType) {
        Objects.requireNonNull(targetType);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("targetType", targetType);
        return new WithTargetTypeItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ControllerShortLinksRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ControllerShortLinksRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controller-short-links", pathParameters);
    }
    /**
     * Instantiates a new {@link ControllerShortLinksRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ControllerShortLinksRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controller-short-links", rawUrl);
    }
}
