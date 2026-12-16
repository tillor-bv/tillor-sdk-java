package eu.tillor.sdk.generated.mapescaped.overlay.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.mapescaped.overlay.item.item.WithYItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /map/overlay/{x}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithXItemRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.map.overlay.item.item collection
     * @param y Unique identifier of the item
     * @return a {@link WithYItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithYItemRequestBuilder byY(@jakarta.annotation.Nonnull final Double y) {
        Objects.requireNonNull(y);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("y", y);
        return new WithYItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithXItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithXItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map/overlay/{x}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithXItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithXItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map/overlay/{x}", rawUrl);
    }
}
