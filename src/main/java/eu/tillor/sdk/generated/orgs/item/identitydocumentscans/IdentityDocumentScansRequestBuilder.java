package eu.tillor.sdk.generated.orgs.item.identitydocumentscans;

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
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.IdentityDocumentScansItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/identity-document-scans
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IdentityDocumentScansRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.identityDocumentScans.item collection
     * @param id Unique identifier of the item
     * @return a {@link IdentityDocumentScansItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IdentityDocumentScansItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new IdentityDocumentScansItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link IdentityDocumentScansRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IdentityDocumentScansRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-scans{?auditLogId*,contactId*,createdAt*,customerId*,documentKind*,eventLogId*,fileCount*,hasAuditLogs*,hasContact*,hasCustomer*,hasEventLogs*,hasMatchingCustomer*,hasNoAuditLogs*,hasNoContact*,hasNoCustomer*,hasNoEventLogs*,hasNoMatchingCustomer*,hasNoPrintQueueJobs*,hasPrintQueueJobs*,include*,limit*,matchingByPersonalNumber*,matchingCustomerId*,page*,printQueueJobId*,provider*,sortBy*,sortDir*}", pathParameters);
    }
    /**
     * Instantiates a new {@link IdentityDocumentScansRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IdentityDocumentScansRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/identity-document-scans{?auditLogId*,contactId*,createdAt*,customerId*,documentKind*,eventLogId*,fileCount*,hasAuditLogs*,hasContact*,hasCustomer*,hasEventLogs*,hasMatchingCustomer*,hasNoAuditLogs*,hasNoContact*,hasNoCustomer*,hasNoEventLogs*,hasNoMatchingCustomer*,hasNoPrintQueueJobs*,hasPrintQueueJobs*,include*,limit*,matchingByPersonalNumber*,matchingCustomerId*,page*,printQueueJobId*,provider*,sortBy*,sortDir*}", rawUrl);
    }
    /**
     * Lists identity document scans with pagination, filtering, and sorting.
     * @return a {@link IdentityDocumentScansGetResponse}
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
    public IdentityDocumentScansGetResponse get() {
        return get(null);
    }
    /**
     * Lists identity document scans with pagination, filtering, and sorting.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link IdentityDocumentScansGetResponse}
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
    public IdentityDocumentScansGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, IdentityDocumentScansGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists identity document scans with pagination, filtering, and sorting.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists identity document scans with pagination, filtering, and sorting.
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
     * @return a {@link IdentityDocumentScansRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IdentityDocumentScansRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new IdentityDocumentScansRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists identity document scans with pagination, filtering, and sorting.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String contactId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String documentKind;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Double fileCount;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasContact;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasMatchingCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoContact;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoMatchingCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasPrintQueueJobs;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public Boolean matchingByPersonalNumber;
        @jakarta.annotation.Nullable
        public String matchingCustomerId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String printQueueJobId;
        @jakarta.annotation.Nullable
        public String provider;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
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
            allQueryParams.put("contactId", contactId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("documentKind", documentKind);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("fileCount", fileCount);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasContact", hasContact);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasMatchingCustomer", hasMatchingCustomer);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoContact", hasNoContact);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoMatchingCustomer", hasNoMatchingCustomer);
            allQueryParams.put("hasNoPrintQueueJobs", hasNoPrintQueueJobs);
            allQueryParams.put("hasPrintQueueJobs", hasPrintQueueJobs);
            allQueryParams.put("limit", limit);
            allQueryParams.put("matchingByPersonalNumber", matchingByPersonalNumber);
            allQueryParams.put("matchingCustomerId", matchingCustomerId);
            allQueryParams.put("page", page);
            allQueryParams.put("printQueueJobId", printQueueJobId);
            allQueryParams.put("provider", provider);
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
