package eu.tillor.sdk.generated.orgs.item.accessmethods;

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
import eu.tillor.sdk.generated.orgs.item.accessmethods.bulkdelete.BulkDeleteRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accessmethods.importfromaccessexport.ImportFromAccessExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accessmethods.item.AccessMethodsItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accessmethods.unusednfctags.UnusedNfcTagsRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/access-methods
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessMethodsRequestBuilder extends BaseRequestBuilder {
    /**
     * The bulkDelete property
     * @return a {@link BulkDeleteRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BulkDeleteRequestBuilder bulkDelete() {
        return new BulkDeleteRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The importFromAccessExport property
     * @return a {@link ImportFromAccessExportRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImportFromAccessExportRequestBuilder importFromAccessExport() {
        return new ImportFromAccessExportRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unusedNfcTags property
     * @return a {@link UnusedNfcTagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnusedNfcTagsRequestBuilder unusedNfcTags() {
        return new UnusedNfcTagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.accessMethods.item collection
     * @param id Unique identifier of the item
     * @return a {@link AccessMethodsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessMethodsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new AccessMethodsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AccessMethodsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessMethodsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-methods{?accessLogEntryId*,auditLogId*,autoConvertToLpr*,brand*,color*,comments*,createdAt*,customFields*,customerId*,doNotAutoExtend*,eventLogId*,hasAccessLogEntries*,hasAuditLogs*,hasEventLogs*,hasLastAccessLogEntry*,hasNoAccessLogEntries*,hasNoAuditLogs*,hasNoEventLogs*,hasNoLastAccessLogEntry*,hasNoOperations*,hasNoPrintQueueJobs*,hasNoReservation*,hasNoVehiclePresences*,hasNoWalletPasses*,hasOperations*,hasPrintQueueJobs*,hasReservation*,hasVehiclePresences*,hasWalletPasses*,include*,lastAccessLogAt*,lastAccessLogEntryId*,lastSyncedAt*,limit*,metadata*,model*,operationId*,page*,periodFrom*,periodTo*,printQueueJobId*,reservationId*,search*,sortBy*,sortDir*,status*,type*,updatedAt*,value*,vehiclePresenceId*,walletPassId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AccessMethodsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessMethodsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-methods{?accessLogEntryId*,auditLogId*,autoConvertToLpr*,brand*,color*,comments*,createdAt*,customFields*,customerId*,doNotAutoExtend*,eventLogId*,hasAccessLogEntries*,hasAuditLogs*,hasEventLogs*,hasLastAccessLogEntry*,hasNoAccessLogEntries*,hasNoAuditLogs*,hasNoEventLogs*,hasNoLastAccessLogEntry*,hasNoOperations*,hasNoPrintQueueJobs*,hasNoReservation*,hasNoVehiclePresences*,hasNoWalletPasses*,hasOperations*,hasPrintQueueJobs*,hasReservation*,hasVehiclePresences*,hasWalletPasses*,include*,lastAccessLogAt*,lastAccessLogEntryId*,lastSyncedAt*,limit*,metadata*,model*,operationId*,page*,periodFrom*,periodTo*,printQueueJobId*,reservationId*,search*,sortBy*,sortDir*,status*,type*,updatedAt*,value*,vehiclePresenceId*,walletPassId*}", rawUrl);
    }
    /**
     * Lists all access methods with filtering, sorting, and pagination
     * @return a {@link AccessMethodsGetResponse}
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
    public AccessMethodsGetResponse get() {
        return get(null);
    }
    /**
     * Lists all access methods with filtering, sorting, and pagination
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AccessMethodsGetResponse}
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
    public AccessMethodsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AccessMethodsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Adds one or more access methods. For QR_CODE, optional quantity creates multiple distinct QR methods with generated values; optional printThermalOnCreate queues a thermal ticket print per created QR.
     * @param body The request body
     * @return a {@link AccessMethodsPostResponse}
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
    public AccessMethodsPostResponse post(@jakarta.annotation.Nonnull final AccessMethodsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Adds one or more access methods. For QR_CODE, optional quantity creates multiple distinct QR methods with generated values; optional printThermalOnCreate queues a thermal ticket print per created QR.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AccessMethodsPostResponse}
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
    public AccessMethodsPostResponse post(@jakarta.annotation.Nonnull final AccessMethodsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AccessMethodsPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists all access methods with filtering, sorting, and pagination
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists all access methods with filtering, sorting, and pagination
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
     * Adds one or more access methods. For QR_CODE, optional quantity creates multiple distinct QR methods with generated values; optional printThermalOnCreate queues a thermal ticket print per created QR.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AccessMethodsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Adds one or more access methods. For QR_CODE, optional quantity creates multiple distinct QR methods with generated values; optional printThermalOnCreate queues a thermal ticket print per created QR.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AccessMethodsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link AccessMethodsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessMethodsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AccessMethodsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists all access methods with filtering, sorting, and pagination
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessLogEntryId;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public Boolean autoConvertToLpr;
        @jakarta.annotation.Nullable
        public String brand;
        @jakarta.annotation.Nullable
        public String color;
        @jakarta.annotation.Nullable
        public String comments;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public Boolean doNotAutoExtend;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasAccessLogEntries;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasLastAccessLogEntry;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessLogEntries;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoLastAccessLogEntry;
        @jakarta.annotation.Nullable
        public Boolean hasNoOperations;
        @jakarta.annotation.Nullable
        public Boolean hasNoPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservation;
        @jakarta.annotation.Nullable
        public Boolean hasNoVehiclePresences;
        @jakarta.annotation.Nullable
        public Boolean hasNoWalletPasses;
        @jakarta.annotation.Nullable
        public Boolean hasOperations;
        @jakarta.annotation.Nullable
        public Boolean hasPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasReservation;
        @jakarta.annotation.Nullable
        public Boolean hasVehiclePresences;
        @jakarta.annotation.Nullable
        public Boolean hasWalletPasses;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String lastAccessLogAt;
        @jakarta.annotation.Nullable
        public String lastAccessLogEntryId;
        @jakarta.annotation.Nullable
        public String lastSyncedAt;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String model;
        @jakarta.annotation.Nullable
        public String operationId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String periodFrom;
        @jakarta.annotation.Nullable
        public String periodTo;
        @jakarta.annotation.Nullable
        public String printQueueJobId;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String type;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String value;
        @jakarta.annotation.Nullable
        public String vehiclePresenceId;
        @jakarta.annotation.Nullable
        public String walletPassId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("accessLogEntryId", accessLogEntryId);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("autoConvertToLpr", autoConvertToLpr);
            allQueryParams.put("brand", brand);
            allQueryParams.put("color", color);
            allQueryParams.put("comments", comments);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("doNotAutoExtend", doNotAutoExtend);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasAccessLogEntries", hasAccessLogEntries);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasLastAccessLogEntry", hasLastAccessLogEntry);
            allQueryParams.put("hasNoAccessLogEntries", hasNoAccessLogEntries);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoLastAccessLogEntry", hasNoLastAccessLogEntry);
            allQueryParams.put("hasNoOperations", hasNoOperations);
            allQueryParams.put("hasNoPrintQueueJobs", hasNoPrintQueueJobs);
            allQueryParams.put("hasNoReservation", hasNoReservation);
            allQueryParams.put("hasNoVehiclePresences", hasNoVehiclePresences);
            allQueryParams.put("hasNoWalletPasses", hasNoWalletPasses);
            allQueryParams.put("hasOperations", hasOperations);
            allQueryParams.put("hasPrintQueueJobs", hasPrintQueueJobs);
            allQueryParams.put("hasReservation", hasReservation);
            allQueryParams.put("hasVehiclePresences", hasVehiclePresences);
            allQueryParams.put("hasWalletPasses", hasWalletPasses);
            allQueryParams.put("lastAccessLogAt", lastAccessLogAt);
            allQueryParams.put("lastAccessLogEntryId", lastAccessLogEntryId);
            allQueryParams.put("lastSyncedAt", lastSyncedAt);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("model", model);
            allQueryParams.put("operationId", operationId);
            allQueryParams.put("page", page);
            allQueryParams.put("periodFrom", periodFrom);
            allQueryParams.put("periodTo", periodTo);
            allQueryParams.put("printQueueJobId", printQueueJobId);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("search", search);
            allQueryParams.put("status", status);
            allQueryParams.put("type", type);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("value", value);
            allQueryParams.put("vehiclePresenceId", vehiclePresenceId);
            allQueryParams.put("walletPassId", walletPassId);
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
