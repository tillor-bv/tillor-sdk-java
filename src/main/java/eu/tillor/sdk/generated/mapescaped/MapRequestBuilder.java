package eu.tillor.sdk.generated.mapescaped;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.mapescaped.overlay.OverlayRequestBuilder;
import eu.tillor.sdk.generated.mapescaped.tiles.TilesRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /map
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MapRequestBuilder extends BaseRequestBuilder {
    /**
     * The overlay property
     * @return a {@link OverlayRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OverlayRequestBuilder overlay() {
        return new OverlayRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tiles property
     * @return a {@link TilesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TilesRequestBuilder tiles() {
        return new TilesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link MapRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MapRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map", pathParameters);
    }
    /**
     * Instantiates a new {@link MapRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MapRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/map", rawUrl);
    }
}
