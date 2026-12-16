package eu.tillor.sdk.generated.orgs.item.integrationalarms;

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
import eu.tillor.sdk.generated.orgs.item.integrationalarms.item.IntegrationAlarmsItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/integration-alarms
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IntegrationAlarmsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.integrationAlarms.item collection
     * @param id Unique identifier of the item
     * @return a {@link IntegrationAlarmsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntegrationAlarmsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new IntegrationAlarmsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link IntegrationAlarmsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IntegrationAlarmsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/integration-alarms{?createdAt*,externalId*,hasIcyController*,hasMeter*,hasNoIcyController*,hasNoMeter*,icyControllerId*,include*,limit*,message*,metadata*,meterId*,page*,resolvedAt*,search*,sortBy*,sortDir*,startedAt*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link IntegrationAlarmsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IntegrationAlarmsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/integration-alarms{?createdAt*,externalId*,hasIcyController*,hasMeter*,hasNoIcyController*,hasNoMeter*,icyControllerId*,include*,limit*,message*,metadata*,meterId*,page*,resolvedAt*,search*,sortBy*,sortDir*,startedAt*,updatedAt*}", rawUrl);
    }
    /**
     * Lists alarms raised by integrated systems, on a meter or on an ICY controller, with pagination, filtering, and sorting. Filter by meter, controller, resolution state, dates, and message. Optional search matches message, external ID, or meter name. Include `meter` or `icyController` for the device the alarm is on; exactly one of `meterId` and `icyControllerId` is set.
     * @return a {@link IntegrationAlarmsGetResponse}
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
    public IntegrationAlarmsGetResponse get() {
        return get(null);
    }
    /**
     * Lists alarms raised by integrated systems, on a meter or on an ICY controller, with pagination, filtering, and sorting. Filter by meter, controller, resolution state, dates, and message. Optional search matches message, external ID, or meter name. Include `meter` or `icyController` for the device the alarm is on; exactly one of `meterId` and `icyControllerId` is set.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link IntegrationAlarmsGetResponse}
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
    public IntegrationAlarmsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, IntegrationAlarmsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists alarms raised by integrated systems, on a meter or on an ICY controller, with pagination, filtering, and sorting. Filter by meter, controller, resolution state, dates, and message. Optional search matches message, external ID, or meter name. Include `meter` or `icyController` for the device the alarm is on; exactly one of `meterId` and `icyControllerId` is set.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists alarms raised by integrated systems, on a meter or on an ICY controller, with pagination, filtering, and sorting. Filter by meter, controller, resolution state, dates, and message. Optional search matches message, external ID, or meter name. Include `meter` or `icyController` for the device the alarm is on; exactly one of `meterId` and `icyControllerId` is set.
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
     * @return a {@link IntegrationAlarmsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntegrationAlarmsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new IntegrationAlarmsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists alarms raised by integrated systems, on a meter or on an ICY controller, with pagination, filtering, and sorting. Filter by meter, controller, resolution state, dates, and message. Optional search matches message, external ID, or meter name. Include `meter` or `icyController` for the device the alarm is on; exactly one of `meterId` and `icyControllerId` is set.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String externalId;
        @jakarta.annotation.Nullable
        public Boolean hasIcyController;
        @jakarta.annotation.Nullable
        public Boolean hasMeter;
        @jakarta.annotation.Nullable
        public Boolean hasNoIcyController;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeter;
        @jakarta.annotation.Nullable
        public String icyControllerId;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String message;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String meterId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String resolvedAt;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String startedAt;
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
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("externalId", externalId);
            allQueryParams.put("hasIcyController", hasIcyController);
            allQueryParams.put("hasMeter", hasMeter);
            allQueryParams.put("hasNoIcyController", hasNoIcyController);
            allQueryParams.put("hasNoMeter", hasNoMeter);
            allQueryParams.put("icyControllerId", icyControllerId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("message", message);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("meterId", meterId);
            allQueryParams.put("page", page);
            allQueryParams.put("resolvedAt", resolvedAt);
            allQueryParams.put("search", search);
            allQueryParams.put("startedAt", startedAt);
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
