package eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.IdentityDocumentScanWithRelations;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.assigncontact.AssignContactRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.assigncustomer.AssignCustomerRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.createcontact.CreateContactRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.createcustomer.CreateCustomerRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.download.DownloadRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.namematchsuggestions.NameMatchSuggestionsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.pdf.PdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.printpdf.PrintPdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.raster.RasterRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.unlink.UnlinkRequestBuilder;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/identity-document-scans/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IdentityDocumentScansItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The assignContact property
     * @return a {@link AssignContactRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AssignContactRequestBuilder assignContact() {
        return new AssignContactRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The assignCustomer property
     * @return a {@link AssignCustomerRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AssignCustomerRequestBuilder assignCustomer() {
        return new AssignCustomerRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The createContact property
     * @return a {@link CreateContactRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CreateContactRequestBuilder createContact() {
        return new CreateContactRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The createCustomer property
     * @return a {@link CreateCustomerRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CreateCustomerRequestBuilder createCustomer() {
        return new CreateCustomerRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The download property
     * @return a {@link DownloadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DownloadRequestBuilder download() {
        return new DownloadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nameMatchSuggestions property
     * @return a {@link NameMatchSuggestionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NameMatchSuggestionsRequestBuilder nameMatchSuggestions() {
        return new NameMatchSuggestionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The pdf property
     * @return a {@link PdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PdfRequestBuilder pdf() {
        return new PdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The printPdf property
     * @return a {@link PrintPdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrintPdfRequestBuilder printPdf() {
        return new PrintPdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The raster property
     * @return a {@link RasterRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RasterRequestBuilder raster() {
        return new RasterRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unlink property
     * @return a {@link UnlinkRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnlinkRequestBuilder unlink() {
        return new UnlinkRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link IdentityDocumentScansItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IdentityDocumentScansItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-scans/{id}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link IdentityDocumentScansItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IdentityDocumentScansItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-scans/{id}{?include*}", rawUrl);
    }
    /**
     * Permanently deletes an identity document scan and its encrypted files from storage.
     * @return a {@link InputStream}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public InputStream delete() {
        return delete(null);
    }
    /**
     * Permanently deletes an identity document scan and its encrypted files from storage.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link InputStream}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public InputStream delete(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toDeleteRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", TillorError::createFromDiscriminatorValue);
        errorMapping.put("401", TillorError::createFromDiscriminatorValue);
        errorMapping.put("403", TillorError::createFromDiscriminatorValue);
        errorMapping.put("404", TillorError::createFromDiscriminatorValue);
        errorMapping.put("409", ConflictError::createFromDiscriminatorValue);
        errorMapping.put("410", TillorError::createFromDiscriminatorValue);
        errorMapping.put("416", TillorError::createFromDiscriminatorValue);
        errorMapping.put("422", UnprocessableContentError::createFromDiscriminatorValue);
        errorMapping.put("429", TooManyRequestsError::createFromDiscriminatorValue);
        errorMapping.put("500", TillorError::createFromDiscriminatorValue);
        errorMapping.put("503", TillorError::createFromDiscriminatorValue);
        return this.requestAdapter.sendPrimitive(requestInfo, errorMapping, InputStream.class);
    }
    /**
     * Gets an identity document scan by its ID.
     * @return a {@link IdentityDocumentScanWithRelations}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public IdentityDocumentScanWithRelations get() {
        return get(null);
    }
    /**
     * Gets an identity document scan by its ID.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link IdentityDocumentScanWithRelations}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public IdentityDocumentScanWithRelations get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", TillorError::createFromDiscriminatorValue);
        errorMapping.put("401", TillorError::createFromDiscriminatorValue);
        errorMapping.put("403", TillorError::createFromDiscriminatorValue);
        errorMapping.put("404", TillorError::createFromDiscriminatorValue);
        errorMapping.put("409", ConflictError::createFromDiscriminatorValue);
        errorMapping.put("410", TillorError::createFromDiscriminatorValue);
        errorMapping.put("416", TillorError::createFromDiscriminatorValue);
        errorMapping.put("422", UnprocessableContentError::createFromDiscriminatorValue);
        errorMapping.put("429", TooManyRequestsError::createFromDiscriminatorValue);
        errorMapping.put("500", TillorError::createFromDiscriminatorValue);
        errorMapping.put("503", TillorError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, IdentityDocumentScanWithRelations::createFromDiscriminatorValue);
    }
    /**
     * Permanently deletes an identity document scan and its encrypted files from storage.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation() {
        return toDeleteRequestInformation(null);
    }
    /**
     * Permanently deletes an identity document scan and its encrypted files from storage.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.DELETE, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, DeleteRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Gets an identity document scan by its ID.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Gets an identity document scan by its ID.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link IdentityDocumentScansItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IdentityDocumentScansItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new IdentityDocumentScansItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class DeleteRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * Gets an identity document scan by its ID.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("include", include);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
}
