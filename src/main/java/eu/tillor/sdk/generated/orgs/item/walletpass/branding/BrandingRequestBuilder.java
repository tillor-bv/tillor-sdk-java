package eu.tillor.sdk.generated.orgs.item.walletpass.branding;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.walletpass.branding.heropng.HeroPngRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.branding.logopng.LogoPngRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.branding.nfctagheropng.NfcTagHeroPngRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/wallet-pass/branding
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BrandingRequestBuilder extends BaseRequestBuilder {
    /**
     * The heroPng property
     * @return a {@link HeroPngRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HeroPngRequestBuilder heroPng() {
        return new HeroPngRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The logoPng property
     * @return a {@link LogoPngRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LogoPngRequestBuilder logoPng() {
        return new LogoPngRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nfcTagHeroPng property
     * @return a {@link NfcTagHeroPngRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagHeroPngRequestBuilder nfcTagHeroPng() {
        return new NfcTagHeroPngRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link BrandingRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BrandingRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass/branding", pathParameters);
    }
    /**
     * Instantiates a new {@link BrandingRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BrandingRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/wallet-pass/branding", rawUrl);
    }
}
