package eu.tillor.sdk.generated.orgs.item.accesspoints;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.AccessPoint;
import eu.tillor.sdk.generated.models.AccessPointWithRelationsPage;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.accesspoints.item.AccessPointItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accesspoints.unifiprotectplayback.UnifiProtectPlaybackRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/access-points
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessPointsRequestBuilder extends BaseRequestBuilder {
    /**
     * The unifiProtectPlayback property
     * @return a {@link UnifiProtectPlaybackRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnifiProtectPlaybackRequestBuilder unifiProtectPlayback() {
        return new UnifiProtectPlaybackRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.accessPoints.item collection
     * @param accessPointId Unique identifier of the item
     * @return a {@link AccessPointItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessPointItemRequestBuilder byAccessPointId(@jakarta.annotation.Nonnull final String accessPointId) {
        Objects.requireNonNull(accessPointId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("accessPoint%2Did", accessPointId);
        return new AccessPointItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AccessPointsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessPointsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-points{?accessControllerLinkId*,accessLogEntryId*,actuatorType*,auditLogId*,createdAt*,description*,eventLogId*,hasAccessControllerLinks*,hasAccessLogEntries*,hasAuditLogs*,hasEventLogs*,hasNoAccessControllerLinks*,hasNoAccessLogEntries*,hasNoAuditLogs*,hasNoEventLogs*,hasNoStateEvents*,hasNoVehiclePresences*,hasStateEvents*,hasVehiclePresences*,include*,isActive*,lastLprHeartbeatAt*,limit*,name*,page*,physicalState*,physicalStateChangedAt*,sortBy*,sortDir*,stateEventId*,type*,updatedAt*,vehiclePresenceId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AccessPointsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccessPointsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-points{?accessControllerLinkId*,accessLogEntryId*,actuatorType*,auditLogId*,createdAt*,description*,eventLogId*,hasAccessControllerLinks*,hasAccessLogEntries*,hasAuditLogs*,hasEventLogs*,hasNoAccessControllerLinks*,hasNoAccessLogEntries*,hasNoAuditLogs*,hasNoEventLogs*,hasNoStateEvents*,hasNoVehiclePresences*,hasStateEvents*,hasVehiclePresences*,include*,isActive*,lastLprHeartbeatAt*,limit*,name*,page*,physicalState*,physicalStateChangedAt*,sortBy*,sortDir*,stateEventId*,type*,updatedAt*,vehiclePresenceId*}", rawUrl);
    }
    /**
     * Lists all access points with filtering, sorting, and pagination
     * @return a {@link AccessPointWithRelationsPage}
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
    public AccessPointWithRelationsPage get() {
        return get(null);
    }
    /**
     * Lists all access points with filtering, sorting, and pagination
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AccessPointWithRelationsPage}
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
    public AccessPointWithRelationsPage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AccessPointWithRelationsPage::createFromDiscriminatorValue);
    }
    /**
     * Creates a new access point
     * @param body The request body
     * @return a {@link AccessPoint}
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
    public AccessPoint post(@jakarta.annotation.Nonnull final AccessPointsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new access point
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AccessPoint}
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
    public AccessPoint post(@jakarta.annotation.Nonnull final AccessPointsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AccessPoint::createFromDiscriminatorValue);
    }
    /**
     * Lists all access points with filtering, sorting, and pagination
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists all access points with filtering, sorting, and pagination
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
     * Creates a new access point
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AccessPointsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new access point
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AccessPointsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link AccessPointsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessPointsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AccessPointsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists all access points with filtering, sorting, and pagination
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessControllerLinkId;
        @jakarta.annotation.Nullable
        public String accessLogEntryId;
        @jakarta.annotation.Nullable
        public String actuatorType;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasAccessControllerLinks;
        @jakarta.annotation.Nullable
        public Boolean hasAccessLogEntries;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessControllerLinks;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessLogEntries;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoStateEvents;
        @jakarta.annotation.Nullable
        public Boolean hasNoVehiclePresences;
        @jakarta.annotation.Nullable
        public Boolean hasStateEvents;
        @jakarta.annotation.Nullable
        public Boolean hasVehiclePresences;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Boolean isActive;
        @jakarta.annotation.Nullable
        public String lastLprHeartbeatAt;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String physicalState;
        @jakarta.annotation.Nullable
        public String physicalStateChangedAt;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String stateEventId;
        @jakarta.annotation.Nullable
        public String type;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String vehiclePresenceId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("accessControllerLinkId", accessControllerLinkId);
            allQueryParams.put("accessLogEntryId", accessLogEntryId);
            allQueryParams.put("actuatorType", actuatorType);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("description", description);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasAccessControllerLinks", hasAccessControllerLinks);
            allQueryParams.put("hasAccessLogEntries", hasAccessLogEntries);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNoAccessControllerLinks", hasNoAccessControllerLinks);
            allQueryParams.put("hasNoAccessLogEntries", hasNoAccessLogEntries);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoStateEvents", hasNoStateEvents);
            allQueryParams.put("hasNoVehiclePresences", hasNoVehiclePresences);
            allQueryParams.put("hasStateEvents", hasStateEvents);
            allQueryParams.put("hasVehiclePresences", hasVehiclePresences);
            allQueryParams.put("isActive", isActive);
            allQueryParams.put("lastLprHeartbeatAt", lastLprHeartbeatAt);
            allQueryParams.put("limit", limit);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("physicalState", physicalState);
            allQueryParams.put("physicalStateChangedAt", physicalStateChangedAt);
            allQueryParams.put("stateEventId", stateEventId);
            allQueryParams.put("type", type);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("vehiclePresenceId", vehiclePresenceId);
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
