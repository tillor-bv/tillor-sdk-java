package eu.tillor.sdk.generated.orgs.item.banktransactions;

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
import eu.tillor.sdk.generated.orgs.item.banktransactions.item.BankTransactionsItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.banktransactions.sync.SyncRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/bank-transactions
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BankTransactionsRequestBuilder extends BaseRequestBuilder {
    /**
     * The sync property
     * @return a {@link SyncRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SyncRequestBuilder sync() {
        return new SyncRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.bankTransactions.item collection
     * @param id Unique identifier of the item
     * @return a {@link BankTransactionsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BankTransactionsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new BankTransactionsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link BankTransactionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BankTransactionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/bank-transactions{?accountId*,amount*,createdAt*,creditorId*,currency*,endToEndId*,executionDate*,externalId*,fee*,hasNoPayment*,hasNoPaymentReport*,hasNoTasks*,hasPayment*,hasPaymentReport*,hasTasks*,include*,limit*,mandateId*,page*,paymentId*,paymentReportId*,sortBy*,sortDir*,taskId*,updatedAt*,valueDate*}", pathParameters);
    }
    /**
     * Instantiates a new {@link BankTransactionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public BankTransactionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/bank-transactions{?accountId*,amount*,createdAt*,creditorId*,currency*,endToEndId*,executionDate*,externalId*,fee*,hasNoPayment*,hasNoPaymentReport*,hasNoTasks*,hasPayment*,hasPaymentReport*,hasTasks*,include*,limit*,mandateId*,page*,paymentId*,paymentReportId*,sortBy*,sortDir*,taskId*,updatedAt*,valueDate*}", rawUrl);
    }
    /**
     * Lists bank account transactions with filtering, sorting, and pagination
     * @return a {@link BankTransactionsGetResponse}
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
    public BankTransactionsGetResponse get() {
        return get(null);
    }
    /**
     * Lists bank account transactions with filtering, sorting, and pagination
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link BankTransactionsGetResponse}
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
    public BankTransactionsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, BankTransactionsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists bank account transactions with filtering, sorting, and pagination
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists bank account transactions with filtering, sorting, and pagination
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
     * @return a {@link BankTransactionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BankTransactionsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new BankTransactionsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists bank account transactions with filtering, sorting, and pagination
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accountId;
        @jakarta.annotation.Nullable
        public Double amount;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String creditorId;
        @jakarta.annotation.Nullable
        public String currency;
        @jakarta.annotation.Nullable
        public String endToEndId;
        @jakarta.annotation.Nullable
        public String executionDate;
        @jakarta.annotation.Nullable
        public String externalId;
        @jakarta.annotation.Nullable
        public Double fee;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayment;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasPayment;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String mandateId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String paymentReportId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String valueDate;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("accountId", accountId);
            allQueryParams.put("amount", amount);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("creditorId", creditorId);
            allQueryParams.put("currency", currency);
            allQueryParams.put("endToEndId", endToEndId);
            allQueryParams.put("executionDate", executionDate);
            allQueryParams.put("externalId", externalId);
            allQueryParams.put("fee", fee);
            allQueryParams.put("hasNoPayment", hasNoPayment);
            allQueryParams.put("hasNoPaymentReport", hasNoPaymentReport);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasPayment", hasPayment);
            allQueryParams.put("hasPaymentReport", hasPaymentReport);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("limit", limit);
            allQueryParams.put("mandateId", mandateId);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("paymentReportId", paymentReportId);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("valueDate", valueDate);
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
