package eu.tillor.sdk.generated.orgs.item.accessoperations;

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
import eu.tillor.sdk.generated.orgs.item.accessoperations.item.AccessOperationsItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/access-operations
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessOperationsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.accessOperations.item collection
     * @param id Unique identifier of the item
     * @return a {@link AccessOperationsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessOperationsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new AccessOperationsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AccessOperationsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessOperationsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-operations{?accessControllerId*,accessMethodId*,action*,claimedAt*,commands*,createdAt*,executedAt*,hasAccessController*,hasAccessMethod*,hasNoAccessController*,hasNoAccessMethod*,hasNoTargetCustomer*,hasNoTriggeredBy*,hasTargetCustomer*,hasTriggeredBy*,include*,limit*,page*,responses*,search*,sortBy*,sortDir*,status*,targetAccessMethodType*,targetAccessMethodValue*,targetCustomerId*,targetPeriodFrom*,targetPeriodTo*,triggeredById*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AccessOperationsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessOperationsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-operations{?accessControllerId*,accessMethodId*,action*,claimedAt*,commands*,createdAt*,executedAt*,hasAccessController*,hasAccessMethod*,hasNoAccessController*,hasNoAccessMethod*,hasNoTargetCustomer*,hasNoTriggeredBy*,hasTargetCustomer*,hasTriggeredBy*,include*,limit*,page*,responses*,search*,sortBy*,sortDir*,status*,targetAccessMethodType*,targetAccessMethodValue*,targetCustomerId*,targetPeriodFrom*,targetPeriodTo*,triggeredById*,updatedAt*}", rawUrl);
    }
    /**
     * List Access Method Operations
     * @return a {@link AccessOperationsGetResponse}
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
    public AccessOperationsGetResponse get() {
        return get(null);
    }
    /**
     * List Access Method Operations
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AccessOperationsGetResponse}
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
    public AccessOperationsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AccessOperationsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * List Access Method Operations
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List Access Method Operations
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
     * @return a {@link AccessOperationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessOperationsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AccessOperationsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * List Access Method Operations
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessControllerId;
        @jakarta.annotation.Nullable
        public String accessMethodId;
        @jakarta.annotation.Nullable
        public String action;
        @jakarta.annotation.Nullable
        public String claimedAt;
        @jakarta.annotation.Nullable
        public String commands;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String executedAt;
        @jakarta.annotation.Nullable
        public Boolean hasAccessController;
        @jakarta.annotation.Nullable
        public Boolean hasAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessController;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasNoTargetCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoTriggeredBy;
        @jakarta.annotation.Nullable
        public Boolean hasTargetCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasTriggeredBy;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String responses;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String targetAccessMethodType;
        @jakarta.annotation.Nullable
        public String targetAccessMethodValue;
        @jakarta.annotation.Nullable
        public String targetCustomerId;
        @jakarta.annotation.Nullable
        public String targetPeriodFrom;
        @jakarta.annotation.Nullable
        public String targetPeriodTo;
        @jakarta.annotation.Nullable
        public String triggeredById;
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
            allQueryParams.put("accessControllerId", accessControllerId);
            allQueryParams.put("accessMethodId", accessMethodId);
            allQueryParams.put("action", action);
            allQueryParams.put("claimedAt", claimedAt);
            allQueryParams.put("commands", commands);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("executedAt", executedAt);
            allQueryParams.put("hasAccessController", hasAccessController);
            allQueryParams.put("hasAccessMethod", hasAccessMethod);
            allQueryParams.put("hasNoAccessController", hasNoAccessController);
            allQueryParams.put("hasNoAccessMethod", hasNoAccessMethod);
            allQueryParams.put("hasNoTargetCustomer", hasNoTargetCustomer);
            allQueryParams.put("hasNoTriggeredBy", hasNoTriggeredBy);
            allQueryParams.put("hasTargetCustomer", hasTargetCustomer);
            allQueryParams.put("hasTriggeredBy", hasTriggeredBy);
            allQueryParams.put("limit", limit);
            allQueryParams.put("page", page);
            allQueryParams.put("responses", responses);
            allQueryParams.put("search", search);
            allQueryParams.put("status", status);
            allQueryParams.put("targetAccessMethodType", targetAccessMethodType);
            allQueryParams.put("targetAccessMethodValue", targetAccessMethodValue);
            allQueryParams.put("targetCustomerId", targetCustomerId);
            allQueryParams.put("targetPeriodFrom", targetPeriodFrom);
            allQueryParams.put("targetPeriodTo", targetPeriodTo);
            allQueryParams.put("triggeredById", triggeredById);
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
