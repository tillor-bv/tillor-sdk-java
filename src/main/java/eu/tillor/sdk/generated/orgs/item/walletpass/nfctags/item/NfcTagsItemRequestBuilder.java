package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.activity.ActivityRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.links.LinksRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/wallet-pass/nfc-tags/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcTagsItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The activity property
     * @return a {@link ActivityRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ActivityRequestBuilder activity() {
        return new ActivityRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The links property
     * @return a {@link LinksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LinksRequestBuilder links() {
        return new LinksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link NfcTagsItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NfcTagsItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass/nfc-tags/{id}", pathParameters);
    }
    /**
     * Instantiates a new {@link NfcTagsItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NfcTagsItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass/nfc-tags/{id}", rawUrl);
    }
}
