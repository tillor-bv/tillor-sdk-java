package eu.tillor.sdk.generated.orgs.item.signaturerequests;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.MultipartBody;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.SignatureRequest;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.signaturerequests.item.WithRequestItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.signaturerequests.signers.SignersRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/signature-requests
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SignatureRequestsRequestBuilder extends BaseRequestBuilder {
    /**
     * The signers property
     * @return a {@link SignersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SignersRequestBuilder signers() {
        return new SignersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.signatureRequests.item collection
     * @param requestId Unique identifier of the item
     * @return a {@link WithRequestItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithRequestItemRequestBuilder byRequestId(@jakarta.annotation.Nonnull final String requestId) {
        Objects.requireNonNull(requestId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("requestId", requestId);
        return new WithRequestItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link SignatureRequestsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SignatureRequestsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/signature-requests{?auditLogId*,completedAt*,createdAt*,createdById*,customerId*,eventLogId*,expiresAt*,fieldId*,hasAuditLogs*,hasEventLogs*,hasFields*,hasNoAuditLogs*,hasNoEventLogs*,hasNoFields*,hasNoSignedDocument*,hasNoSigners*,hasSignedDocument*,hasSigners*,include*,limit*,message*,page*,pageCount*,reminderAfterDays*,sealFingerprint*,search*,sentAt*,signedDocumentId*,signedSha256*,signerId*,sortBy*,sortDir*,sourceDocumentId*,sourceKey*,sourceSha256*,stampedSha256*,status*,timestampAuthority*,timestampedAt*,title*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link SignatureRequestsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SignatureRequestsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/signature-requests{?auditLogId*,completedAt*,createdAt*,createdById*,customerId*,eventLogId*,expiresAt*,fieldId*,hasAuditLogs*,hasEventLogs*,hasFields*,hasNoAuditLogs*,hasNoEventLogs*,hasNoFields*,hasNoSignedDocument*,hasNoSigners*,hasSignedDocument*,hasSigners*,include*,limit*,message*,page*,pageCount*,reminderAfterDays*,sealFingerprint*,search*,sentAt*,signedDocumentId*,signedSha256*,signerId*,sortBy*,sortDir*,sourceDocumentId*,sourceKey*,sourceSha256*,stampedSha256*,status*,timestampAuthority*,timestampedAt*,title*,updatedAt*}", rawUrl);
    }
    /**
     * Lists signature requests with pagination, filtering (e.g. `customerId`, `status`), search on the title or customer name and sorting.
     * @return a {@link SignatureRequestsGetResponse}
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
    public SignatureRequestsGetResponse get() {
        return get(null);
    }
    /**
     * Lists signature requests with pagination, filtering (e.g. `customerId`, `status`), search on the title or customer name and sorting.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link SignatureRequestsGetResponse}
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
    public SignatureRequestsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, SignatureRequestsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Starts a draft signature request for a customer from an uploaded PDF (stored on the customer) or from one of the customer&apos;s PDF documents.
     * @param body The request body
     * @return a {@link SignatureRequest}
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
    public SignatureRequest post(@jakarta.annotation.Nonnull final MultipartBody body) {
        return post(body, null);
    }
    /**
     * Starts a draft signature request for a customer from an uploaded PDF (stored on the customer) or from one of the customer&apos;s PDF documents.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link SignatureRequest}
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
    public SignatureRequest post(@jakarta.annotation.Nonnull final MultipartBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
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
        return this.requestAdapter.send(requestInfo, errorMapping, SignatureRequest::createFromDiscriminatorValue);
    }
    /**
     * Lists signature requests with pagination, filtering (e.g. `customerId`, `status`), search on the title or customer name and sorting.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists signature requests with pagination, filtering (e.g. `customerId`, `status`), search on the title or customer name and sorting.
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
     * Starts a draft signature request for a customer from an uploaded PDF (stored on the customer) or from one of the customer&apos;s PDF documents.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MultipartBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Starts a draft signature request for a customer from an uploaded PDF (stored on the customer) or from one of the customer&apos;s PDF documents.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MultipartBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "multipart/form-data", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link SignatureRequestsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SignatureRequestsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new SignatureRequestsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists signature requests with pagination, filtering (e.g. `customerId`, `status`), search on the title or customer name and sorting.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String completedAt;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String expiresAt;
        @jakarta.annotation.Nullable
        public String fieldId;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasFields;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoFields;
        @jakarta.annotation.Nullable
        public Boolean hasNoSignedDocument;
        @jakarta.annotation.Nullable
        public Boolean hasNoSigners;
        @jakarta.annotation.Nullable
        public Boolean hasSignedDocument;
        @jakarta.annotation.Nullable
        public Boolean hasSigners;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String message;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public Double pageCount;
        @jakarta.annotation.Nullable
        public Double reminderAfterDays;
        @jakarta.annotation.Nullable
        public String sealFingerprint;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public String sentAt;
        @jakarta.annotation.Nullable
        public String signedDocumentId;
        @jakarta.annotation.Nullable
        public String signedSha256;
        @jakarta.annotation.Nullable
        public String signerId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String sourceDocumentId;
        @jakarta.annotation.Nullable
        public String sourceKey;
        @jakarta.annotation.Nullable
        public String sourceSha256;
        @jakarta.annotation.Nullable
        public String stampedSha256;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String timestampAuthority;
        @jakarta.annotation.Nullable
        public String timestampedAt;
        @jakarta.annotation.Nullable
        public String title;
        @jakarta.annotation.Nullable
        public String updatedAt;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("completedAt", completedAt);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("expiresAt", expiresAt);
            allQueryParams.put("fieldId", fieldId);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasFields", hasFields);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoFields", hasNoFields);
            allQueryParams.put("hasNoSignedDocument", hasNoSignedDocument);
            allQueryParams.put("hasNoSigners", hasNoSigners);
            allQueryParams.put("hasSignedDocument", hasSignedDocument);
            allQueryParams.put("hasSigners", hasSigners);
            allQueryParams.put("limit", limit);
            allQueryParams.put("message", message);
            allQueryParams.put("page", page);
            allQueryParams.put("pageCount", pageCount);
            allQueryParams.put("reminderAfterDays", reminderAfterDays);
            allQueryParams.put("sealFingerprint", sealFingerprint);
            allQueryParams.put("search", search);
            allQueryParams.put("sentAt", sentAt);
            allQueryParams.put("signedDocumentId", signedDocumentId);
            allQueryParams.put("signedSha256", signedSha256);
            allQueryParams.put("signerId", signerId);
            allQueryParams.put("sourceDocumentId", sourceDocumentId);
            allQueryParams.put("sourceKey", sourceKey);
            allQueryParams.put("sourceSha256", sourceSha256);
            allQueryParams.put("stampedSha256", stampedSha256);
            allQueryParams.put("status", status);
            allQueryParams.put("timestampAuthority", timestampAuthority);
            allQueryParams.put("timestampedAt", timestampedAt);
            allQueryParams.put("title", title);
            allQueryParams.put("updatedAt", updatedAt);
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
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
