package eu.tillor.sdk.generated.orgs.item.nfctagtransactions;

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
import eu.tillor.sdk.generated.orgs.item.nfctagtransactions.item.NfcTagTransactionsItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tag-transactions
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcTagTransactionsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.nfcTagTransactions.item collection
     * @param id Unique identifier of the item
     * @return a {@link NfcTagTransactionsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagTransactionsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new NfcTagTransactionsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link NfcTagTransactionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NfcTagTransactionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tag-transactions{?actorId*,actorType*,amount*,cancelReason*,cardBalanceAfter*,cardBalanceBefore*,confirmedAt*,controllerId*,controllerSequence*,createdAt*,description*,expiresAt*,hasController*,hasNoController*,include*,limit*,medium*,nfcTagId*,occurredAt*,origin*,page*,projectedBalance*,reasonTranslationData*,reasonTranslationKey*,sortBy*,sortDir*,status*,syncedAt*,tapId*,transactionId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link NfcTagTransactionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NfcTagTransactionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tag-transactions{?actorId*,actorType*,amount*,cancelReason*,cardBalanceAfter*,cardBalanceBefore*,confirmedAt*,controllerId*,controllerSequence*,createdAt*,description*,expiresAt*,hasController*,hasNoController*,include*,limit*,medium*,nfcTagId*,occurredAt*,origin*,page*,projectedBalance*,reasonTranslationData*,reasonTranslationKey*,sortBy*,sortDir*,status*,syncedAt*,tapId*,transactionId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists NFC tag transactions with pagination, filtering, and sorting. Use include parameter to include relations like nfcTag, controller.
     * @return a {@link NfcTagTransactionsGetResponse}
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
    public NfcTagTransactionsGetResponse get() {
        return get(null);
    }
    /**
     * Lists NFC tag transactions with pagination, filtering, and sorting. Use include parameter to include relations like nfcTag, controller.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link NfcTagTransactionsGetResponse}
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
    public NfcTagTransactionsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, NfcTagTransactionsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists NFC tag transactions with pagination, filtering, and sorting. Use include parameter to include relations like nfcTag, controller.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists NFC tag transactions with pagination, filtering, and sorting. Use include parameter to include relations like nfcTag, controller.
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
     * @return a {@link NfcTagTransactionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagTransactionsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new NfcTagTransactionsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists NFC tag transactions with pagination, filtering, and sorting. Use include parameter to include relations like nfcTag, controller.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String actorId;
        @jakarta.annotation.Nullable
        public String actorType;
        @jakarta.annotation.Nullable
        public Double amount;
        @jakarta.annotation.Nullable
        public String cancelReason;
        @jakarta.annotation.Nullable
        public Double cardBalanceAfter;
        @jakarta.annotation.Nullable
        public Double cardBalanceBefore;
        @jakarta.annotation.Nullable
        public String confirmedAt;
        @jakarta.annotation.Nullable
        public String controllerId;
        @jakarta.annotation.Nullable
        public Double controllerSequence;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public String expiresAt;
        @jakarta.annotation.Nullable
        public Boolean hasController;
        @jakarta.annotation.Nullable
        public Boolean hasNoController;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String medium;
        @jakarta.annotation.Nullable
        public String nfcTagId;
        @jakarta.annotation.Nullable
        public String occurredAt;
        @jakarta.annotation.Nullable
        public String origin;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public Double projectedBalance;
        @jakarta.annotation.Nullable
        public String reasonTranslationData;
        @jakarta.annotation.Nullable
        public String reasonTranslationKey;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String syncedAt;
        @jakarta.annotation.Nullable
        public String tapId;
        @jakarta.annotation.Nullable
        public String transactionId;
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
            allQueryParams.put("actorId", actorId);
            allQueryParams.put("actorType", actorType);
            allQueryParams.put("amount", amount);
            allQueryParams.put("cancelReason", cancelReason);
            allQueryParams.put("cardBalanceAfter", cardBalanceAfter);
            allQueryParams.put("cardBalanceBefore", cardBalanceBefore);
            allQueryParams.put("confirmedAt", confirmedAt);
            allQueryParams.put("controllerId", controllerId);
            allQueryParams.put("controllerSequence", controllerSequence);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("description", description);
            allQueryParams.put("expiresAt", expiresAt);
            allQueryParams.put("hasController", hasController);
            allQueryParams.put("hasNoController", hasNoController);
            allQueryParams.put("limit", limit);
            allQueryParams.put("medium", medium);
            allQueryParams.put("nfcTagId", nfcTagId);
            allQueryParams.put("occurredAt", occurredAt);
            allQueryParams.put("origin", origin);
            allQueryParams.put("page", page);
            allQueryParams.put("projectedBalance", projectedBalance);
            allQueryParams.put("reasonTranslationData", reasonTranslationData);
            allQueryParams.put("reasonTranslationKey", reasonTranslationKey);
            allQueryParams.put("status", status);
            allQueryParams.put("syncedAt", syncedAt);
            allQueryParams.put("tapId", tapId);
            allQueryParams.put("transactionId", transactionId);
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
