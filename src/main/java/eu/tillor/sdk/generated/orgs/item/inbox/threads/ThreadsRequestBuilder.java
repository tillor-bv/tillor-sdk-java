package eu.tillor.sdk.generated.orgs.item.inbox.threads;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.bulkarchive.BulkArchiveRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.bulkunarchive.BulkUnarchiveRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.ItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.markallread.MarkAllReadRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.typing.TypingRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/inbox/threads
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ThreadsRequestBuilder extends BaseRequestBuilder {
    /**
     * The bulkArchive property
     * @return a {@link BulkArchiveRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BulkArchiveRequestBuilder bulkArchive() {
        return new BulkArchiveRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The bulkUnarchive property
     * @return a {@link BulkUnarchiveRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BulkUnarchiveRequestBuilder bulkUnarchive() {
        return new BulkUnarchiveRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The markAllRead property
     * @return a {@link MarkAllReadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MarkAllReadRequestBuilder markAllRead() {
        return new MarkAllReadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The typing property
     * @return a {@link TypingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TypingRequestBuilder typing() {
        return new TypingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.inbox.threads.item collection
     * @param id Unique identifier of the item
     * @return a {@link ItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("%2Did", id);
        return new ItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ThreadsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ThreadsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/threads", pathParameters);
    }
    /**
     * Instantiates a new {@link ThreadsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ThreadsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/threads", rawUrl);
    }
}
