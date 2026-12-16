package eu.tillor.sdk.generated.orgs.item.controllerstarts;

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
 * Builds and executes requests for operations under /orgs/{organizationId}/controller-starts
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ControllerStartsRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link ControllerStartsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ControllerStartsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controller-starts{?controllerId*,limit*,occurredAt*,page*,paymentPointId*,sortBy*,sortDir*,source*,status*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ControllerStartsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ControllerStartsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/controller-starts{?controllerId*,limit*,occurredAt*,page*,paymentPointId*,sortBy*,sortDir*,source*,status*}", rawUrl);
    }
    /**
     * Lists the starts of machines and showers that charge per start, from QR payments and NFC tag taps, newest first. Without a status filter, checkouts nobody paid (UNPAID) are left out. `summary` counts started and failed starts and their revenue over the same period, controllers and sources. Starts of a deleted controller have `controller: null` and are left out when filtering on `controllerId` or `paymentPointId`.
     * @return a {@link ControllerStartsGetResponse}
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
    public ControllerStartsGetResponse get() {
        return get(null);
    }
    /**
     * Lists the starts of machines and showers that charge per start, from QR payments and NFC tag taps, newest first. Without a status filter, checkouts nobody paid (UNPAID) are left out. `summary` counts started and failed starts and their revenue over the same period, controllers and sources. Starts of a deleted controller have `controller: null` and are left out when filtering on `controllerId` or `paymentPointId`.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ControllerStartsGetResponse}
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
    public ControllerStartsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, ControllerStartsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists the starts of machines and showers that charge per start, from QR payments and NFC tag taps, newest first. Without a status filter, checkouts nobody paid (UNPAID) are left out. `summary` counts started and failed starts and their revenue over the same period, controllers and sources. Starts of a deleted controller have `controller: null` and are left out when filtering on `controllerId` or `paymentPointId`.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists the starts of machines and showers that charge per start, from QR payments and NFC tag taps, newest first. Without a status filter, checkouts nobody paid (UNPAID) are left out. `summary` counts started and failed starts and their revenue over the same period, controllers and sources. Starts of a deleted controller have `controller: null` and are left out when filtering on `controllerId` or `paymentPointId`.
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
     * @return a {@link ControllerStartsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllerStartsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ControllerStartsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists the starts of machines and showers that charge per start, from QR payments and NFC tag taps, newest first. Without a status filter, checkouts nobody paid (UNPAID) are left out. `summary` counts started and failed starts and their revenue over the same period, controllers and sources. Starts of a deleted controller have `controller: null` and are left out when filtering on `controllerId` or `paymentPointId`.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String controllerId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String occurredAt;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentPointId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String source;
        @jakarta.annotation.Nullable
        public String status;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("controllerId", controllerId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("occurredAt", occurredAt);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentPointId", paymentPointId);
            allQueryParams.put("source", source);
            allQueryParams.put("status", status);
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
