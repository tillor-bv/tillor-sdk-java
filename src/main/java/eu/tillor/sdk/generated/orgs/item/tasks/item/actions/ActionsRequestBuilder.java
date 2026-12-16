package eu.tillor.sdk.generated.orgs.item.tasks.item.actions;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.tasks.item.actions.item.WithActionItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/tasks/{-id}/actions
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ActionsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.tasks.item.actions.item collection
     * @param actionId Unique identifier of the item
     * @return a {@link WithActionItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithActionItemRequestBuilder byActionId(@jakarta.annotation.Nonnull final String actionId) {
        Objects.requireNonNull(actionId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("actionId", actionId);
        return new WithActionItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ActionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ActionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks/{%2Did}/actions", pathParameters);
    }
    /**
     * Instantiates a new {@link ActionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ActionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks/{%2Did}/actions", rawUrl);
    }
}
