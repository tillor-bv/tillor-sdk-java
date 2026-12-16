package eu.tillor.sdk.generated.orgs.item.controllershortlinks.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.controllershortlinks.item.item.WithTargetItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/controller-short-links/{targetType}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithTargetTypeItemRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.controllerShortLinks.item.item collection
     * @param targetId Unique identifier of the item
     * @return a {@link WithTargetItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithTargetItemRequestBuilder byTargetId(@jakarta.annotation.Nonnull final String targetId) {
        Objects.requireNonNull(targetId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("targetId", targetId);
        return new WithTargetItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithTargetTypeItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithTargetTypeItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controller-short-links/{targetType}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithTargetTypeItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithTargetTypeItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controller-short-links/{targetType}", rawUrl);
    }
}
