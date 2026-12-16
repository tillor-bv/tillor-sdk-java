package eu.tillor.sdk.generated.orgs.item.tasks.item.subtasks;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.tasks.item.subtasks.reorder.ReorderRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/tasks/{-id}/subtasks
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SubtasksRequestBuilder extends BaseRequestBuilder {
    /**
     * The reorder property
     * @return a {@link ReorderRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReorderRequestBuilder reorder() {
        return new ReorderRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link SubtasksRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SubtasksRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks/{%2Did}/subtasks", pathParameters);
    }
    /**
     * Instantiates a new {@link SubtasksRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SubtasksRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks/{%2Did}/subtasks", rawUrl);
    }
}
