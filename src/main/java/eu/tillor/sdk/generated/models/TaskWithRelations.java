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
public class TaskWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * The actionChosenAt property
     */
    private OffsetDateTime actionChosenAt;
    /**
     * The actionChosenBy property
     */
    private TaskWithRelationsActionChosenBy actionChosenBy;
    /**
     * The actionChosenById property
     */
    private String actionChosenById;
    /**
     * The actionNote property
     */
    private String actionNote;
    /**
     * The actions property
     */
    private java.util.List<TaskActions> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The assigneeGroups property
     */
    private java.util.List<TaskWithRelationsAssigneeGroups> assigneeGroups;
    /**
     * The assignees property
     */
    private java.util.List<User> assignees;
    /**
     * The attachments property
     */
    private java.util.List<TaskWithRelationsAttachments> attachments;
    /**
     * The bankAccountTransactions property
     */
    private java.util.List<TaskBankAccountTransactions> bankAccountTransactions;
    /**
     * The blockedBy property
     */
    private java.util.List<TaskWithRelationsBlockedBy> blockedBy;
    /**
     * The blocking property
     */
    private java.util.List<TaskWithRelationsBlocking> blocking;
    /**
     * The chosenAction property
     */
    private TaskWithRelationsChosenAction chosenAction;
    /**
     * The chosenActionId property
     */
    private String chosenActionId;
    /**
     * The comment property
     */
    private TaskWithRelationsComment comment;
    /**
     * The commentId property
     */
    private String commentId;
    /**
     * The completedAt property
     */
    private OffsetDateTime completedAt;
    /**
     * The completionLocked property
     */
    private Boolean completionLocked;
    /**
     * The count property
     */
    private TaskWithRelationsCount count;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdBy property
     */
    private TaskWithRelationsCreatedBy createdBy;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The customers property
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
     * The id property
     */
    private String id;
    /**
     * The inboxThreads property
     */
    private java.util.List<TaskInboxThreads> inboxThreads;
    /**
     * The invoices property
     */
    private java.util.List<TaskWithRelationsInvoices> invoices;
    /**
     * The labels property
     */
    private java.util.List<TaskWithRelationsLabels> labels;
    /**
     * The metadata property
     */
    private TaskWithRelationsMetadata metadata;
    /**
     * The meters property
     */
    private java.util.List<TaskWithRelationsMeters> meters;
    /**
     * The name property
     */
    private String name;
    /**
     * The parent property
     */
    private TaskWithRelationsParent parent;
    /**
     * The parentId property
     */
    private String parentId;
    /**
     * The priority property
     */
    private TaskWithRelationsPriority priority;
    /**
     * The products property
     */
    private java.util.List<TaskWithRelationsProducts> products;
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
     * The reservations property
     */
    private java.util.List<TaskWithRelationsReservations> reservations;
    /**
     * The sortOrder property
     */
    private Double sortOrder;
    /**
     * The status property
     */
    private TaskWithRelationsStatus status;
    /**
     * The subtasks property
     */
    private java.util.List<TaskWithRelationsSubtasks> subtasks;
    /**
     * The terrains property
     */
    private java.util.List<TaskWithRelationsTerrains> terrains;
    /**
     * The threadComments property
     */
    private java.util.List<CommentWithCreatedBy> threadComments;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The viewMemberships property
     */
    private java.util.List<TaskViewTaskWithView> viewMemberships;
    /**
     * The voipCalls property
     */
    private java.util.List<TaskVoipCalls> voipCalls;
    /**
     * Instantiates a new {@link TaskWithRelations} and sets the default values.
     */
    public TaskWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static TaskWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskWithRelations();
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
     * Gets the actionChosenBy property value. The actionChosenBy property
     * @return a {@link TaskWithRelationsActionChosenBy}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsActionChosenBy getActionChosenBy() {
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
     * Gets the actions property value. The actions property
     * @return a {@link java.util.List<TaskActions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskActions> getActions() {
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
     * Gets the assigneeGroups property value. The assigneeGroups property
     * @return a {@link java.util.List<TaskWithRelationsAssigneeGroups>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsAssigneeGroups> getAssigneeGroups() {
        return this.assigneeGroups;
    }
    /**
     * Gets the assignees property value. The assignees property
     * @return a {@link java.util.List<User>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<User> getAssignees() {
        return this.assignees;
    }
    /**
     * Gets the attachments property value. The attachments property
     * @return a {@link java.util.List<TaskWithRelationsAttachments>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsAttachments> getAttachments() {
        return this.attachments;
    }
    /**
     * Gets the bankAccountTransactions property value. The bankAccountTransactions property
     * @return a {@link java.util.List<TaskBankAccountTransactions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskBankAccountTransactions> getBankAccountTransactions() {
        return this.bankAccountTransactions;
    }
    /**
     * Gets the blockedBy property value. The blockedBy property
     * @return a {@link java.util.List<TaskWithRelationsBlockedBy>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsBlockedBy> getBlockedBy() {
        return this.blockedBy;
    }
    /**
     * Gets the blocking property value. The blocking property
     * @return a {@link java.util.List<TaskWithRelationsBlocking>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsBlocking> getBlocking() {
        return this.blocking;
    }
    /**
     * Gets the chosenAction property value. The chosenAction property
     * @return a {@link TaskWithRelationsChosenAction}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsChosenAction getChosenAction() {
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
     * Gets the comment property value. The comment property
     * @return a {@link TaskWithRelationsComment}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsComment getComment() {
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
     * Gets the _count property value. The count property
     * @return a {@link TaskWithRelationsCount}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsCount getCount() {
        return this.count;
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
     * Gets the createdBy property value. The createdBy property
     * @return a {@link TaskWithRelationsCreatedBy}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsCreatedBy getCreatedBy() {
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
     * Gets the customers property value. The customers property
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(51);
        deserializerMap.put("actionChosenAt", (n) -> { this.setActionChosenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("actionChosenBy", (n) -> { this.setActionChosenBy(n.getObjectValue(TaskWithRelationsActionChosenBy::createFromDiscriminatorValue)); });
        deserializerMap.put("actionChosenById", (n) -> { this.setActionChosenById(n.getStringValue()); });
        deserializerMap.put("actionNote", (n) -> { this.setActionNote(n.getStringValue()); });
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(TaskActions::createFromDiscriminatorValue)); });
        deserializerMap.put("assigneeGroups", (n) -> { this.setAssigneeGroups(n.getCollectionOfObjectValues(TaskWithRelationsAssigneeGroups::createFromDiscriminatorValue)); });
        deserializerMap.put("assignees", (n) -> { this.setAssignees(n.getCollectionOfObjectValues(User::createFromDiscriminatorValue)); });
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(TaskWithRelationsAttachments::createFromDiscriminatorValue)); });
        deserializerMap.put("bankAccountTransactions", (n) -> { this.setBankAccountTransactions(n.getCollectionOfObjectValues(TaskBankAccountTransactions::createFromDiscriminatorValue)); });
        deserializerMap.put("blockedBy", (n) -> { this.setBlockedBy(n.getCollectionOfObjectValues(TaskWithRelationsBlockedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("blocking", (n) -> { this.setBlocking(n.getCollectionOfObjectValues(TaskWithRelationsBlocking::createFromDiscriminatorValue)); });
        deserializerMap.put("chosenAction", (n) -> { this.setChosenAction(n.getObjectValue(TaskWithRelationsChosenAction::createFromDiscriminatorValue)); });
        deserializerMap.put("chosenActionId", (n) -> { this.setChosenActionId(n.getStringValue()); });
        deserializerMap.put("comment", (n) -> { this.setComment(n.getObjectValue(TaskWithRelationsComment::createFromDiscriminatorValue)); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(n.getStringValue()); });
        deserializerMap.put("completedAt", (n) -> { this.setCompletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("completionLocked", (n) -> { this.setCompletionLocked(n.getBooleanValue()); });
        deserializerMap.put("_count", (n) -> { this.setCount(n.getObjectValue(TaskWithRelationsCount::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getObjectValue(TaskWithRelationsCreatedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customers", (n) -> { this.setCustomers(n.getCollectionOfObjectValues(Customer::createFromDiscriminatorValue)); });
        deserializerMap.put("deadlineNotifiedAt", (n) -> { this.setDeadlineNotifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inboxThreads", (n) -> { this.setInboxThreads(n.getCollectionOfObjectValues(TaskInboxThreads::createFromDiscriminatorValue)); });
        deserializerMap.put("invoices", (n) -> { this.setInvoices(n.getCollectionOfObjectValues(TaskWithRelationsInvoices::createFromDiscriminatorValue)); });
        deserializerMap.put("labels", (n) -> { this.setLabels(n.getCollectionOfObjectValues(TaskWithRelationsLabels::createFromDiscriminatorValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(TaskWithRelationsMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(TaskWithRelationsMeters::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("parent", (n) -> { this.setParent(n.getObjectValue(TaskWithRelationsParent::createFromDiscriminatorValue)); });
        deserializerMap.put("parentId", (n) -> { this.setParentId(n.getStringValue()); });
        deserializerMap.put("priority", (n) -> { this.setPriority(n.getEnumValue(TaskWithRelationsPriority::forValue)); });
        deserializerMap.put("products", (n) -> { this.setProducts(n.getCollectionOfObjectValues(TaskWithRelationsProducts::createFromDiscriminatorValue)); });
        deserializerMap.put("remindAt", (n) -> { this.setRemindAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("remindByEmail", (n) -> { this.setRemindByEmail(n.getBooleanValue()); });
        deserializerMap.put("remindByPush", (n) -> { this.setRemindByPush(n.getBooleanValue()); });
        deserializerMap.put("remindRrule", (n) -> { this.setRemindRrule(n.getStringValue()); });
        deserializerMap.put("reminderSentAt", (n) -> { this.setReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("reservations", (n) -> { this.setReservations(n.getCollectionOfObjectValues(TaskWithRelationsReservations::createFromDiscriminatorValue)); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getDoubleValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(TaskWithRelationsStatus::forValue)); });
        deserializerMap.put("subtasks", (n) -> { this.setSubtasks(n.getCollectionOfObjectValues(TaskWithRelationsSubtasks::createFromDiscriminatorValue)); });
        deserializerMap.put("terrains", (n) -> { this.setTerrains(n.getCollectionOfObjectValues(TaskWithRelationsTerrains::createFromDiscriminatorValue)); });
        deserializerMap.put("threadComments", (n) -> { this.setThreadComments(n.getCollectionOfObjectValues(CommentWithCreatedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("viewMemberships", (n) -> { this.setViewMemberships(n.getCollectionOfObjectValues(TaskViewTaskWithView::createFromDiscriminatorValue)); });
        deserializerMap.put("voipCalls", (n) -> { this.setVoipCalls(n.getCollectionOfObjectValues(TaskVoipCalls::createFromDiscriminatorValue)); });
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
     * Gets the inboxThreads property value. The inboxThreads property
     * @return a {@link java.util.List<TaskInboxThreads>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskInboxThreads> getInboxThreads() {
        return this.inboxThreads;
    }
    /**
     * Gets the invoices property value. The invoices property
     * @return a {@link java.util.List<TaskWithRelationsInvoices>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsInvoices> getInvoices() {
        return this.invoices;
    }
    /**
     * Gets the labels property value. The labels property
     * @return a {@link java.util.List<TaskWithRelationsLabels>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsLabels> getLabels() {
        return this.labels;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link TaskWithRelationsMetadata}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the meters property value. The meters property
     * @return a {@link java.util.List<TaskWithRelationsMeters>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsMeters> getMeters() {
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
     * Gets the parent property value. The parent property
     * @return a {@link TaskWithRelationsParent}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsParent getParent() {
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
     * Gets the priority property value. The priority property
     * @return a {@link TaskWithRelationsPriority}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsPriority getPriority() {
        return this.priority;
    }
    /**
     * Gets the products property value. The products property
     * @return a {@link java.util.List<TaskWithRelationsProducts>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsProducts> getProducts() {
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
     * Gets the reservations property value. The reservations property
     * @return a {@link java.util.List<TaskWithRelationsReservations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsReservations> getReservations() {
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
     * @return a {@link TaskWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public TaskWithRelationsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the subtasks property value. The subtasks property
     * @return a {@link java.util.List<TaskWithRelationsSubtasks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsSubtasks> getSubtasks() {
        return this.subtasks;
    }
    /**
     * Gets the terrains property value. The terrains property
     * @return a {@link java.util.List<TaskWithRelationsTerrains>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelationsTerrains> getTerrains() {
        return this.terrains;
    }
    /**
     * Gets the threadComments property value. The threadComments property
     * @return a {@link java.util.List<CommentWithCreatedBy>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CommentWithCreatedBy> getThreadComments() {
        return this.threadComments;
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
     * Gets the viewMemberships property value. The viewMemberships property
     * @return a {@link java.util.List<TaskViewTaskWithView>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskViewTaskWithView> getViewMemberships() {
        return this.viewMemberships;
    }
    /**
     * Gets the voipCalls property value. The voipCalls property
     * @return a {@link java.util.List<TaskVoipCalls>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskVoipCalls> getVoipCalls() {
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
        writer.writeCollectionOfObjectValues("assignees", this.getAssignees());
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeCollectionOfObjectValues("bankAccountTransactions", this.getBankAccountTransactions());
        writer.writeCollectionOfObjectValues("blockedBy", this.getBlockedBy());
        writer.writeCollectionOfObjectValues("blocking", this.getBlocking());
        writer.writeObjectValue("chosenAction", this.getChosenAction());
        writer.writeStringValue("chosenActionId", this.getChosenActionId());
        writer.writeObjectValue("comment", this.getComment());
        writer.writeStringValue("commentId", this.getCommentId());
        writer.writeOffsetDateTimeValue("completedAt", this.getCompletedAt());
        writer.writeBooleanValue("completionLocked", this.getCompletionLocked());
        writer.writeObjectValue("_count", this.getCount());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdBy", this.getCreatedBy());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeCollectionOfObjectValues("customers", this.getCustomers());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeOffsetDateTimeValue("deadlineNotifiedAt", this.getDeadlineNotifiedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeOffsetDateTimeValue("dueDate", this.getDueDate());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("inboxThreads", this.getInboxThreads());
        writer.writeCollectionOfObjectValues("invoices", this.getInvoices());
        writer.writeCollectionOfObjectValues("labels", this.getLabels());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeCollectionOfObjectValues("meters", this.getMeters());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("parent", this.getParent());
        writer.writeStringValue("parentId", this.getParentId());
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
     * Sets the actionChosenBy property value. The actionChosenBy property
     * @param value Value to set for the actionChosenBy property.
     */
    public void setActionChosenBy(@jakarta.annotation.Nullable final TaskWithRelationsActionChosenBy value) {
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
     * Sets the actions property value. The actions property
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<TaskActions> value) {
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
     * Sets the assigneeGroups property value. The assigneeGroups property
     * @param value Value to set for the assigneeGroups property.
     */
    public void setAssigneeGroups(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsAssigneeGroups> value) {
        this.assigneeGroups = value;
    }
    /**
     * Sets the assignees property value. The assignees property
     * @param value Value to set for the assignees property.
     */
    public void setAssignees(@jakarta.annotation.Nullable final java.util.List<User> value) {
        this.assignees = value;
    }
    /**
     * Sets the attachments property value. The attachments property
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsAttachments> value) {
        this.attachments = value;
    }
    /**
     * Sets the bankAccountTransactions property value. The bankAccountTransactions property
     * @param value Value to set for the bankAccountTransactions property.
     */
    public void setBankAccountTransactions(@jakarta.annotation.Nullable final java.util.List<TaskBankAccountTransactions> value) {
        this.bankAccountTransactions = value;
    }
    /**
     * Sets the blockedBy property value. The blockedBy property
     * @param value Value to set for the blockedBy property.
     */
    public void setBlockedBy(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsBlockedBy> value) {
        this.blockedBy = value;
    }
    /**
     * Sets the blocking property value. The blocking property
     * @param value Value to set for the blocking property.
     */
    public void setBlocking(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsBlocking> value) {
        this.blocking = value;
    }
    /**
     * Sets the chosenAction property value. The chosenAction property
     * @param value Value to set for the chosenAction property.
     */
    public void setChosenAction(@jakarta.annotation.Nullable final TaskWithRelationsChosenAction value) {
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
     * Sets the comment property value. The comment property
     * @param value Value to set for the comment property.
     */
    public void setComment(@jakarta.annotation.Nullable final TaskWithRelationsComment value) {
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
     * Sets the _count property value. The count property
     * @param value Value to set for the _count property.
     */
    public void setCount(@jakarta.annotation.Nullable final TaskWithRelationsCount value) {
        this.count = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdBy property value. The createdBy property
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final TaskWithRelationsCreatedBy value) {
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
     * Sets the customers property value. The customers property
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the inboxThreads property value. The inboxThreads property
     * @param value Value to set for the inboxThreads property.
     */
    public void setInboxThreads(@jakarta.annotation.Nullable final java.util.List<TaskInboxThreads> value) {
        this.inboxThreads = value;
    }
    /**
     * Sets the invoices property value. The invoices property
     * @param value Value to set for the invoices property.
     */
    public void setInvoices(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsInvoices> value) {
        this.invoices = value;
    }
    /**
     * Sets the labels property value. The labels property
     * @param value Value to set for the labels property.
     */
    public void setLabels(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsLabels> value) {
        this.labels = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final TaskWithRelationsMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the meters property value. The meters property
     * @param value Value to set for the meters property.
     */
    public void setMeters(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsMeters> value) {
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
     * Sets the parent property value. The parent property
     * @param value Value to set for the parent property.
     */
    public void setParent(@jakarta.annotation.Nullable final TaskWithRelationsParent value) {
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
     * Sets the priority property value. The priority property
     * @param value Value to set for the priority property.
     */
    public void setPriority(@jakarta.annotation.Nullable final TaskWithRelationsPriority value) {
        this.priority = value;
    }
    /**
     * Sets the products property value. The products property
     * @param value Value to set for the products property.
     */
    public void setProducts(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsProducts> value) {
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
     * Sets the reservations property value. The reservations property
     * @param value Value to set for the reservations property.
     */
    public void setReservations(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsReservations> value) {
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
    public void setStatus(@jakarta.annotation.Nullable final TaskWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the subtasks property value. The subtasks property
     * @param value Value to set for the subtasks property.
     */
    public void setSubtasks(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsSubtasks> value) {
        this.subtasks = value;
    }
    /**
     * Sets the terrains property value. The terrains property
     * @param value Value to set for the terrains property.
     */
    public void setTerrains(@jakarta.annotation.Nullable final java.util.List<TaskWithRelationsTerrains> value) {
        this.terrains = value;
    }
    /**
     * Sets the threadComments property value. The threadComments property
     * @param value Value to set for the threadComments property.
     */
    public void setThreadComments(@jakarta.annotation.Nullable final java.util.List<CommentWithCreatedBy> value) {
        this.threadComments = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the viewMemberships property value. The viewMemberships property
     * @param value Value to set for the viewMemberships property.
     */
    public void setViewMemberships(@jakarta.annotation.Nullable final java.util.List<TaskViewTaskWithView> value) {
        this.viewMemberships = value;
    }
    /**
     * Sets the voipCalls property value. The voipCalls property
     * @param value Value to set for the voipCalls property.
     */
    public void setVoipCalls(@jakarta.annotation.Nullable final java.util.List<TaskVoipCalls> value) {
        this.voipCalls = value;
    }
    /**
     * Composed type wrapper for classes {@link TaskWithRelationsMetadataMember1}, {@link TaskWithRelationsMetadataMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TaskWithRelationsMetadata implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TaskWithRelationsMetadataMember1}
         */
        private TaskWithRelationsMetadataMember1 taskWithRelationsMetadataMember1;
        /**
         * Composed type representation for type {@link TaskWithRelationsMetadataMember2}
         */
        private TaskWithRelationsMetadataMember2 taskWithRelationsMetadataMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TaskWithRelationsMetadata}
         */
        @jakarta.annotation.Nonnull
        public static TaskWithRelationsMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TaskWithRelationsMetadata result = new TaskWithRelationsMetadata();
            result.setTaskWithRelationsMetadataMember1(new TaskWithRelationsMetadataMember1());
            result.setTaskWithRelationsMetadataMember2(new TaskWithRelationsMetadataMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTaskWithRelationsMetadataMember1() != null || this.getTaskWithRelationsMetadataMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTaskWithRelationsMetadataMember1(), this.getTaskWithRelationsMetadataMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TaskWithRelations_metadataMember1 property value. Composed type representation for type {@link TaskWithRelationsMetadataMember1}
         * @return a {@link TaskWithRelationsMetadataMember1}
         */
        @jakarta.annotation.Nullable
        public TaskWithRelationsMetadataMember1 getTaskWithRelationsMetadataMember1() {
            return this.taskWithRelationsMetadataMember1;
        }
        /**
         * Gets the TaskWithRelations_metadataMember2 property value. Composed type representation for type {@link TaskWithRelationsMetadataMember2}
         * @return a {@link TaskWithRelationsMetadataMember2}
         */
        @jakarta.annotation.Nullable
        public TaskWithRelationsMetadataMember2 getTaskWithRelationsMetadataMember2() {
            return this.taskWithRelationsMetadataMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTaskWithRelationsMetadataMember1(), this.getTaskWithRelationsMetadataMember2());
        }
        /**
         * Sets the TaskWithRelations_metadataMember1 property value. Composed type representation for type {@link TaskWithRelationsMetadataMember1}
         * @param value Value to set for the TaskWithRelations_metadataMember1 property.
         */
        public void setTaskWithRelationsMetadataMember1(@jakarta.annotation.Nullable final TaskWithRelationsMetadataMember1 value) {
            this.taskWithRelationsMetadataMember1 = value;
        }
        /**
         * Sets the TaskWithRelations_metadataMember2 property value. Composed type representation for type {@link TaskWithRelationsMetadataMember2}
         * @param value Value to set for the TaskWithRelations_metadataMember2 property.
         */
        public void setTaskWithRelationsMetadataMember2(@jakarta.annotation.Nullable final TaskWithRelationsMetadataMember2 value) {
            this.taskWithRelationsMetadataMember2 = value;
        }
    }
}
