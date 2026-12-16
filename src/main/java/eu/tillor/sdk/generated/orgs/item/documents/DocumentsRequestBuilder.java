package eu.tillor.sdk.generated.orgs.item.documents;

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
import eu.tillor.sdk.generated.models.DocumentWithRelationsPage;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.documents.item.DocumentItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.documents.restorefromtemp.RestoreFromTempRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.documents.upload.UploadRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/documents
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentsRequestBuilder extends BaseRequestBuilder {
    /**
     * The restoreFromTemp property
     * @return a {@link RestoreFromTempRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RestoreFromTempRequestBuilder restoreFromTemp() {
        return new RestoreFromTempRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The upload property
     * @return a {@link UploadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UploadRequestBuilder upload() {
        return new UploadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.documents.item collection
     * @param documentId Unique identifier of the item
     * @return a {@link DocumentItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentItemRequestBuilder byDocumentId(@jakarta.annotation.Nonnull final String documentId) {
        Objects.requireNonNull(documentId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("document%2Did", documentId);
        return new DocumentItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link DocumentsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DocumentsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/documents{?auditLogId*,contentType*,createdAt*,customFields*,customerId*,etag*,eventLogId*,extension*,externalId*,filename*,hasAuditLogs*,hasCustomer*,hasEventLogs*,hasNoAuditLogs*,hasNoCustomer*,hasNoEventLogs*,hasNoPrintQueueJobs*,hasNoSignatureRequestSources*,hasPrintQueueJobs*,hasSignatureRequestSources*,include*,key*,limit*,metadata*,name*,page*,previewKey*,printQueueJobId*,sha256*,signatureRequestSourceId*,size*,sortBy*,sortDir*,source*,status*,storageClass*,updatedAt*,userMetadata*,versionId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link DocumentsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DocumentsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/documents{?auditLogId*,contentType*,createdAt*,customFields*,customerId*,etag*,eventLogId*,extension*,externalId*,filename*,hasAuditLogs*,hasCustomer*,hasEventLogs*,hasNoAuditLogs*,hasNoCustomer*,hasNoEventLogs*,hasNoPrintQueueJobs*,hasNoSignatureRequestSources*,hasPrintQueueJobs*,hasSignatureRequestSources*,include*,key*,limit*,metadata*,name*,page*,previewKey*,printQueueJobId*,sha256*,signatureRequestSourceId*,size*,sortBy*,sortDir*,source*,status*,storageClass*,updatedAt*,userMetadata*,versionId*}", rawUrl);
    }
    /**
     * Lists documents with pagination, filtering, and sorting.
     * @return a {@link DocumentWithRelationsPage}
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
    public DocumentWithRelationsPage get() {
        return get(null);
    }
    /**
     * Lists documents with pagination, filtering, and sorting.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link DocumentWithRelationsPage}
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
    public DocumentWithRelationsPage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, DocumentWithRelationsPage::createFromDiscriminatorValue);
    }
    /**
     * Lists documents with pagination, filtering, and sorting.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists documents with pagination, filtering, and sorting.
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
     * @return a {@link DocumentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DocumentsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists documents with pagination, filtering, and sorting.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String contentType;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public String etag;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String extension;
        @jakarta.annotation.Nullable
        public String externalId;
        @jakarta.annotation.Nullable
        public String filename;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasNoSignatureRequestSources;
        @jakarta.annotation.Nullable
        public Boolean hasPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasSignatureRequestSources;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String key;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String previewKey;
        @jakarta.annotation.Nullable
        public String printQueueJobId;
        @jakarta.annotation.Nullable
        public String sha256;
        @jakarta.annotation.Nullable
        public String signatureRequestSourceId;
        @jakarta.annotation.Nullable
        public String size;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String source;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String storageClass;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String userMetadata;
        @jakarta.annotation.Nullable
        public String versionId;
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
            allQueryParams.put("contentType", contentType);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("etag", etag);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("extension", extension);
            allQueryParams.put("externalId", externalId);
            allQueryParams.put("filename", filename);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoPrintQueueJobs", hasNoPrintQueueJobs);
            allQueryParams.put("hasNoSignatureRequestSources", hasNoSignatureRequestSources);
            allQueryParams.put("hasPrintQueueJobs", hasPrintQueueJobs);
            allQueryParams.put("hasSignatureRequestSources", hasSignatureRequestSources);
            allQueryParams.put("key", key);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("previewKey", previewKey);
            allQueryParams.put("printQueueJobId", printQueueJobId);
            allQueryParams.put("sha256", sha256);
            allQueryParams.put("signatureRequestSourceId", signatureRequestSourceId);
            allQueryParams.put("size", size);
            allQueryParams.put("source", source);
            allQueryParams.put("status", status);
            allQueryParams.put("storageClass", storageClass);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("userMetadata", userMetadata);
            allQueryParams.put("versionId", versionId);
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
