package eu.tillor.sdk.generated.orgs.item.nfctags.byuid;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.nfctags.byuid.item.WithUItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tags/by-uid
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ByUidRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.nfcTags.byUid.item collection
     * @param uid Unique identifier of the item
     * @return a {@link WithUItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithUItemRequestBuilder byUid(@jakarta.annotation.Nonnull final String uid) {
        Objects.requireNonNull(uid);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("uid", uid);
        return new WithUItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ByUidRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ByUidRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/by-uid", pathParameters);
    }
    /**
     * Instantiates a new {@link ByUidRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ByUidRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/by-uid", rawUrl);
    }
}
