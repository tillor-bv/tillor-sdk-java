package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TaskWithRelationsForGetTaskById implements AdditionalDataHolder, Parsable {
    /**
     * The actionChosenAt property
     */
    private OffsetDateTime actionChosenAt;
    /**
     * Only in the response when the request has `include=actionChosenBy`.
     */
    private TaskWithRelationsForGetTaskByIdActionChosenBy actionChosenBy;
    /**
     * The actionChosenById property
     */
    private String actionChosenById;
    /**
     * The actionNote property
     */
    private String actionNote;
    /**
     * Only in the response when the request has `include=actions`.
     */
    private java.util.List<TaskAction> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=assigneeGroups`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdAssigneeGroups> assigneeGroups;
    /**
     * Only in the response when the request has `include=assigneeOrders`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdAssigneeOrders> assigneeOrders;
    /**
     * Only in the response when the request has `include=assignees`.
     */
    private java.util.List<User> assignees;
    /**
     * Only in the response when the request has `include=attachments`.
     */
    private java.util.List<Attachment> attachments;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * Only in the response when the request has `include=bankAccountTransactions`.
     */
    private java.util.List<BankAccountTransaction> bankAccountTransactions;
    /**
     * Only in the response when the request has `include=blockedBy`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdBlockedBy> blockedBy;
    /**
     * Only in the response when the request has `include=blocking`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdBlocking> blocking;
    /**
     * Only in the response when the request has `include=chosenAction`.
     */
    private TaskWithRelationsForGetTaskByIdChosenAction chosenAction;
    /**
     * The chosenActionId property
     */
    private String chosenActionId;
    /**
     * Only in the response when the request has `include=comment`.
     */
    private TaskWithRelationsForGetTaskByIdComment comment;
    /**
     * The commentId property
     */
    private String commentId;
    /**
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdComments> comments;
    /**
     * The completedAt property
     */
    private OffsetDateTime completedAt;
    /**
     * The completionLocked property
     */
    private Boolean completionLocked;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=createdBy`.
     */
    private TaskWithRelationsForGetTaskByIdCreatedBy createdBy;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * Only in the response when the request has `include=customers`.
     */
    private java.util.List<Customer> customers;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The deadlineNotifiedAt property
     */
    private OffsetDateTime deadlineNotifiedAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The dueDate property
     */
    private OffsetDateTime dueDate;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=inboxThreads`.
     */
    private java.util.List<InboxThread> inboxThreads;
    /**
     * Only in the response when the request has `include=invoices`.
     */
    private java.util.List<Invoice> invoices;
    /**
     * Only in the response when the request has `include=labels`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdLabels> labels;
    /**
     * The metadata property
     */
    private TaskWithRelationsForGetTaskByIdMetadata metadata;
    /**
     * Only in the response when the request has `include=meters`.
     */
    private java.util.List<Meter> meters;
    /**
     * The name property
     */
    private String name;
    /**
     * Only in the response when the request has `include=parent`.
     */
    private TaskWithRelationsForGetTaskByIdParent parent;
    /**
     * The parentId property
     */
    private String parentId;
    /**
     * Only in the response when the request has `include=printQueueJobs`.
     */
    private java.util.List<PrintQueueJob> printQueueJobs;
    /**
     * The priority property
     */
    private TaskWithRelationsForGetTaskByIdPriority priority;
    /**
     * Only in the response when the request has `include=products`.
     */
    private java.util.List<Product> products;
    /**
     * The remindAt property
     */
    private OffsetDateTime remindAt;
    /**
     * The remindByEmail property
     */
    private Boolean remindByEmail;
    /**
     * The remindByPush property
     */
    private Boolean remindByPush;
    /**
     * The reminderSentAt property
     */
    private OffsetDateTime reminderSentAt;
    /**
     * The remindRrule property
     */
    private String remindRrule;
    /**
     * Only in the response when the request has `include=reservations`.
     */
    private java.util.List<Reservation> reservations;
    /**
     * The sortOrder property
     */
    private Double sortOrder;
    /**
     * The status property
     */
    private TaskWithRelationsForGetTaskByIdStatus status;
    /**
     * Only in the response when the request has `include=subtasks`.
     */
    private java.util.List<Task> subtasks;
    /**
     * Only in the response when the request has `include=terrains`.
     */
    private java.util.List<Terrain> terrains;
    /**
     * Only in the response when the request has `include=threadComments`.
     */
    private java.util.List<Comment> threadComments;
    /**
     * Only in the response when the request has `include=timeEntries`.
     */
    private java.util.List<TaskTimeEntry> timeEntries;
    /**
     * Only in the response when the request has `include=timeTrackers`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdTimeTrackers> timeTrackers;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Only in the response when the request has `include=viewMemberships`.
     */
    private java.util.List<TaskWithRelationsForGetTaskByIdViewMemberships> viewMemberships;
    /**
     * Only in the response when the request has `include=voipCalls`.
     */
    private java.util.List<VoipCall> voipCalls;
    /**
     * Instantiates a new {@link TaskWithRelationsForGetTaskById} and sets the default values.
     */
    public TaskWithRelationsForGetTaskById() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskWithRelationsForGetTaskById}
     */
    @jakarta.annotation.Nonnull
    public static TaskWithRelationsForGetTaskById createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskWithRelationsForGetTaskById();
    }
    /**
     * Gets the actionChosenAt property value. The actionChosenAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getActionChosenAt() {
        return this.actionChosenAt;
    }
    /**
     * Gets the actionChosenBy property value. Only in the response when the request has `include=actionChosenBy`.
     * @return a {@link TaskWithRelationsForGetTaskByIdActionChosenBy}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdActionChosenBy getActionChosenBy() {
        return this.actionChosenBy;
    }
    /**
     * Gets the actionChosenById property value. The actionChosenById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActionChosenById() {
        return this.actionChosenById;
    }
    /**
     * Gets the actionNote property value. The actionNote property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActionNote() {
        return this.actionNote;
    }
    /**
     * Gets the actions property value. Only in the response when the request has `include=actions`.
     * @return a {@link java.util.List<TaskAction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskAction> getActions() {
        return this.actions;
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return eu.tillor.sdk.internal.Json.nativeValues(this.additionalData);
    }
    /**
     * Gets the assigneeGroups property value. Only in the response when the request has `include=assigneeGroups`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdAssigneeGroups>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdAssigneeGroups> getAssigneeGroups() {
        return this.assigneeGroups;
    }
    /**
     * Gets the assigneeOrders property value. Only in the response when the request has `include=assigneeOrders`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdAssigneeOrders>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdAssigneeOrders> getAssigneeOrders() {
        return this.assigneeOrders;
    }
    /**
     * Gets the assignees property value. Only in the response when the request has `include=assignees`.
     * @return a {@link java.util.List<User>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<User> getAssignees() {
        return this.assignees;
    }
    /**
     * Gets the attachments property value. Only in the response when the request has `include=attachments`.
     * @return a {@link java.util.List<Attachment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Attachment> getAttachments() {
        return this.attachments;
    }
    /**
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the bankAccountTransactions property value. Only in the response when the request has `include=bankAccountTransactions`.
     * @return a {@link java.util.List<BankAccountTransaction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<BankAccountTransaction> getBankAccountTransactions() {
        return this.bankAccountTransactions;
    }
    /**
     * Gets the blockedBy property value. Only in the response when the request has `include=blockedBy`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdBlockedBy>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdBlockedBy> getBlockedBy() {
        return this.blockedBy;
    }
    /**
     * Gets the blocking property value. Only in the response when the request has `include=blocking`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdBlocking>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdBlocking> getBlocking() {
        return this.blocking;
    }
    /**
     * Gets the chosenAction property value. Only in the response when the request has `include=chosenAction`.
     * @return a {@link TaskWithRelationsForGetTaskByIdChosenAction}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdChosenAction getChosenAction() {
        return this.chosenAction;
    }
    /**
     * Gets the chosenActionId property value. The chosenActionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChosenActionId() {
        return this.chosenActionId;
    }
    /**
     * Gets the comment property value. Only in the response when the request has `include=comment`.
     * @return a {@link TaskWithRelationsForGetTaskByIdComment}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdComment getComment() {
        return this.comment;
    }
    /**
     * Gets the commentId property value. The commentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCommentId() {
        return this.commentId;
    }
    /**
     * Gets the comments property value. Only in the response when the request has `include=comments`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdComments>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdComments> getComments() {
        return this.comments;
    }
    /**
     * Gets the completedAt property value. The completedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCompletedAt() {
        return this.completedAt;
    }
    /**
     * Gets the completionLocked property value. The completionLocked property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCompletionLocked() {
        return this.completionLocked;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the createdBy property value. Only in the response when the request has `include=createdBy`.
     * @return a {@link TaskWithRelationsForGetTaskByIdCreatedBy}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdCreatedBy getCreatedBy() {
        return this.createdBy;
    }
    /**
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the customers property value. Only in the response when the request has `include=customers`.
     * @return a {@link java.util.List<Customer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Customer> getCustomers() {
        return this.customers;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the deadlineNotifiedAt property value. The deadlineNotifiedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeadlineNotifiedAt() {
        return this.deadlineNotifiedAt;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the dueDate property value. The dueDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDueDate() {
        return this.dueDate;
    }
    /**
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(57);
        deserializerMap.put("actionChosenAt", (n) -> { this.setActionChosenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("actionChosenBy", (n) -> { this.setActionChosenBy(n.getObjectValue(TaskWithRelationsForGetTaskByIdActionChosenBy::createFromDiscriminatorValue)); });
        deserializerMap.put("actionChosenById", (n) -> { this.setActionChosenById(n.getStringValue()); });
        deserializerMap.put("actionNote", (n) -> { this.setActionNote(n.getStringValue()); });
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(TaskAction::createFromDiscriminatorValue)); });
        deserializerMap.put("assigneeGroups", (n) -> { this.setAssigneeGroups(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdAssigneeGroups::createFromDiscriminatorValue)); });
        deserializerMap.put("assigneeOrders", (n) -> { this.setAssigneeOrders(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdAssigneeOrders::createFromDiscriminatorValue)); });
        deserializerMap.put("assignees", (n) -> { this.setAssignees(n.getCollectionOfObjectValues(User::createFromDiscriminatorValue)); });
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(Attachment::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("bankAccountTransactions", (n) -> { this.setBankAccountTransactions(n.getCollectionOfObjectValues(BankAccountTransaction::createFromDiscriminatorValue)); });
        deserializerMap.put("blockedBy", (n) -> { this.setBlockedBy(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdBlockedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("blocking", (n) -> { this.setBlocking(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdBlocking::createFromDiscriminatorValue)); });
        deserializerMap.put("chosenAction", (n) -> { this.setChosenAction(n.getObjectValue(TaskWithRelationsForGetTaskByIdChosenAction::createFromDiscriminatorValue)); });
        deserializerMap.put("chosenActionId", (n) -> { this.setChosenActionId(n.getStringValue()); });
        deserializerMap.put("comment", (n) -> { this.setComment(n.getObjectValue(TaskWithRelationsForGetTaskByIdComment::createFromDiscriminatorValue)); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(n.getStringValue()); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdComments::createFromDiscriminatorValue)); });
        deserializerMap.put("completedAt", (n) -> { this.setCompletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("completionLocked", (n) -> { this.setCompletionLocked(n.getBooleanValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getObjectValue(TaskWithRelationsForGetTaskByIdCreatedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customers", (n) -> { this.setCustomers(n.getCollectionOfObjectValues(Customer::createFromDiscriminatorValue)); });
        deserializerMap.put("deadlineNotifiedAt", (n) -> { this.setDeadlineNotifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inboxThreads", (n) -> { this.setInboxThreads(n.getCollectionOfObjectValues(InboxThread::createFromDiscriminatorValue)); });
        deserializerMap.put("invoices", (n) -> { this.setInvoices(n.getCollectionOfObjectValues(Invoice::createFromDiscriminatorValue)); });
        deserializerMap.put("labels", (n) -> { this.setLabels(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdLabels::createFromDiscriminatorValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(TaskWithRelationsForGetTaskByIdMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(Meter::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("parent", (n) -> { this.setParent(n.getObjectValue(TaskWithRelationsForGetTaskByIdParent::createFromDiscriminatorValue)); });
        deserializerMap.put("parentId", (n) -> { this.setParentId(n.getStringValue()); });
        deserializerMap.put("printQueueJobs", (n) -> { this.setPrintQueueJobs(n.getCollectionOfObjectValues(PrintQueueJob::createFromDiscriminatorValue)); });
        deserializerMap.put("priority", (n) -> { this.setPriority(n.getEnumValue(TaskWithRelationsForGetTaskByIdPriority::forValue)); });
        deserializerMap.put("products", (n) -> { this.setProducts(n.getCollectionOfObjectValues(Product::createFromDiscriminatorValue)); });
        deserializerMap.put("remindAt", (n) -> { this.setRemindAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("remindByEmail", (n) -> { this.setRemindByEmail(n.getBooleanValue()); });
        deserializerMap.put("remindByPush", (n) -> { this.setRemindByPush(n.getBooleanValue()); });
        deserializerMap.put("remindRrule", (n) -> { this.setRemindRrule(n.getStringValue()); });
        deserializerMap.put("reminderSentAt", (n) -> { this.setReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("reservations", (n) -> { this.setReservations(n.getCollectionOfObjectValues(Reservation::createFromDiscriminatorValue)); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getDoubleValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(TaskWithRelationsForGetTaskByIdStatus::forValue)); });
        deserializerMap.put("subtasks", (n) -> { this.setSubtasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("terrains", (n) -> { this.setTerrains(n.getCollectionOfObjectValues(Terrain::createFromDiscriminatorValue)); });
        deserializerMap.put("threadComments", (n) -> { this.setThreadComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("timeEntries", (n) -> { this.setTimeEntries(n.getCollectionOfObjectValues(TaskTimeEntry::createFromDiscriminatorValue)); });
        deserializerMap.put("timeTrackers", (n) -> { this.setTimeTrackers(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdTimeTrackers::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("viewMemberships", (n) -> { this.setViewMemberships(n.getCollectionOfObjectValues(TaskWithRelationsForGetTaskByIdViewMemberships::createFromDiscriminatorValue)); });
        deserializerMap.put("voipCalls", (n) -> { this.setVoipCalls(n.getCollectionOfObjectValues(VoipCall::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the inboxThreads property value. Only in the response when the request has `include=inboxThreads`.
     * @return a {@link java.util.List<InboxThread>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InboxThread> getInboxThreads() {
        return this.inboxThreads;
    }
    /**
     * Gets the invoices property value. Only in the response when the request has `include=invoices`.
     * @return a {@link java.util.List<Invoice>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Invoice> getInvoices() {
        return this.invoices;
    }
    /**
     * Gets the labels property value. Only in the response when the request has `include=labels`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdLabels>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdLabels> getLabels() {
        return this.labels;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link TaskWithRelationsForGetTaskByIdMetadata}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the meters property value. Only in the response when the request has `include=meters`.
     * @return a {@link java.util.List<Meter>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Meter> getMeters() {
        return this.meters;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the parent property value. Only in the response when the request has `include=parent`.
     * @return a {@link TaskWithRelationsForGetTaskByIdParent}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdParent getParent() {
        return this.parent;
    }
    /**
     * Gets the parentId property value. The parentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParentId() {
        return this.parentId;
    }
    /**
     * Gets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @return a {@link java.util.List<PrintQueueJob>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PrintQueueJob> getPrintQueueJobs() {
        return this.printQueueJobs;
    }
    /**
     * Gets the priority property value. The priority property
     * @return a {@link TaskWithRelationsForGetTaskByIdPriority}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdPriority getPriority() {
        return this.priority;
    }
    /**
     * Gets the products property value. Only in the response when the request has `include=products`.
     * @return a {@link java.util.List<Product>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Product> getProducts() {
        return this.products;
    }
    /**
     * Gets the remindAt property value. The remindAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRemindAt() {
        return this.remindAt;
    }
    /**
     * Gets the remindByEmail property value. The remindByEmail property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRemindByEmail() {
        return this.remindByEmail;
    }
    /**
     * Gets the remindByPush property value. The remindByPush property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRemindByPush() {
        return this.remindByPush;
    }
    /**
     * Gets the reminderSentAt property value. The reminderSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReminderSentAt() {
        return this.reminderSentAt;
    }
    /**
     * Gets the remindRrule property value. The remindRrule property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRemindRrule() {
        return this.remindRrule;
    }
    /**
     * Gets the reservations property value. Only in the response when the request has `include=reservations`.
     * @return a {@link java.util.List<Reservation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Reservation> getReservations() {
        return this.reservations;
    }
    /**
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSortOrder() {
        return this.sortOrder;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link TaskWithRelationsForGetTaskByIdStatus}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsForGetTaskByIdStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the subtasks property value. Only in the response when the request has `include=subtasks`.
     * @return a {@link java.util.List<Task>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Task> getSubtasks() {
        return this.subtasks;
    }
    /**
     * Gets the terrains property value. Only in the response when the request has `include=terrains`.
     * @return a {@link java.util.List<Terrain>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Terrain> getTerrains() {
        return this.terrains;
    }
    /**
     * Gets the threadComments property value. Only in the response when the request has `include=threadComments`.
     * @return a {@link java.util.List<Comment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Comment> getThreadComments() {
        return this.threadComments;
    }
    /**
     * Gets the timeEntries property value. Only in the response when the request has `include=timeEntries`.
     * @return a {@link java.util.List<TaskTimeEntry>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskTimeEntry> getTimeEntries() {
        return this.timeEntries;
    }
    /**
     * Gets the timeTrackers property value. Only in the response when the request has `include=timeTrackers`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdTimeTrackers>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdTimeTrackers> getTimeTrackers() {
        return this.timeTrackers;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the viewMemberships property value. Only in the response when the request has `include=viewMemberships`.
     * @return a {@link java.util.List<TaskWithRelationsForGetTaskByIdViewMemberships>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsForGetTaskByIdViewMemberships> getViewMemberships() {
        return this.viewMemberships;
    }
    /**
     * Gets the voipCalls property value. Only in the response when the request has `include=voipCalls`.
     * @return a {@link java.util.List<VoipCall>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VoipCall> getVoipCalls() {
        return this.voipCalls;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("actionChosenAt", this.getActionChosenAt());
        writer.writeObjectValue("actionChosenBy", this.getActionChosenBy());
        writer.writeStringValue("actionChosenById", this.getActionChosenById());
        writer.writeStringValue("actionNote", this.getActionNote());
        writer.writeCollectionOfObjectValues("actions", this.getActions());
        writer.writeCollectionOfObjectValues("assigneeGroups", this.getAssigneeGroups());
        writer.writeCollectionOfObjectValues("assigneeOrders", this.getAssigneeOrders());
        writer.writeCollectionOfObjectValues("assignees", this.getAssignees());
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeCollectionOfObjectValues("bankAccountTransactions", this.getBankAccountTransactions());
        writer.writeCollectionOfObjectValues("blockedBy", this.getBlockedBy());
        writer.writeCollectionOfObjectValues("blocking", this.getBlocking());
        writer.writeObjectValue("chosenAction", this.getChosenAction());
        writer.writeStringValue("chosenActionId", this.getChosenActionId());
        writer.writeObjectValue("comment", this.getComment());
        writer.writeStringValue("commentId", this.getCommentId());
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeOffsetDateTimeValue("completedAt", this.getCompletedAt());
        writer.writeBooleanValue("completionLocked", this.getCompletionLocked());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdBy", this.getCreatedBy());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeCollectionOfObjectValues("customers", this.getCustomers());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeOffsetDateTimeValue("deadlineNotifiedAt", this.getDeadlineNotifiedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeOffsetDateTimeValue("dueDate", this.getDueDate());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("inboxThreads", this.getInboxThreads());
        writer.writeCollectionOfObjectValues("invoices", this.getInvoices());
        writer.writeCollectionOfObjectValues("labels", this.getLabels());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeCollectionOfObjectValues("meters", this.getMeters());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("parent", this.getParent());
        writer.writeStringValue("parentId", this.getParentId());
        writer.writeCollectionOfObjectValues("printQueueJobs", this.getPrintQueueJobs());
        writer.writeEnumValue("priority", this.getPriority());
        writer.writeCollectionOfObjectValues("products", this.getProducts());
        writer.writeOffsetDateTimeValue("remindAt", this.getRemindAt());
        writer.writeBooleanValue("remindByEmail", this.getRemindByEmail());
        writer.writeBooleanValue("remindByPush", this.getRemindByPush());
        writer.writeOffsetDateTimeValue("reminderSentAt", this.getReminderSentAt());
        writer.writeStringValue("remindRrule", this.getRemindRrule());
        writer.writeCollectionOfObjectValues("reservations", this.getReservations());
        writer.writeDoubleValue("sortOrder", this.getSortOrder());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeCollectionOfObjectValues("subtasks", this.getSubtasks());
        writer.writeCollectionOfObjectValues("terrains", this.getTerrains());
        writer.writeCollectionOfObjectValues("threadComments", this.getThreadComments());
        writer.writeCollectionOfObjectValues("timeEntries", this.getTimeEntries());
        writer.writeCollectionOfObjectValues("timeTrackers", this.getTimeTrackers());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeCollectionOfObjectValues("viewMemberships", this.getViewMemberships());
        writer.writeCollectionOfObjectValues("voipCalls", this.getVoipCalls());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actionChosenAt property value. The actionChosenAt property
     * @param value Value to set for the actionChosenAt property.
     */
    public void setActionChosenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.actionChosenAt = value;
    }
    /**
     * Sets the actionChosenBy property value. Only in the response when the request has `include=actionChosenBy`.
     * @param value Value to set for the actionChosenBy property.
     */
    public void setActionChosenBy(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdActionChosenBy value) {
        this.actionChosenBy = value;
    }
    /**
     * Sets the actionChosenById property value. The actionChosenById property
     * @param value Value to set for the actionChosenById property.
     */
    public void setActionChosenById(@jakarta.annotation.Nullable final String value) {
        this.actionChosenById = value;
    }
    /**
     * Sets the actionNote property value. The actionNote property
     * @param value Value to set for the actionNote property.
     */
    public void setActionNote(@jakarta.annotation.Nullable final String value) {
        this.actionNote = value;
    }
    /**
     * Sets the actions property value. Only in the response when the request has `include=actions`.
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<TaskAction> value) {
        this.actions = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the assigneeGroups property value. Only in the response when the request has `include=assigneeGroups`.
     * @param value Value to set for the assigneeGroups property.
     */
    public void setAssigneeGroups(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdAssigneeGroups> value) {
        this.assigneeGroups = value;
    }
    /**
     * Sets the assigneeOrders property value. Only in the response when the request has `include=assigneeOrders`.
     * @param value Value to set for the assigneeOrders property.
     */
    public void setAssigneeOrders(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdAssigneeOrders> value) {
        this.assigneeOrders = value;
    }
    /**
     * Sets the assignees property value. Only in the response when the request has `include=assignees`.
     * @param value Value to set for the assignees property.
     */
    public void setAssignees(@jakarta.annotation.Nullable final java.util.List<User> value) {
        this.assignees = value;
    }
    /**
     * Sets the attachments property value. Only in the response when the request has `include=attachments`.
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<Attachment> value) {
        this.attachments = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the bankAccountTransactions property value. Only in the response when the request has `include=bankAccountTransactions`.
     * @param value Value to set for the bankAccountTransactions property.
     */
    public void setBankAccountTransactions(@jakarta.annotation.Nullable final java.util.List<BankAccountTransaction> value) {
        this.bankAccountTransactions = value;
    }
    /**
     * Sets the blockedBy property value. Only in the response when the request has `include=blockedBy`.
     * @param value Value to set for the blockedBy property.
     */
    public void setBlockedBy(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdBlockedBy> value) {
        this.blockedBy = value;
    }
    /**
     * Sets the blocking property value. Only in the response when the request has `include=blocking`.
     * @param value Value to set for the blocking property.
     */
    public void setBlocking(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdBlocking> value) {
        this.blocking = value;
    }
    /**
     * Sets the chosenAction property value. Only in the response when the request has `include=chosenAction`.
     * @param value Value to set for the chosenAction property.
     */
    public void setChosenAction(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdChosenAction value) {
        this.chosenAction = value;
    }
    /**
     * Sets the chosenActionId property value. The chosenActionId property
     * @param value Value to set for the chosenActionId property.
     */
    public void setChosenActionId(@jakarta.annotation.Nullable final String value) {
        this.chosenActionId = value;
    }
    /**
     * Sets the comment property value. Only in the response when the request has `include=comment`.
     * @param value Value to set for the comment property.
     */
    public void setComment(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdComment value) {
        this.comment = value;
    }
    /**
     * Sets the commentId property value. The commentId property
     * @param value Value to set for the commentId property.
     */
    public void setCommentId(@jakarta.annotation.Nullable final String value) {
        this.commentId = value;
    }
    /**
     * Sets the comments property value. Only in the response when the request has `include=comments`.
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdComments> value) {
        this.comments = value;
    }
    /**
     * Sets the completedAt property value. The completedAt property
     * @param value Value to set for the completedAt property.
     */
    public void setCompletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.completedAt = value;
    }
    /**
     * Sets the completionLocked property value. The completionLocked property
     * @param value Value to set for the completionLocked property.
     */
    public void setCompletionLocked(@jakarta.annotation.Nullable final Boolean value) {
        this.completionLocked = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdBy property value. Only in the response when the request has `include=createdBy`.
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdCreatedBy value) {
        this.createdBy = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the customers property value. Only in the response when the request has `include=customers`.
     * @param value Value to set for the customers property.
     */
    public void setCustomers(@jakarta.annotation.Nullable final java.util.List<Customer> value) {
        this.customers = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the deadlineNotifiedAt property value. The deadlineNotifiedAt property
     * @param value Value to set for the deadlineNotifiedAt property.
     */
    public void setDeadlineNotifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deadlineNotifiedAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the dueDate property value. The dueDate property
     * @param value Value to set for the dueDate property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.dueDate = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the inboxThreads property value. Only in the response when the request has `include=inboxThreads`.
     * @param value Value to set for the inboxThreads property.
     */
    public void setInboxThreads(@jakarta.annotation.Nullable final java.util.List<InboxThread> value) {
        this.inboxThreads = value;
    }
    /**
     * Sets the invoices property value. Only in the response when the request has `include=invoices`.
     * @param value Value to set for the invoices property.
     */
    public void setInvoices(@jakarta.annotation.Nullable final java.util.List<Invoice> value) {
        this.invoices = value;
    }
    /**
     * Sets the labels property value. Only in the response when the request has `include=labels`.
     * @param value Value to set for the labels property.
     */
    public void setLabels(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdLabels> value) {
        this.labels = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the meters property value. Only in the response when the request has `include=meters`.
     * @param value Value to set for the meters property.
     */
    public void setMeters(@jakarta.annotation.Nullable final java.util.List<Meter> value) {
        this.meters = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the parent property value. Only in the response when the request has `include=parent`.
     * @param value Value to set for the parent property.
     */
    public void setParent(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdParent value) {
        this.parent = value;
    }
    /**
     * Sets the parentId property value. The parentId property
     * @param value Value to set for the parentId property.
     */
    public void setParentId(@jakarta.annotation.Nullable final String value) {
        this.parentId = value;
    }
    /**
     * Sets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @param value Value to set for the printQueueJobs property.
     */
    public void setPrintQueueJobs(@jakarta.annotation.Nullable final java.util.List<PrintQueueJob> value) {
        this.printQueueJobs = value;
    }
    /**
     * Sets the priority property value. The priority property
     * @param value Value to set for the priority property.
     */
    public void setPriority(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdPriority value) {
        this.priority = value;
    }
    /**
     * Sets the products property value. Only in the response when the request has `include=products`.
     * @param value Value to set for the products property.
     */
    public void setProducts(@jakarta.annotation.Nullable final java.util.List<Product> value) {
        this.products = value;
    }
    /**
     * Sets the remindAt property value. The remindAt property
     * @param value Value to set for the remindAt property.
     */
    public void setRemindAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.remindAt = value;
    }
    /**
     * Sets the remindByEmail property value. The remindByEmail property
     * @param value Value to set for the remindByEmail property.
     */
    public void setRemindByEmail(@jakarta.annotation.Nullable final Boolean value) {
        this.remindByEmail = value;
    }
    /**
     * Sets the remindByPush property value. The remindByPush property
     * @param value Value to set for the remindByPush property.
     */
    public void setRemindByPush(@jakarta.annotation.Nullable final Boolean value) {
        this.remindByPush = value;
    }
    /**
     * Sets the reminderSentAt property value. The reminderSentAt property
     * @param value Value to set for the reminderSentAt property.
     */
    public void setReminderSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.reminderSentAt = value;
    }
    /**
     * Sets the remindRrule property value. The remindRrule property
     * @param value Value to set for the remindRrule property.
     */
    public void setRemindRrule(@jakarta.annotation.Nullable final String value) {
        this.remindRrule = value;
    }
    /**
     * Sets the reservations property value. Only in the response when the request has `include=reservations`.
     * @param value Value to set for the reservations property.
     */
    public void setReservations(@jakarta.annotation.Nullable final java.util.List<Reservation> value) {
        this.reservations = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Double value) {
        this.sortOrder = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdStatus value) {
        this.status = value;
    }
    /**
     * Sets the subtasks property value. Only in the response when the request has `include=subtasks`.
     * @param value Value to set for the subtasks property.
     */
    public void setSubtasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.subtasks = value;
    }
    /**
     * Sets the terrains property value. Only in the response when the request has `include=terrains`.
     * @param value Value to set for the terrains property.
     */
    public void setTerrains(@jakarta.annotation.Nullable final java.util.List<Terrain> value) {
        this.terrains = value;
    }
    /**
     * Sets the threadComments property value. Only in the response when the request has `include=threadComments`.
     * @param value Value to set for the threadComments property.
     */
    public void setThreadComments(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.threadComments = value;
    }
    /**
     * Sets the timeEntries property value. Only in the response when the request has `include=timeEntries`.
     * @param value Value to set for the timeEntries property.
     */
    public void setTimeEntries(@jakarta.annotation.Nullable final java.util.List<TaskTimeEntry> value) {
        this.timeEntries = value;
    }
    /**
     * Sets the timeTrackers property value. Only in the response when the request has `include=timeTrackers`.
     * @param value Value to set for the timeTrackers property.
     */
    public void setTimeTrackers(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdTimeTrackers> value) {
        this.timeTrackers = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the viewMemberships property value. Only in the response when the request has `include=viewMemberships`.
     * @param value Value to set for the viewMemberships property.
     */
    public void setViewMemberships(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsForGetTaskByIdViewMemberships> value) {
        this.viewMemberships = value;
    }
    /**
     * Sets the voipCalls property value. Only in the response when the request has `include=voipCalls`.
     * @param value Value to set for the voipCalls property.
     */
    public void setVoipCalls(@jakarta.annotation.Nullable final java.util.List<VoipCall> value) {
        this.voipCalls = value;
    }
    /**
     * Composed type wrapper for classes {@link TaskWithRelationsForGetTaskByIdMetadataMember1}, {@link TaskWithRelationsForGetTaskByIdMetadataMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskWithRelationsForGetTaskByIdMetadata implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TaskWithRelationsForGetTaskByIdMetadataMember1}
         */
        private TaskWithRelationsForGetTaskByIdMetadataMember1 taskWithRelationsForGetTaskByIdMetadataMember1;
        /**
         * Composed type representation for type {@link TaskWithRelationsForGetTaskByIdMetadataMember2}
         */
        private TaskWithRelationsForGetTaskByIdMetadataMember2 taskWithRelationsForGetTaskByIdMetadataMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskWithRelationsForGetTaskByIdMetadata}
         */
        @jakarta.annotation.Nonnull
        public static TaskWithRelationsForGetTaskByIdMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskWithRelationsForGetTaskByIdMetadata result = new TaskWithRelationsForGetTaskByIdMetadata();
            result.setTaskWithRelationsForGetTaskByIdMetadataMember1(new TaskWithRelationsForGetTaskByIdMetadataMember1());
            result.setTaskWithRelationsForGetTaskByIdMetadataMember2(new TaskWithRelationsForGetTaskByIdMetadataMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskWithRelationsForGetTaskByIdMetadataMember1() != null || this.getTaskWithRelationsForGetTaskByIdMetadataMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskWithRelationsForGetTaskByIdMetadataMember1(), this.getTaskWithRelationsForGetTaskByIdMetadataMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TaskWithRelationsForGetTaskById_metadataMember1 property value. Composed type representation for type {@link TaskWithRelationsForGetTaskByIdMetadataMember1}
         * @return a {@link TaskWithRelationsForGetTaskByIdMetadataMember1}
         */
        @jakarta.annotation.Nullable
        public TaskWithRelationsForGetTaskByIdMetadataMember1 getTaskWithRelationsForGetTaskByIdMetadataMember1() {
            return this.taskWithRelationsForGetTaskByIdMetadataMember1;
        }
        /**
         * Gets the TaskWithRelationsForGetTaskById_metadataMember2 property value. Composed type representation for type {@link TaskWithRelationsForGetTaskByIdMetadataMember2}
         * @return a {@link TaskWithRelationsForGetTaskByIdMetadataMember2}
         */
        @jakarta.annotation.Nullable
        public TaskWithRelationsForGetTaskByIdMetadataMember2 getTaskWithRelationsForGetTaskByIdMetadataMember2() {
            return this.taskWithRelationsForGetTaskByIdMetadataMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTaskWithRelationsForGetTaskByIdMetadataMember1(), this.getTaskWithRelationsForGetTaskByIdMetadataMember2());
        }
        /**
         * Sets the TaskWithRelationsForGetTaskById_metadataMember1 property value. Composed type representation for type {@link TaskWithRelationsForGetTaskByIdMetadataMember1}
         * @param value Value to set for the TaskWithRelationsForGetTaskById_metadataMember1 property.
         */
        public void setTaskWithRelationsForGetTaskByIdMetadataMember1(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdMetadataMember1 value) {
            this.taskWithRelationsForGetTaskByIdMetadataMember1 = value;
        }
        /**
         * Sets the TaskWithRelationsForGetTaskById_metadataMember2 property value. Composed type representation for type {@link TaskWithRelationsForGetTaskByIdMetadataMember2}
         * @param value Value to set for the TaskWithRelationsForGetTaskById_metadataMember2 property.
         */
        public void setTaskWithRelationsForGetTaskByIdMetadataMember2(@jakarta.annotation.Nullable final TaskWithRelationsForGetTaskByIdMetadataMember2 value) {
            this.taskWithRelationsForGetTaskByIdMetadataMember2 = value;
        }
    }
}
