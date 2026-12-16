package eu.tillor.sdk.generated.orgs.item.invoiceitems;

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
import eu.tillor.sdk.generated.orgs.item.invoiceitems.item.InvoiceItemsItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/invoice-items
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InvoiceItemsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.invoiceItems.item collection
     * @param id Unique identifier of the item
     * @return a {@link InvoiceItemsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceItemsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new InvoiceItemsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link InvoiceItemsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public InvoiceItemsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/invoice-items{?actionId*,amountPerUnit*,amountPerUnitWithTax*,amountSubtotal*,amountTax*,amountTotal*,childLineId*,createdAt*,description*,displaySequence*,hasActions*,hasChildLines*,hasNoActions*,hasNoChildLines*,hasNoProduct*,hasNoReservation*,hasProduct*,hasReservation*,include*,invoiceId*,ledger*,limit*,page*,parentItemId*,productId*,quantity*,quoteLineKey*,reservationId*,search*,sortBy*,sortDir*,style*,taxPercentage*,taxRegime*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link InvoiceItemsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public InvoiceItemsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/invoice-items{?actionId*,amountPerUnit*,amountPerUnitWithTax*,amountSubtotal*,amountTax*,amountTotal*,childLineId*,createdAt*,description*,displaySequence*,hasActions*,hasChildLines*,hasNoActions*,hasNoChildLines*,hasNoProduct*,hasNoReservation*,hasProduct*,hasReservation*,include*,invoiceId*,ledger*,limit*,page*,parentItemId*,productId*,quantity*,quoteLineKey*,reservationId*,search*,sortBy*,sortDir*,style*,taxPercentage*,taxRegime*,updatedAt*}", rawUrl);
    }
    /**
     * Lists invoice line items with pagination, sorting, and filters. Optional `search` matches line description, invoice display id, product name, and numeric quantity or amounts. Default sort follows display sequence.
     * @return a {@link InvoiceItemsGetResponse}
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
    public InvoiceItemsGetResponse get() {
        return get(null);
    }
    /**
     * Lists invoice line items with pagination, sorting, and filters. Optional `search` matches line description, invoice display id, product name, and numeric quantity or amounts. Default sort follows display sequence.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link InvoiceItemsGetResponse}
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
    public InvoiceItemsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, InvoiceItemsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists invoice line items with pagination, sorting, and filters. Optional `search` matches line description, invoice display id, product name, and numeric quantity or amounts. Default sort follows display sequence.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists invoice line items with pagination, sorting, and filters. Optional `search` matches line description, invoice display id, product name, and numeric quantity or amounts. Default sort follows display sequence.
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
     * @return a {@link InvoiceItemsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceItemsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new InvoiceItemsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists invoice line items with pagination, sorting, and filters. Optional `search` matches line description, invoice display id, product name, and numeric quantity or amounts. Default sort follows display sequence.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String actionId;
        @jakarta.annotation.Nullable
        public Double amountPerUnit;
        @jakarta.annotation.Nullable
        public Double amountPerUnitWithTax;
        @jakarta.annotation.Nullable
        public Double amountSubtotal;
        @jakarta.annotation.Nullable
        public Double amountTax;
        @jakarta.annotation.Nullable
        public Double amountTotal;
        @jakarta.annotation.Nullable
        public String childLineId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public Double displaySequence;
        @jakarta.annotation.Nullable
        public Boolean hasActions;
        @jakarta.annotation.Nullable
        public Boolean hasChildLines;
        @jakarta.annotation.Nullable
        public Boolean hasNoActions;
        @jakarta.annotation.Nullable
        public Boolean hasNoChildLines;
        @jakarta.annotation.Nullable
        public Boolean hasNoProduct;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservation;
        @jakarta.annotation.Nullable
        public Boolean hasProduct;
        @jakarta.annotation.Nullable
        public Boolean hasReservation;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public Double ledger;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String parentItemId;
        @jakarta.annotation.Nullable
        public String productId;
        @jakarta.annotation.Nullable
        public Double quantity;
        @jakarta.annotation.Nullable
        public String quoteLineKey;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String style;
        @jakarta.annotation.Nullable
        public Double taxPercentage;
        @jakarta.annotation.Nullable
        public String taxRegime;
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
            allQueryParams.put("actionId", actionId);
            allQueryParams.put("amountPerUnit", amountPerUnit);
            allQueryParams.put("amountPerUnitWithTax", amountPerUnitWithTax);
            allQueryParams.put("amountSubtotal", amountSubtotal);
            allQueryParams.put("amountTax", amountTax);
            allQueryParams.put("amountTotal", amountTotal);
            allQueryParams.put("childLineId", childLineId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("description", description);
            allQueryParams.put("displaySequence", displaySequence);
            allQueryParams.put("hasActions", hasActions);
            allQueryParams.put("hasChildLines", hasChildLines);
            allQueryParams.put("hasNoActions", hasNoActions);
            allQueryParams.put("hasNoChildLines", hasNoChildLines);
            allQueryParams.put("hasNoProduct", hasNoProduct);
            allQueryParams.put("hasNoReservation", hasNoReservation);
            allQueryParams.put("hasProduct", hasProduct);
            allQueryParams.put("hasReservation", hasReservation);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("ledger", ledger);
            allQueryParams.put("limit", limit);
            allQueryParams.put("page", page);
            allQueryParams.put("parentItemId", parentItemId);
            allQueryParams.put("productId", productId);
            allQueryParams.put("quantity", quantity);
            allQueryParams.put("quoteLineKey", quoteLineKey);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("search", search);
            allQueryParams.put("style", style);
            allQueryParams.put("taxPercentage", taxPercentage);
            allQueryParams.put("taxRegime", taxRegime);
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
