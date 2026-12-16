package eu.tillor.sdk.generated.orgs.item.tasklinks;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.tasklinks.item.WithKindItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/task-links
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TaskLinksRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.taskLinks.item collection
     * @param kind Unique identifier of the item
     * @return a {@link WithKindItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithKindItemRequestBuilder byKind(@jakarta.annotation.Nonnull final String kind) {
        Objects.requireNonNull(kind);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("kind", kind);
        return new WithKindItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link TaskLinksRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TaskLinksRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/task-links", pathParameters);
    }
    /**
     * Instantiates a new {@link TaskLinksRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TaskLinksRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/task-links", rawUrl);
    }
}
