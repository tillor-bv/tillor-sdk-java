package eu.tillor.sdk.generated.orgs.item.taskviews;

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
import eu.tillor.sdk.generated.models.TaskView;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.taskviews.all.AllRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.taskviews.favorite.FavoriteRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.taskviews.followed.FollowedRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.taskviews.groups.GroupsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.taskviews.item.ItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.taskviews.reorder.ReorderRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/task-views
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TaskViewsRequestBuilder extends BaseRequestBuilder {
    /**
     * The all property
     * @return a {@link AllRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AllRequestBuilder all() {
        return new AllRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The favorite property
     * @return a {@link FavoriteRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FavoriteRequestBuilder favorite() {
        return new FavoriteRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The followed property
     * @return a {@link FollowedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FollowedRequestBuilder followed() {
        return new FollowedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The groups property
     * @return a {@link GroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupsRequestBuilder groups() {
        return new GroupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reorder property
     * @return a {@link ReorderRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReorderRequestBuilder reorder() {
        return new ReorderRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.taskViews.item collection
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
     * Instantiates a new {@link TaskViewsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TaskViewsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/task-views{?auditLogId*,color*,createdAt*,definition*,description*,eventLogId*,followId*,hasAuditLogs*,hasEventLogs*,hasFollows*,hasNoAuditLogs*,hasNoEventLogs*,hasNoFollows*,hasNoOwner*,hasNoSharedWith*,hasNoSharedWithGroups*,hasNoShares*,hasNoTasks*,hasNoUserStates*,hasOwner*,hasSharedWith*,hasSharedWithGroups*,hasShares*,hasTasks*,hasUserStates*,icon*,include*,kind*,limit*,name*,ownerId*,page*,scope*,shareId*,sharedWithGroupId*,sharedWithId*,sortBy*,sortDir*,sortOrder*,taskId*,updatedAt*,userStateId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link TaskViewsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TaskViewsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/task-views{?auditLogId*,color*,createdAt*,definition*,description*,eventLogId*,followId*,hasAuditLogs*,hasEventLogs*,hasFollows*,hasNoAuditLogs*,hasNoEventLogs*,hasNoFollows*,hasNoOwner*,hasNoSharedWith*,hasNoSharedWithGroups*,hasNoShares*,hasNoTasks*,hasNoUserStates*,hasOwner*,hasSharedWith*,hasSharedWithGroups*,hasShares*,hasTasks*,hasUserStates*,icon*,include*,kind*,limit*,name*,ownerId*,page*,scope*,shareId*,sharedWithGroupId*,sharedWithId*,sortBy*,sortDir*,sortOrder*,taskId*,updatedAt*,userStateId*}", rawUrl);
    }
    /**
     * Lists the task views visible to the current user: every organization view plus their own personal views.
     * @return a {@link TaskViewsGetResponse}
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
    public TaskViewsGetResponse get() {
        return get(null);
    }
    /**
     * Lists the task views visible to the current user: every organization view plus their own personal views.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TaskViewsGetResponse}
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
    public TaskViewsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, TaskViewsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new manual or smart task view.
     * @param body The request body
     * @return a {@link TaskView}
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
    public TaskView post(@jakarta.annotation.Nonnull final TaskViewsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new manual or smart task view.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TaskView}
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
    public TaskView post(@jakarta.annotation.Nonnull final TaskViewsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, TaskView::createFromDiscriminatorValue);
    }
    /**
     * Lists the task views visible to the current user: every organization view plus their own personal views.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists the task views visible to the current user: every organization view plus their own personal views.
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
     * Creates a new manual or smart task view.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TaskViewsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new manual or smart task view.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TaskViewsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link TaskViewsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TaskViewsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new TaskViewsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists the task views visible to the current user: every organization view plus their own personal views.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String color;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String definition;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String followId;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasFollows;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoFollows;
        @jakarta.annotation.Nullable
        public Boolean hasNoOwner;
        @jakarta.annotation.Nullable
        public Boolean hasNoSharedWith;
        @jakarta.annotation.Nullable
        public Boolean hasNoSharedWithGroups;
        @jakarta.annotation.Nullable
        public Boolean hasNoShares;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasNoUserStates;
        @jakarta.annotation.Nullable
        public Boolean hasOwner;
        @jakarta.annotation.Nullable
        public Boolean hasSharedWith;
        @jakarta.annotation.Nullable
        public Boolean hasSharedWithGroups;
        @jakarta.annotation.Nullable
        public Boolean hasShares;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nullable
        public Boolean hasUserStates;
        @jakarta.annotation.Nullable
        public String icon;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String kind;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public String ownerId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String scope;
        @jakarta.annotation.Nullable
        public String sharedWithGroupId;
        @jakarta.annotation.Nullable
        public String sharedWithId;
        @jakarta.annotation.Nullable
        public String shareId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public Double sortOrder;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String userStateId;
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
            allQueryParams.put("color", color);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("definition", definition);
            allQueryParams.put("description", description);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("followId", followId);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasFollows", hasFollows);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoFollows", hasNoFollows);
            allQueryParams.put("hasNoOwner", hasNoOwner);
            allQueryParams.put("hasNoSharedWith", hasNoSharedWith);
            allQueryParams.put("hasNoSharedWithGroups", hasNoSharedWithGroups);
            allQueryParams.put("hasNoShares", hasNoShares);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasNoUserStates", hasNoUserStates);
            allQueryParams.put("hasOwner", hasOwner);
            allQueryParams.put("hasSharedWith", hasSharedWith);
            allQueryParams.put("hasSharedWithGroups", hasSharedWithGroups);
            allQueryParams.put("hasShares", hasShares);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("hasUserStates", hasUserStates);
            allQueryParams.put("icon", icon);
            allQueryParams.put("kind", kind);
            allQueryParams.put("limit", limit);
            allQueryParams.put("name", name);
            allQueryParams.put("ownerId", ownerId);
            allQueryParams.put("page", page);
            allQueryParams.put("scope", scope);
            allQueryParams.put("shareId", shareId);
            allQueryParams.put("sharedWithGroupId", sharedWithGroupId);
            allQueryParams.put("sharedWithId", sharedWithId);
            allQueryParams.put("sortOrder", sortOrder);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("userStateId", userStateId);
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
