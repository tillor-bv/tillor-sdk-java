package eu.tillor.sdk.generated.orgs.item.controllers;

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
import eu.tillor.sdk.generated.orgs.item.controllers.item.ControllersItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/controllers
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllersRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.controllers.item collection
     * @param id Unique identifier of the item
     * @return a {@link ControllersItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllersItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new ControllersItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ControllersRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ControllersRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controllers{?auditLogId*,commandManifest*,controllerGroupId*,controllerSettingsId*,createdAt*,efuseId*,eventLogId*,hasAuditLogs*,hasControllerGroup*,hasEventLogs*,hasNfcTagTransactions*,hasNoAuditLogs*,hasNoControllerGroup*,hasNoEventLogs*,hasNoNfcTagTransactions*,hasNoPaymentPoint*,hasNoTariffPlan*,hasPaymentPoint*,hasTariffPlan*,include*,lastSeenAt*,lastSyncAt*,limit*,metadata*,model*,name*,nfcTagTransactionId*,page*,paymentPointId*,publicKeyPem*,shortCode*,sortBy*,sortDir*,tariffPlanId*,type*,updatedAt*,version*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ControllersRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ControllersRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controllers{?auditLogId*,commandManifest*,controllerGroupId*,controllerSettingsId*,createdAt*,efuseId*,eventLogId*,hasAuditLogs*,hasControllerGroup*,hasEventLogs*,hasNfcTagTransactions*,hasNoAuditLogs*,hasNoControllerGroup*,hasNoEventLogs*,hasNoNfcTagTransactions*,hasNoPaymentPoint*,hasNoTariffPlan*,hasPaymentPoint*,hasTariffPlan*,include*,lastSeenAt*,lastSyncAt*,limit*,metadata*,model*,name*,nfcTagTransactionId*,page*,paymentPointId*,publicKeyPem*,shortCode*,sortBy*,sortDir*,tariffPlanId*,type*,updatedAt*,version*}", rawUrl);
    }
    /**
     * Lists controllers with pagination, filtering, and sorting.
     * @return a {@link ControllersGetResponse}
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
    public ControllersGetResponse get() {
        return get(null);
    }
    /**
     * Lists controllers with pagination, filtering, and sorting.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ControllersGetResponse}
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
    public ControllersGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, ControllersGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists controllers with pagination, filtering, and sorting.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists controllers with pagination, filtering, and sorting.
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
     * @return a {@link ControllersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllersRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ControllersRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists controllers with pagination, filtering, and sorting.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String commandManifest;
        @jakarta.annotation.Nullable
        public String controllerGroupId;
        @jakarta.annotation.Nullable
        public String controllerSettingsId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String efuseId;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasControllerGroup;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNfcTagTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoControllerGroup;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoNfcTagTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentPoint;
        @jakarta.annotation.Nullable
        public Boolean hasNoTariffPlan;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentPoint;
        @jakarta.annotation.Nullable
        public Boolean hasTariffPlan;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String lastSeenAt;
        @jakarta.annotation.Nullable
        public String lastSyncAt;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String model;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public String nfcTagTransactionId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentPointId;
        @jakarta.annotation.Nullable
        public String publicKeyPem;
        @jakarta.annotation.Nullable
        public String shortCode;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String tariffPlanId;
        @jakarta.annotation.Nullable
        public String type;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String version;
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
            allQueryParams.put("commandManifest", commandManifest);
            allQueryParams.put("controllerGroupId", controllerGroupId);
            allQueryParams.put("controllerSettingsId", controllerSettingsId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("efuseId", efuseId);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasControllerGroup", hasControllerGroup);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNfcTagTransactions", hasNfcTagTransactions);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoControllerGroup", hasNoControllerGroup);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoNfcTagTransactions", hasNoNfcTagTransactions);
            allQueryParams.put("hasNoPaymentPoint", hasNoPaymentPoint);
            allQueryParams.put("hasNoTariffPlan", hasNoTariffPlan);
            allQueryParams.put("hasPaymentPoint", hasPaymentPoint);
            allQueryParams.put("hasTariffPlan", hasTariffPlan);
            allQueryParams.put("lastSeenAt", lastSeenAt);
            allQueryParams.put("lastSyncAt", lastSyncAt);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("model", model);
            allQueryParams.put("name", name);
            allQueryParams.put("nfcTagTransactionId", nfcTagTransactionId);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentPointId", paymentPointId);
            allQueryParams.put("publicKeyPem", publicKeyPem);
            allQueryParams.put("shortCode", shortCode);
            allQueryParams.put("tariffPlanId", tariffPlanId);
            allQueryParams.put("type", type);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("version", version);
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
