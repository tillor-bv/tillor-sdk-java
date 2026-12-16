package eu.tillor.sdk.generated.orgs.item.walletpass.publicescaped;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.walletpass.publicescaped.accessmethods.AccessMethodsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.publicescaped.nfctags.NfcTagsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/wallet-pass/public
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PublicRequestBuilder extends BaseRequestBuilder {
    /**
     * The accessMethods property
     * @return a {@link AccessMethodsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessMethodsRequestBuilder accessMethods() {
        return new AccessMethodsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nfcTags property
     * @return a {@link NfcTagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagsRequestBuilder nfcTags() {
        return new NfcTagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link PublicRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PublicRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass/public", pathParameters);
    }
    /**
     * Instantiates a new {@link PublicRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PublicRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass/public", rawUrl);
    }
}
