package eu.tillor.sdk.generated.orgs.item.tasks;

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
import eu.tillor.sdk.generated.models.TaskWithRelations;
import eu.tillor.sdk.generated.models.TaskWithRelationsPage;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.tasks.assigned.AssignedRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasks.item.ItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasks.open.OpenRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasks.shares.SharesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasks.timeentries.TimeEntriesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasks.timetracker.TimeTrackerRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/tasks
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TasksRequestBuilder extends BaseRequestBuilder {
    /**
     * The assigned property
     * @return a {@link AssignedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AssignedRequestBuilder assigned() {
        return new AssignedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The open property
     * @return a {@link OpenRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OpenRequestBuilder open() {
        return new OpenRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The shares property
     * @return a {@link SharesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SharesRequestBuilder shares() {
        return new SharesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The timeEntries property
     * @return a {@link TimeEntriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TimeEntriesRequestBuilder timeEntries() {
        return new TimeEntriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The timeTracker property
     * @return a {@link TimeTrackerRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TimeTrackerRequestBuilder timeTracker() {
        return new TimeTrackerRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.tasks.item collection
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
     * Instantiates a new {@link TasksRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TasksRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks{?actionChosenAt*,actionChosenById*,actionId*,actionNote*,assigneeGroupId*,assigneeId*,assigneeOrderId*,attachmentId*,auditLogId*,bankAccountTransactionId*,blockedById*,blockingId*,chosenActionId*,commentId*,completedAt*,completionLocked*,createdAt*,createdById*,customFields*,customerId*,deadlineNotifiedAt*,description*,dueDate*,eventLogId*,filter*,hasActionChosenBy*,hasActions*,hasAssigneeGroups*,hasAssigneeOrders*,hasAssignees*,hasAttachments*,hasAuditLogs*,hasBankAccountTransactions*,hasBlockedBy*,hasBlocking*,hasChosenAction*,hasComment*,hasComments*,hasCreatedBy*,hasCustomers*,hasEventLogs*,hasInboxThreads*,hasInvoices*,hasLabels*,hasMeters*,hasNoActionChosenBy*,hasNoActions*,hasNoAssigneeGroups*,hasNoAssigneeOrders*,hasNoAssignees*,hasNoAttachments*,hasNoAuditLogs*,hasNoBankAccountTransactions*,hasNoBlockedBy*,hasNoBlocking*,hasNoChosenAction*,hasNoComment*,hasNoComments*,hasNoCreatedBy*,hasNoCustomers*,hasNoEventLogs*,hasNoInboxThreads*,hasNoInvoices*,hasNoLabels*,hasNoMeters*,hasNoParent*,hasNoPrintQueueJobs*,hasNoProducts*,hasNoReservations*,hasNoSubtasks*,hasNoTerrains*,hasNoThreadComments*,hasNoTimeEntries*,hasNoTimeTrackers*,hasNoViewMemberships*,hasNoVoipCalls*,hasParent*,hasPrintQueueJobs*,hasProducts*,hasReservations*,hasSubtasks*,hasTerrains*,hasThreadComments*,hasTimeEntries*,hasTimeTrackers*,hasViewMemberships*,hasVoipCalls*,inboxThreadId*,include*,invoiceId*,labelId*,limit*,metadata*,meterId*,name*,page*,parentId*,printQueueJobId*,priority*,productId*,remindAt*,remindByEmail*,remindByPush*,remindRrule*,reminderSentAt*,reservationId*,search*,sortBy*,sortDir*,sortOrder*,status*,subtaskId*,terrainId*,threadCommentId*,timeEntryId*,timeTrackerId*,updatedAt*,viewMembershipId*,voipCallId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link TasksRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TasksRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/tasks{?actionChosenAt*,actionChosenById*,actionId*,actionNote*,assigneeGroupId*,assigneeId*,assigneeOrderId*,attachmentId*,auditLogId*,bankAccountTransactionId*,blockedById*,blockingId*,chosenActionId*,commentId*,completedAt*,completionLocked*,createdAt*,createdById*,customFields*,customerId*,deadlineNotifiedAt*,description*,dueDate*,eventLogId*,filter*,hasActionChosenBy*,hasActions*,hasAssigneeGroups*,hasAssigneeOrders*,hasAssignees*,hasAttachments*,hasAuditLogs*,hasBankAccountTransactions*,hasBlockedBy*,hasBlocking*,hasChosenAction*,hasComment*,hasComments*,hasCreatedBy*,hasCustomers*,hasEventLogs*,hasInboxThreads*,hasInvoices*,hasLabels*,hasMeters*,hasNoActionChosenBy*,hasNoActions*,hasNoAssigneeGroups*,hasNoAssigneeOrders*,hasNoAssignees*,hasNoAttachments*,hasNoAuditLogs*,hasNoBankAccountTransactions*,hasNoBlockedBy*,hasNoBlocking*,hasNoChosenAction*,hasNoComment*,hasNoComments*,hasNoCreatedBy*,hasNoCustomers*,hasNoEventLogs*,hasNoInboxThreads*,hasNoInvoices*,hasNoLabels*,hasNoMeters*,hasNoParent*,hasNoPrintQueueJobs*,hasNoProducts*,hasNoReservations*,hasNoSubtasks*,hasNoTerrains*,hasNoThreadComments*,hasNoTimeEntries*,hasNoTimeTrackers*,hasNoViewMemberships*,hasNoVoipCalls*,hasParent*,hasPrintQueueJobs*,hasProducts*,hasReservations*,hasSubtasks*,hasTerrains*,hasThreadComments*,hasTimeEntries*,hasTimeTrackers*,hasViewMemberships*,hasVoipCalls*,inboxThreadId*,include*,invoiceId*,labelId*,limit*,metadata*,meterId*,name*,page*,parentId*,printQueueJobId*,priority*,productId*,remindAt*,remindByEmail*,remindByPush*,remindRrule*,reminderSentAt*,reservationId*,search*,sortBy*,sortDir*,sortOrder*,status*,subtaskId*,terrainId*,threadCommentId*,timeEntryId*,timeTrackerId*,updatedAt*,viewMembershipId*,voipCallId*}", rawUrl);
    }
    /**
     * Lists tasks with pagination, filtering, and sorting.
     * @return a {@link TaskWithRelationsPage}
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
    public TaskWithRelationsPage get() {
        return get(null);
    }
    /**
     * Lists tasks with pagination, filtering, and sorting.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TaskWithRelationsPage}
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
    public TaskWithRelationsPage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, TaskWithRelationsPage::createFromDiscriminatorValue);
    }
    /**
     * Creates a new task.
     * @param body The request body
     * @return a {@link TaskWithRelations}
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
    public TaskWithRelations post(@jakarta.annotation.Nonnull final TasksPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new task.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TaskWithRelations}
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
    public TaskWithRelations post(@jakarta.annotation.Nonnull final TasksPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, TaskWithRelations::createFromDiscriminatorValue);
    }
    /**
     * Lists tasks with pagination, filtering, and sorting.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists tasks with pagination, filtering, and sorting.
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
     * Creates a new task.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TasksPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new task.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TasksPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link TasksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TasksRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new TasksRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists tasks with pagination, filtering, and sorting.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String actionChosenAt;
        @jakarta.annotation.Nullable
        public String actionChosenById;
        @jakarta.annotation.Nullable
        public String actionId;
        @jakarta.annotation.Nullable
        public String actionNote;
        @jakarta.annotation.Nullable
        public String assigneeGroupId;
        @jakarta.annotation.Nullable
        public String assigneeId;
        @jakarta.annotation.Nullable
        public String assigneeOrderId;
        @jakarta.annotation.Nullable
        public String attachmentId;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String bankAccountTransactionId;
        @jakarta.annotation.Nullable
        public String blockedById;
        @jakarta.annotation.Nullable
        public String blockingId;
        @jakarta.annotation.Nullable
        public String chosenActionId;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String completedAt;
        @jakarta.annotation.Nullable
        public Boolean completionLocked;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public String deadlineNotifiedAt;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public String dueDate;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String filter;
        @jakarta.annotation.Nullable
        public Boolean hasActionChosenBy;
        @jakarta.annotation.Nullable
        public Boolean hasActions;
        @jakarta.annotation.Nullable
        public Boolean hasAssigneeGroups;
        @jakarta.annotation.Nullable
        public Boolean hasAssigneeOrders;
        @jakarta.annotation.Nullable
        public Boolean hasAssignees;
        @jakarta.annotation.Nullable
        public Boolean hasAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasBankAccountTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasBlockedBy;
        @jakarta.annotation.Nullable
        public Boolean hasBlocking;
        @jakarta.annotation.Nullable
        public Boolean hasChosenAction;
        @jakarta.annotation.Nullable
        public Boolean hasComment;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasCustomers;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasInboxThreads;
        @jakarta.annotation.Nullable
        public Boolean hasInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasLabels;
        @jakarta.annotation.Nullable
        public Boolean hasMeters;
        @jakarta.annotation.Nullable
        public Boolean hasNoActionChosenBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoActions;
        @jakarta.annotation.Nullable
        public Boolean hasNoAssigneeGroups;
        @jakarta.annotation.Nullable
        public Boolean hasNoAssigneeOrders;
        @jakarta.annotation.Nullable
        public Boolean hasNoAssignees;
        @jakarta.annotation.Nullable
        public Boolean hasNoAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoBankAccountTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasNoBlockedBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoBlocking;
        @jakarta.annotation.Nullable
        public Boolean hasNoChosenAction;
        @jakarta.annotation.Nullable
        public Boolean hasNoComment;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomers;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoInboxThreads;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasNoLabels;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeters;
        @jakarta.annotation.Nullable
        public Boolean hasNoParent;
        @jakarta.annotation.Nullable
        public Boolean hasNoPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasNoProducts;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservations;
        @jakarta.annotation.Nullable
        public Boolean hasNoSubtasks;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrains;
        @jakarta.annotation.Nullable
        public Boolean hasNoThreadComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoTimeEntries;
        @jakarta.annotation.Nullable
        public Boolean hasNoTimeTrackers;
        @jakarta.annotation.Nullable
        public Boolean hasNoViewMemberships;
        @jakarta.annotation.Nullable
        public Boolean hasNoVoipCalls;
        @jakarta.annotation.Nullable
        public Boolean hasParent;
        @jakarta.annotation.Nullable
        public Boolean hasPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasProducts;
        @jakarta.annotation.Nullable
        public Boolean hasReservations;
        @jakarta.annotation.Nullable
        public Boolean hasSubtasks;
        @jakarta.annotation.Nullable
        public Boolean hasTerrains;
        @jakarta.annotation.Nullable
        public Boolean hasThreadComments;
        @jakarta.annotation.Nullable
        public Boolean hasTimeEntries;
        @jakarta.annotation.Nullable
        public Boolean hasTimeTrackers;
        @jakarta.annotation.Nullable
        public Boolean hasViewMemberships;
        @jakarta.annotation.Nullable
        public Boolean hasVoipCalls;
        @jakarta.annotation.Nullable
        public String inboxThreadId;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public String labelId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String meterId;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String parentId;
        @jakarta.annotation.Nullable
        public String printQueueJobId;
        @jakarta.annotation.Nullable
        public String priority;
        @jakarta.annotation.Nullable
        public String productId;
        @jakarta.annotation.Nullable
        public String remindAt;
        @jakarta.annotation.Nullable
        public Boolean remindByEmail;
        @jakarta.annotation.Nullable
        public Boolean remindByPush;
        @jakarta.annotation.Nullable
        public String reminderSentAt;
        @jakarta.annotation.Nullable
        public String remindRrule;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public Double sortOrder;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String subtaskId;
        @jakarta.annotation.Nullable
        public String terrainId;
        @jakarta.annotation.Nullable
        public String threadCommentId;
        @jakarta.annotation.Nullable
        public String timeEntryId;
        @jakarta.annotation.Nullable
        public String timeTrackerId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String viewMembershipId;
        @jakarta.annotation.Nullable
        public String voipCallId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("actionChosenAt", actionChosenAt);
            allQueryParams.put("actionChosenById", actionChosenById);
            allQueryParams.put("actionId", actionId);
            allQueryParams.put("actionNote", actionNote);
            allQueryParams.put("assigneeGroupId", assigneeGroupId);
            allQueryParams.put("assigneeId", assigneeId);
            allQueryParams.put("assigneeOrderId", assigneeOrderId);
            allQueryParams.put("attachmentId", attachmentId);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("bankAccountTransactionId", bankAccountTransactionId);
            allQueryParams.put("blockedById", blockedById);
            allQueryParams.put("blockingId", blockingId);
            allQueryParams.put("chosenActionId", chosenActionId);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("completedAt", completedAt);
            allQueryParams.put("completionLocked", completionLocked);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("deadlineNotifiedAt", deadlineNotifiedAt);
            allQueryParams.put("description", description);
            allQueryParams.put("dueDate", dueDate);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("filter", filter);
            allQueryParams.put("hasActionChosenBy", hasActionChosenBy);
            allQueryParams.put("hasActions", hasActions);
            allQueryParams.put("hasAssigneeGroups", hasAssigneeGroups);
            allQueryParams.put("hasAssigneeOrders", hasAssigneeOrders);
            allQueryParams.put("hasAssignees", hasAssignees);
            allQueryParams.put("hasAttachments", hasAttachments);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasBankAccountTransactions", hasBankAccountTransactions);
            allQueryParams.put("hasBlockedBy", hasBlockedBy);
            allQueryParams.put("hasBlocking", hasBlocking);
            allQueryParams.put("hasChosenAction", hasChosenAction);
            allQueryParams.put("hasComment", hasComment);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasCreatedBy", hasCreatedBy);
            allQueryParams.put("hasCustomers", hasCustomers);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasInboxThreads", hasInboxThreads);
            allQueryParams.put("hasInvoices", hasInvoices);
            allQueryParams.put("hasLabels", hasLabels);
            allQueryParams.put("hasMeters", hasMeters);
            allQueryParams.put("hasNoActionChosenBy", hasNoActionChosenBy);
            allQueryParams.put("hasNoActions", hasNoActions);
            allQueryParams.put("hasNoAssigneeGroups", hasNoAssigneeGroups);
            allQueryParams.put("hasNoAssigneeOrders", hasNoAssigneeOrders);
            allQueryParams.put("hasNoAssignees", hasNoAssignees);
            allQueryParams.put("hasNoAttachments", hasNoAttachments);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoBankAccountTransactions", hasNoBankAccountTransactions);
            allQueryParams.put("hasNoBlockedBy", hasNoBlockedBy);
            allQueryParams.put("hasNoBlocking", hasNoBlocking);
            allQueryParams.put("hasNoChosenAction", hasNoChosenAction);
            allQueryParams.put("hasNoComment", hasNoComment);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoCreatedBy", hasNoCreatedBy);
            allQueryParams.put("hasNoCustomers", hasNoCustomers);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoInboxThreads", hasNoInboxThreads);
            allQueryParams.put("hasNoInvoices", hasNoInvoices);
            allQueryParams.put("hasNoLabels", hasNoLabels);
            allQueryParams.put("hasNoMeters", hasNoMeters);
            allQueryParams.put("hasNoParent", hasNoParent);
            allQueryParams.put("hasNoPrintQueueJobs", hasNoPrintQueueJobs);
            allQueryParams.put("hasNoProducts", hasNoProducts);
            allQueryParams.put("hasNoReservations", hasNoReservations);
            allQueryParams.put("hasNoSubtasks", hasNoSubtasks);
            allQueryParams.put("hasNoTerrains", hasNoTerrains);
            allQueryParams.put("hasNoThreadComments", hasNoThreadComments);
            allQueryParams.put("hasNoTimeEntries", hasNoTimeEntries);
            allQueryParams.put("hasNoTimeTrackers", hasNoTimeTrackers);
            allQueryParams.put("hasNoViewMemberships", hasNoViewMemberships);
            allQueryParams.put("hasNoVoipCalls", hasNoVoipCalls);
            allQueryParams.put("hasParent", hasParent);
            allQueryParams.put("hasPrintQueueJobs", hasPrintQueueJobs);
            allQueryParams.put("hasProducts", hasProducts);
            allQueryParams.put("hasReservations", hasReservations);
            allQueryParams.put("hasSubtasks", hasSubtasks);
            allQueryParams.put("hasTerrains", hasTerrains);
            allQueryParams.put("hasThreadComments", hasThreadComments);
            allQueryParams.put("hasTimeEntries", hasTimeEntries);
            allQueryParams.put("hasTimeTrackers", hasTimeTrackers);
            allQueryParams.put("hasViewMemberships", hasViewMemberships);
            allQueryParams.put("hasVoipCalls", hasVoipCalls);
            allQueryParams.put("inboxThreadId", inboxThreadId);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("labelId", labelId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("meterId", meterId);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("parentId", parentId);
            allQueryParams.put("printQueueJobId", printQueueJobId);
            allQueryParams.put("priority", priority);
            allQueryParams.put("productId", productId);
            allQueryParams.put("remindAt", remindAt);
            allQueryParams.put("remindByEmail", remindByEmail);
            allQueryParams.put("remindByPush", remindByPush);
            allQueryParams.put("remindRrule", remindRrule);
            allQueryParams.put("reminderSentAt", reminderSentAt);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("search", search);
            allQueryParams.put("sortOrder", sortOrder);
            allQueryParams.put("status", status);
            allQueryParams.put("subtaskId", subtaskId);
            allQueryParams.put("terrainId", terrainId);
            allQueryParams.put("threadCommentId", threadCommentId);
            allQueryParams.put("timeEntryId", timeEntryId);
            allQueryParams.put("timeTrackerId", timeTrackerId);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("viewMembershipId", viewMembershipId);
            allQueryParams.put("voipCallId", voipCallId);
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
