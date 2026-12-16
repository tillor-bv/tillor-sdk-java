package eu.tillor.sdk.generated.orgs.item.admisol;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.admisol.custopendocs.CustOpenDocsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/admisol
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdmisolRequestBuilder extends BaseRequestBuilder {
    /**
     * The custOpenDocs property
     * @return a {@link CustOpenDocsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CustOpenDocsRequestBuilder custOpenDocs() {
        return new CustOpenDocsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link AdmisolRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AdmisolRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/admisol", pathParameters);
    }
    /**
     * Instantiates a new {@link AdmisolRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AdmisolRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/admisol", rawUrl);
    }
}
