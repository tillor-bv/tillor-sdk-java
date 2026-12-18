package eu.tillor.sdk.generated.orgs.item.printqueue;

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
import eu.tillor.sdk.generated.orgs.item.printqueue.control.ControlRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.printqueue.flush.FlushRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.printqueue.item.PrintQueueItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.printqueue.pause.PauseRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/print-queue
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PrintQueueRequestBuilder extends BaseRequestBuilder {
    /**
     * The control property
     * @return a {@link ControlRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControlRequestBuilder control() {
        return new ControlRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The flush property
     * @return a {@link FlushRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FlushRequestBuilder flush() {
        return new FlushRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The pause property
     * @return a {@link PauseRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PauseRequestBuilder pause() {
        return new PauseRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.printQueue.item collection
     * @param id Unique identifier of the item
     * @return a {@link PrintQueueItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrintQueueItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new PrintQueueItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link PrintQueueRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PrintQueueRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/print-queue{?accessMethodId*,attemptCount*,claimedAt*,createdAt*,dispatchRevision*,documentId*,finishedAt*,hasAccessMethod*,hasDocument*,hasIdentityDocumentScan*,hasInvoice*,hasNoAccessMethod*,hasNoDocument*,hasNoIdentityDocumentScan*,hasNoInvoice*,hasNoPaymentReport*,hasNoTask*,hasPaymentReport*,hasTask*,identityDocumentScanId*,include*,invoiceId*,lastError*,limit*,outcomeUncertain*,page*,paymentReportId*,pdfUrl*,referenceId*,scheduledAt*,sortBy*,sortDir*,status*,taskId*,type*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link PrintQueueRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PrintQueueRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/print-queue{?accessMethodId*,attemptCount*,claimedAt*,createdAt*,dispatchRevision*,documentId*,finishedAt*,hasAccessMethod*,hasDocument*,hasIdentityDocumentScan*,hasInvoice*,hasNoAccessMethod*,hasNoDocument*,hasNoIdentityDocumentScan*,hasNoInvoice*,hasNoPaymentReport*,hasNoTask*,hasPaymentReport*,hasTask*,identityDocumentScanId*,include*,invoiceId*,lastError*,limit*,outcomeUncertain*,page*,paymentReportId*,pdfUrl*,referenceId*,scheduledAt*,sortBy*,sortDir*,status*,taskId*,type*,updatedAt*}", rawUrl);
    }
    /**
     * Lists print queue jobs with pagination, filtering, and sorting. Use status and type filters to monitor pending, processing, completed, or failed jobs.
     * @return a {@link PrintQueueGetResponse}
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
    public PrintQueueGetResponse get() {
        return get(null);
    }
    /**
     * Lists print queue jobs with pagination, filtering, and sorting. Use status and type filters to monitor pending, processing, completed, or failed jobs.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link PrintQueueGetResponse}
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
    public PrintQueueGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, PrintQueueGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists print queue jobs with pagination, filtering, and sorting. Use status and type filters to monitor pending, processing, completed, or failed jobs.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists print queue jobs with pagination, filtering, and sorting. Use status and type filters to monitor pending, processing, completed, or failed jobs.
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
     * @return a {@link PrintQueueRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrintQueueRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new PrintQueueRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists print queue jobs with pagination, filtering, and sorting. Use status and type filters to monitor pending, processing, completed, or failed jobs.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessMethodId;
        @jakarta.annotation.Nullable
        public Double attemptCount;
        @jakarta.annotation.Nullable
        public String claimedAt;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public Double dispatchRevision;
        @jakarta.annotation.Nullable
        public String documentId;
        @jakarta.annotation.Nullable
        public String finishedAt;
        @jakarta.annotation.Nullable
        public Boolean hasAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasDocument;
        @jakarta.annotation.Nullable
        public Boolean hasIdentityDocumentScan;
        @jakarta.annotation.Nullable
        public Boolean hasInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasNoDocument;
        @jakarta.annotation.Nullable
        public Boolean hasNoIdentityDocumentScan;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasNoTask;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasTask;
        @jakarta.annotation.Nullable
        public String identityDocumentScanId;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public String lastError;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public Boolean outcomeUncertain;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentReportId;
        @jakarta.annotation.Nullable
        public String pdfUrl;
        @jakarta.annotation.Nullable
        public String referenceId;
        @jakarta.annotation.Nullable
        public String scheduledAt;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String type;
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
            allQueryParams.put("accessMethodId", accessMethodId);
            allQueryParams.put("attemptCount", attemptCount);
            allQueryParams.put("claimedAt", claimedAt);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("dispatchRevision", dispatchRevision);
            allQueryParams.put("documentId", documentId);
            allQueryParams.put("finishedAt", finishedAt);
            allQueryParams.put("hasAccessMethod", hasAccessMethod);
            allQueryParams.put("hasDocument", hasDocument);
            allQueryParams.put("hasIdentityDocumentScan", hasIdentityDocumentScan);
            allQueryParams.put("hasInvoice", hasInvoice);
            allQueryParams.put("hasNoAccessMethod", hasNoAccessMethod);
            allQueryParams.put("hasNoDocument", hasNoDocument);
            allQueryParams.put("hasNoIdentityDocumentScan", hasNoIdentityDocumentScan);
            allQueryParams.put("hasNoInvoice", hasNoInvoice);
            allQueryParams.put("hasNoPaymentReport", hasNoPaymentReport);
            allQueryParams.put("hasNoTask", hasNoTask);
            allQueryParams.put("hasPaymentReport", hasPaymentReport);
            allQueryParams.put("hasTask", hasTask);
            allQueryParams.put("identityDocumentScanId", identityDocumentScanId);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("lastError", lastError);
            allQueryParams.put("limit", limit);
            allQueryParams.put("outcomeUncertain", outcomeUncertain);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentReportId", paymentReportId);
            allQueryParams.put("pdfUrl", pdfUrl);
            allQueryParams.put("referenceId", referenceId);
            allQueryParams.put("scheduledAt", scheduledAt);
            allQueryParams.put("status", status);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("type", type);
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
}
