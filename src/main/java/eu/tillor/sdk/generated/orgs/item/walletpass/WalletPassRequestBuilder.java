package eu.tillor.sdk.generated.orgs.item.walletpass;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.walletpass.accessmethods.AccessMethodsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.branding.BrandingRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.NfcTagsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.publicescaped.PublicRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.status.StatusRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/wallet-pass
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WalletPassRequestBuilder extends BaseRequestBuilder {
    /**
     * The accessMethods property
     * @return a {@link AccessMethodsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessMethodsRequestBuilder accessMethods() {
        return new AccessMethodsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The branding property
     * @return a {@link BrandingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BrandingRequestBuilder branding() {
        return new BrandingRequestBuilder(pathParameters, requestAdapter);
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
     * The public property
     * @return a {@link PublicRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PublicRequestBuilder publicEscaped() {
        return new PublicRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The status property
     * @return a {@link StatusRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StatusRequestBuilder status() {
        return new StatusRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WalletPassRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WalletPassRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass", pathParameters);
    }
    /**
     * Instantiates a new {@link WalletPassRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WalletPassRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass", rawUrl);
    }
}
