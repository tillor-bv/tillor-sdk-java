package eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.item.remind.RemindRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.item.sendtotablet.SendToTabletRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.item.tabletsession.TabletSessionRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/signature-requests/signers/{signerId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithSignerItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The remind property
     * @return a {@link RemindRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RemindRequestBuilder remind() {
        return new RemindRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendToTablet property
     * @return a {@link SendToTabletRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendToTabletRequestBuilder sendToTablet() {
        return new SendToTabletRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tabletSession property
     * @return a {@link TabletSessionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TabletSessionRequestBuilder tabletSession() {
        return new TabletSessionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithSignerItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithSignerItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/signature-requests/signers/{signerId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithSignerItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithSignerItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/signature-requests/signers/{signerId}", rawUrl);
    }
}
