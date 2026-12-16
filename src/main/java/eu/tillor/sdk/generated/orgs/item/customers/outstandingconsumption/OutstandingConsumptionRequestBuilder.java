package eu.tillor.sdk.generated.orgs.item.customers.outstandingconsumption;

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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/customers/outstanding-consumption
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OutstandingConsumptionRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link OutstandingConsumptionRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OutstandingConsumptionRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/outstanding-consumption{?autoBillEnabled*,customerType*,hasElectricityOutstanding*,hasGasOutstanding*,hasWaterOutstanding*,lastUtilityInvoiceMinDaysAgo*,limit*,page*,sortBy*,sortDir*}", pathParameters);
    }
    /**
     * Instantiates a new {@link OutstandingConsumptionRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public OutstandingConsumptionRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/outstanding-consumption{?autoBillEnabled*,customerType*,hasElectricityOutstanding*,hasGasOutstanding*,hasWaterOutstanding*,lastUtilityInvoiceMinDaysAgo*,limit*,page*,sortBy*,sortDir*}", rawUrl);
    }
    /**
     * Lists customers with outstanding consumption. Supports pagination, sorting, and filters (no water/electricity/gas outstanding, last utility invoice min days ago, automatic billing).
     * @return a {@link OutstandingConsumptionGetResponse}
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
    public OutstandingConsumptionGetResponse get() {
        return get(null);
    }
    /**
     * Lists customers with outstanding consumption. Supports pagination, sorting, and filters (no water/electricity/gas outstanding, last utility invoice min days ago, automatic billing).
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link OutstandingConsumptionGetResponse}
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
    public OutstandingConsumptionGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, OutstandingConsumptionGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists customers with outstanding consumption. Supports pagination, sorting, and filters (no water/electricity/gas outstanding, last utility invoice min days ago, automatic billing).
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists customers with outstanding consumption. Supports pagination, sorting, and filters (no water/electricity/gas outstanding, last utility invoice min days ago, automatic billing).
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
     * @return a {@link OutstandingConsumptionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OutstandingConsumptionRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new OutstandingConsumptionRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists customers with outstanding consumption. Supports pagination, sorting, and filters (no water/electricity/gas outstanding, last utility invoice min days ago, automatic billing).
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public Boolean autoBillEnabled;
        @jakarta.annotation.Nullable
        public String customerType;
        @jakarta.annotation.Nullable
        public Boolean hasElectricityOutstanding;
        @jakarta.annotation.Nullable
        public Boolean hasGasOutstanding;
        @jakarta.annotation.Nullable
        public Boolean hasWaterOutstanding;
        @jakarta.annotation.Nullable
        public Integer lastUtilityInvoiceMinDaysAgo;
        @jakarta.annotation.Nullable
        public Double limit;
        @jakarta.annotation.Nullable
        public Double page;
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
            allQueryParams.put("autoBillEnabled", autoBillEnabled);
            allQueryParams.put("customerType", customerType);
            allQueryParams.put("hasElectricityOutstanding", hasElectricityOutstanding);
            allQueryParams.put("hasGasOutstanding", hasGasOutstanding);
            allQueryParams.put("hasWaterOutstanding", hasWaterOutstanding);
            allQueryParams.put("lastUtilityInvoiceMinDaysAgo", lastUtilityInvoiceMinDaysAgo);
            allQueryParams.put("limit", limit);
            allQueryParams.put("page", page);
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
