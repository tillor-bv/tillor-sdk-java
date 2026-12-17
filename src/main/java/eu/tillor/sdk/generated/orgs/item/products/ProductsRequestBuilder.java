package eu.tillor.sdk.generated.orgs.item.products;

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
import eu.tillor.sdk.generated.models.Product;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.products.item.ItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/products
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProductsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.products.item collection
     * @param id Unique identifier of the item
     * @return a {@link ItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("%2Did", id);
        return new ItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ProductsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ProductsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/products{?amountPerUnit*,auditLogId*,configuredActionId*,configuredActionType*,createdAt*,customFields*,description*,disabled*,eventLogId*,extendOccupationId*,guardCustomerLedgerBalance*,hasAuditLogs*,hasConfiguredActions*,hasEventLogs*,hasExtendOccupations*,hasItems*,hasNoAuditLogs*,hasNoConfiguredActions*,hasNoEventLogs*,hasNoExtendOccupations*,hasNoItems*,hasNoPriceChanges*,hasNoTasks*,hasPriceChanges*,hasTasks*,include*,invoiceDescription*,itemId*,ledger*,limit*,metadata*,meterConsumptionCustomerType*,meterConsumptionMeterType*,name*,page*,priceChangeId*,search*,sortBy*,sortDir*,taskId*,taxPercentage*,taxRegime*,updatedAt*,vat*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ProductsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ProductsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/products{?amountPerUnit*,auditLogId*,configuredActionId*,configuredActionType*,createdAt*,customFields*,description*,disabled*,eventLogId*,extendOccupationId*,guardCustomerLedgerBalance*,hasAuditLogs*,hasConfiguredActions*,hasEventLogs*,hasExtendOccupations*,hasItems*,hasNoAuditLogs*,hasNoConfiguredActions*,hasNoEventLogs*,hasNoExtendOccupations*,hasNoItems*,hasNoPriceChanges*,hasNoTasks*,hasPriceChanges*,hasTasks*,include*,invoiceDescription*,itemId*,ledger*,limit*,metadata*,meterConsumptionCustomerType*,meterConsumptionMeterType*,name*,page*,priceChangeId*,search*,sortBy*,sortDir*,taskId*,taxPercentage*,taxRegime*,updatedAt*,vat*}", rawUrl);
    }
    /**
     * Lists all products with optional filtering and sorting. Filter by configured side-effect type via `configuredActionType` (include `null` for products without actions).
     * @return a {@link ProductsGetResponse}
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
    public ProductsGetResponse get() {
        return get(null);
    }
    /**
     * Lists all products with optional filtering and sorting. Filter by configured side-effect type via `configuredActionType` (include `null` for products without actions).
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ProductsGetResponse}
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
    public ProductsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, ProductsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new product.
     * @param body The request body
     * @return a {@link Product}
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
    public Product post(@jakarta.annotation.Nonnull final ProductsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new product.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Product}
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
    public Product post(@jakarta.annotation.Nonnull final ProductsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, Product::createFromDiscriminatorValue);
    }
    /**
     * Lists all products with optional filtering and sorting. Filter by configured side-effect type via `configuredActionType` (include `null` for products without actions).
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists all products with optional filtering and sorting. Filter by configured side-effect type via `configuredActionType` (include `null` for products without actions).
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
     * Creates a new product.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ProductsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new product.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ProductsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link ProductsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProductsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ProductsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists all products with optional filtering and sorting. Filter by configured side-effect type via `configuredActionType` (include `null` for products without actions).
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public Double amountPerUnit;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String configuredActionId;
        @jakarta.annotation.Nullable
        public String configuredActionType;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public Boolean disabled;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String extendOccupationId;
        @jakarta.annotation.Nullable
        public Boolean guardCustomerLedgerBalance;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasConfiguredActions;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasExtendOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasItems;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoConfiguredActions;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoExtendOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasNoItems;
        @jakarta.annotation.Nullable
        public Boolean hasNoPriceChanges;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasPriceChanges;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceDescription;
        @jakarta.annotation.Nullable
        public String itemId;
        @jakarta.annotation.Nullable
        public Double ledger;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String meterConsumptionCustomerType;
        @jakarta.annotation.Nullable
        public String meterConsumptionMeterType;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String priceChangeId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public Double taxPercentage;
        @jakarta.annotation.Nullable
        public String taxRegime;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String vat;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("amountPerUnit", amountPerUnit);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("configuredActionId", configuredActionId);
            allQueryParams.put("configuredActionType", configuredActionType);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("description", description);
            allQueryParams.put("disabled", disabled);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("extendOccupationId", extendOccupationId);
            allQueryParams.put("guardCustomerLedgerBalance", guardCustomerLedgerBalance);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasConfiguredActions", hasConfiguredActions);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasExtendOccupations", hasExtendOccupations);
            allQueryParams.put("hasItems", hasItems);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoConfiguredActions", hasNoConfiguredActions);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoExtendOccupations", hasNoExtendOccupations);
            allQueryParams.put("hasNoItems", hasNoItems);
            allQueryParams.put("hasNoPriceChanges", hasNoPriceChanges);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasPriceChanges", hasPriceChanges);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("invoiceDescription", invoiceDescription);
            allQueryParams.put("itemId", itemId);
            allQueryParams.put("ledger", ledger);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("meterConsumptionCustomerType", meterConsumptionCustomerType);
            allQueryParams.put("meterConsumptionMeterType", meterConsumptionMeterType);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("priceChangeId", priceChangeId);
            allQueryParams.put("search", search);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("taxPercentage", taxPercentage);
            allQueryParams.put("taxRegime", taxRegime);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("vat", vat);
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
