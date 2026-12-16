package eu.tillor.sdk.generated.mapescaped.tiles;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.mapescaped.tiles.item.WithXItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /map/tiles
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TilesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.map.tiles.item collection
     * @param x Unique identifier of the item
     * @return a {@link WithXItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithXItemRequestBuilder byX(@jakarta.annotation.Nonnull final Double x) {
        Objects.requireNonNull(x);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("x", x);
        return new WithXItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link TilesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TilesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map/tiles", pathParameters);
    }
    /**
     * Instantiates a new {@link TilesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TilesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map/tiles", rawUrl);
    }
}
