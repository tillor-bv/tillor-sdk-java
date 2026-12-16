package eu.tillor.sdk.generated.orgs.item.accesslogs;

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
import eu.tillor.sdk.generated.orgs.item.accesslogs.export.ExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accesslogs.item.AccessLogsItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/access-logs
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessLogsRequestBuilder extends BaseRequestBuilder {
    /**
     * The export property
     * @return a {@link ExportRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExportRequestBuilder export() {
        return new ExportRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.accessLogs.item collection
     * @param id Unique identifier of the item
     * @return a {@link AccessLogsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessLogsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new AccessLogsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AccessLogsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessLogsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-logs{?accessMethodId*,accessMethodStatus*,accessMethodType*,accessPointId*,createdAt*,customerId*,externalUuid*,hasAccessMethod*,hasAccessPoint*,hasCustomer*,hasMatchedByEntries*,hasMatchedLprEntry*,hasNoAccessMethod*,hasNoAccessPoint*,hasNoCustomer*,hasNoMatchedByEntries*,hasNoMatchedLprEntry*,include*,limit*,matchedByEntryId*,matchedLprEntryId*,metadata*,page*,search*,secondReading*,secondReadingAt*,secondReadingOutcome*,secondReadingPlate*,sortBy*,sortDir*,status*,updatedAt*,value*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AccessLogsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessLogsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-logs{?accessMethodId*,accessMethodStatus*,accessMethodType*,accessPointId*,createdAt*,customerId*,externalUuid*,hasAccessMethod*,hasAccessPoint*,hasCustomer*,hasMatchedByEntries*,hasMatchedLprEntry*,hasNoAccessMethod*,hasNoAccessPoint*,hasNoCustomer*,hasNoMatchedByEntries*,hasNoMatchedLprEntry*,include*,limit*,matchedByEntryId*,matchedLprEntryId*,metadata*,page*,search*,secondReading*,secondReadingAt*,secondReadingOutcome*,secondReadingPlate*,sortBy*,sortDir*,status*,updatedAt*,value*}", rawUrl);
    }
    /**
     * Lists access log entries with filtering, sorting, and pagination
     * @return a {@link AccessLogsGetResponse}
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
    public AccessLogsGetResponse get() {
        return get(null);
    }
    /**
     * Lists access log entries with filtering, sorting, and pagination
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AccessLogsGetResponse}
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
    public AccessLogsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AccessLogsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists access log entries with filtering, sorting, and pagination
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists access log entries with filtering, sorting, and pagination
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
     * @return a {@link AccessLogsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessLogsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AccessLogsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists access log entries with filtering, sorting, and pagination
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessMethodId;
        @jakarta.annotation.Nullable
        public String accessMethodStatus;
        @jakarta.annotation.Nullable
        public String accessMethodType;
        @jakarta.annotation.Nullable
        public String accessPointId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String externalUuid;
        @jakarta.annotation.Nullable
        public Boolean hasAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasAccessPoint;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasMatchedByEntries;
        @jakarta.annotation.Nullable
        public Boolean hasMatchedLprEntry;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessPoint;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoMatchedByEntries;
        @jakarta.annotation.Nullable
        public Boolean hasNoMatchedLprEntry;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String matchedByEntryId;
        @jakarta.annotation.Nullable
        public String matchedLprEntryId;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public String secondReading;
        @jakarta.annotation.Nullable
        public String secondReadingAt;
        @jakarta.annotation.Nullable
        public String secondReadingOutcome;
        @jakarta.annotation.Nullable
        public String secondReadingPlate;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String value;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("accessMethodId", accessMethodId);
            allQueryParams.put("accessMethodStatus", accessMethodStatus);
            allQueryParams.put("accessMethodType", accessMethodType);
            allQueryParams.put("accessPointId", accessPointId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("externalUuid", externalUuid);
            allQueryParams.put("hasAccessMethod", hasAccessMethod);
            allQueryParams.put("hasAccessPoint", hasAccessPoint);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasMatchedByEntries", hasMatchedByEntries);
            allQueryParams.put("hasMatchedLprEntry", hasMatchedLprEntry);
            allQueryParams.put("hasNoAccessMethod", hasNoAccessMethod);
            allQueryParams.put("hasNoAccessPoint", hasNoAccessPoint);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoMatchedByEntries", hasNoMatchedByEntries);
            allQueryParams.put("hasNoMatchedLprEntry", hasNoMatchedLprEntry);
            allQueryParams.put("limit", limit);
            allQueryParams.put("matchedByEntryId", matchedByEntryId);
            allQueryParams.put("matchedLprEntryId", matchedLprEntryId);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("page", page);
            allQueryParams.put("search", search);
            allQueryParams.put("secondReading", secondReading);
            allQueryParams.put("secondReadingAt", secondReadingAt);
            allQueryParams.put("secondReadingOutcome", secondReadingOutcome);
            allQueryParams.put("secondReadingPlate", secondReadingPlate);
            allQueryParams.put("status", status);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("value", value);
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
