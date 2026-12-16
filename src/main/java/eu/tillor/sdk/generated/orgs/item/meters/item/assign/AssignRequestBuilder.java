package eu.tillor.sdk.generated.orgs.item.meters.item.assign;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.meters.item.assign.item.WithTerrainItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/meters/{meterId}/assign
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AssignRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.meters.item.assign.item collection
     * @param terrainId Unique identifier of the item
     * @return a {@link WithTerrainItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithTerrainItemRequestBuilder byTerrainId(@jakarta.annotation.Nonnull final String terrainId) {
        Objects.requireNonNull(terrainId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("terrainId", terrainId);
        return new WithTerrainItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AssignRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AssignRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/meters/{meterId}/assign", pathParameters);
    }
    /**
     * Instantiates a new {@link AssignRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AssignRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/meters/{meterId}/assign", rawUrl);
    }
}
