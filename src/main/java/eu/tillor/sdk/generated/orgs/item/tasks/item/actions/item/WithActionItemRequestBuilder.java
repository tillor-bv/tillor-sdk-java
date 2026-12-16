package eu.tillor.sdk.generated.orgs.item.tasks.item.actions.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.tasks.item.actions.item.choose.ChooseRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/tasks/{-id}/actions/{actionId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithActionItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The choose property
     * @return a {@link ChooseRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ChooseRequestBuilder choose() {
        return new ChooseRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithActionItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithActionItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks/{%2Did}/actions/{actionId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithActionItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithActionItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks/{%2Did}/actions/{actionId}", rawUrl);
    }
}
