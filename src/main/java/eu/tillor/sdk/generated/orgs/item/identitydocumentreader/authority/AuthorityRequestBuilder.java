package eu.tillor.sdk.generated.orgs.item.identitydocumentreader.authority;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.identitydocumentreader.authority.replace.ReplaceRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/identity-document-reader/authority
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AuthorityRequestBuilder extends BaseRequestBuilder {
    /**
     * The replace property
     * @return a {@link ReplaceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReplaceRequestBuilder replace() {
        return new ReplaceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link AuthorityRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AuthorityRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-reader/authority", pathParameters);
    }
    /**
     * Instantiates a new {@link AuthorityRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AuthorityRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-reader/authority", rawUrl);
    }
}
