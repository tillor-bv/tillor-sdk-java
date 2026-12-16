package eu.tillor.sdk.generated.orgs.item.identitydocumentreader;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.identitydocumentreader.authority.AuthorityRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentreader.certificates.CertificatesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentreader.connection.ConnectionRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentreader.webcertificates.WebCertificatesRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/identity-document-reader
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IdentityDocumentReaderRequestBuilder extends BaseRequestBuilder {
    /**
     * The authority property
     * @return a {@link AuthorityRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AuthorityRequestBuilder authority() {
        return new AuthorityRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The certificates property
     * @return a {@link CertificatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CertificatesRequestBuilder certificates() {
        return new CertificatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The connection property
     * @return a {@link ConnectionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConnectionRequestBuilder connection() {
        return new ConnectionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The webCertificates property
     * @return a {@link WebCertificatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebCertificatesRequestBuilder webCertificates() {
        return new WebCertificatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link IdentityDocumentReaderRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IdentityDocumentReaderRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-reader", pathParameters);
    }
    /**
     * Instantiates a new {@link IdentityDocumentReaderRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IdentityDocumentReaderRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-reader", rawUrl);
    }
}
