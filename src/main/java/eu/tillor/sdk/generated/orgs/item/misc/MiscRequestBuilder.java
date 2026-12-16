package eu.tillor.sdk.generated.orgs.item.misc;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.misc.display.DisplayRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/misc
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MiscRequestBuilder extends BaseRequestBuilder {
    /**
     * The display property
     * @return a {@link DisplayRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DisplayRequestBuilder display() {
        return new DisplayRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link MiscRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MiscRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/misc", pathParameters);
    }
    /**
     * Instantiates a new {@link MiscRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MiscRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/misc", rawUrl);
    }
}
