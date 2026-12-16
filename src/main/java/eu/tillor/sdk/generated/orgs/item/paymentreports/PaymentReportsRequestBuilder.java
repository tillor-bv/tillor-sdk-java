package eu.tillor.sdk.generated.orgs.item.paymentreports;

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
import eu.tillor.sdk.generated.orgs.item.paymentreports.export.ExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.paymentreports.item.PaymentReportsItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/payment-reports
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaymentReportsRequestBuilder extends BaseRequestBuilder {
    /**
     * The export property
     * @return a {@link ExportRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExportRequestBuilder export() {
        return new ExportRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.paymentReports.item collection
     * @param id Unique identifier of the item
     * @return a {@link PaymentReportsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentReportsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new PaymentReportsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link PaymentReportsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentReportsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payment-reports{?bankAccountTransactionId*,commentId*,createdAt*,displayId*,eventLogId*,hasBankAccountTransactions*,hasComments*,hasEventLogs*,hasNoBankAccountTransactions*,hasNoComments*,hasNoEventLogs*,hasNoPayments*,hasNoPrintQueueJobs*,hasPayments*,hasPrintQueueJobs*,include*,limit*,metadata*,mollieSettlement*,mollieSettlementId*,page*,paymentCount*,paymentId*,printQueueJobId*,reportDate*,search*,sortBy*,sortDir*,status*,totalAmount*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link PaymentReportsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentReportsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payment-reports{?bankAccountTransactionId*,commentId*,createdAt*,displayId*,eventLogId*,hasBankAccountTransactions*,hasComments*,hasEventLogs*,hasNoBankAccountTransactions*,hasNoComments*,hasNoEventLogs*,hasNoPayments*,hasNoPrintQueueJobs*,hasPayments*,hasPrintQueueJobs*,include*,limit*,metadata*,mollieSettlement*,mollieSettlementId*,page*,paymentCount*,paymentId*,printQueueJobId*,reportDate*,search*,sortBy*,sortDir*,status*,totalAmount*,updatedAt*}", rawUrl);
    }
    /**
     * Lists all payment reports with filtering, sorting, and pagination.
     * @return a {@link PaymentReportsGetResponse}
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
    public PaymentReportsGetResponse get() {
        return get(null);
    }
    /**
     * Lists all payment reports with filtering, sorting, and pagination.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link PaymentReportsGetResponse}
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
    public PaymentReportsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, PaymentReportsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists all payment reports with filtering, sorting, and pagination.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists all payment reports with filtering, sorting, and pagination.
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
     * @return a {@link PaymentReportsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentReportsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new PaymentReportsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists all payment reports with filtering, sorting, and pagination.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String bankAccountTransactionId;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String displayId;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasBankAccountTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoBankAccountTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayments;
        @jakarta.annotation.Nullable
        public Boolean hasNoPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasPayments;
        @jakarta.annotation.Nullable
        public Boolean hasPrintQueueJobs;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String mollieSettlement;
        @jakarta.annotation.Nullable
        public String mollieSettlementId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public Double paymentCount;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String printQueueJobId;
        @jakarta.annotation.Nullable
        public String reportDate;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public Double totalAmount;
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
            allQueryParams.put("bankAccountTransactionId", bankAccountTransactionId);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("displayId", displayId);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasBankAccountTransactions", hasBankAccountTransactions);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNoBankAccountTransactions", hasNoBankAccountTransactions);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoPayments", hasNoPayments);
            allQueryParams.put("hasNoPrintQueueJobs", hasNoPrintQueueJobs);
            allQueryParams.put("hasPayments", hasPayments);
            allQueryParams.put("hasPrintQueueJobs", hasPrintQueueJobs);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("mollieSettlement", mollieSettlement);
            allQueryParams.put("mollieSettlementId", mollieSettlementId);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentCount", paymentCount);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("printQueueJobId", printQueueJobId);
            allQueryParams.put("reportDate", reportDate);
            allQueryParams.put("search", search);
            allQueryParams.put("status", status);
            allQueryParams.put("totalAmount", totalAmount);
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
