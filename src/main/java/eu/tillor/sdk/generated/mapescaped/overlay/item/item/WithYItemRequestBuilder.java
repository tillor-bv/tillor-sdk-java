package eu.tillor.sdk.generated.mapescaped.overlay.item.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.mapescaped.overlay.item.item.item.WithZItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /map/overlay/{x}/{y}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithYItemRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.map.overlay.item.item.item collection
     * @param z Unique identifier of the item
     * @return a {@link WithZItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithZItemRequestBuilder byZ(@jakarta.annotation.Nonnull final String z) {
        Objects.requireNonNull(z);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("z", z);
        return new WithZItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithYItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithYItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map/overlay/{x}/{y}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithYItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithYItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map/overlay/{x}/{y}", rawUrl);
    }
}
