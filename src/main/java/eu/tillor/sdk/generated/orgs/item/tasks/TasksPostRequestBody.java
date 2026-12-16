package eu.tillor.sdk.generated.orgs.item.tasks;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TasksPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * The actions property
     */
    private java.util.List<TasksPostRequestBodyActions> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The assigneeGroupIds property
     */
    private java.util.List<String> assigneeGroupIds;
    /**
     * The assigneeIds property
     */
    private java.util.List<String> assigneeIds;
    /**
     * The attachmentIds property
     */
    private java.util.List<String> attachmentIds;
    /**
     * The bankAccountTransactionIds property
     */
    private java.util.List<String> bankAccountTransactionIds;
    /**
     * The blockedByIds property
     */
    private java.util.List<String> blockedByIds;
    /**
     * The blockingIds property
     */
    private java.util.List<String> blockingIds;
    /**
     * The commentId property
     */
    private TasksPostRequestBodyCommentId commentId;
    /**
     * The customerIds property
     */
    private java.util.List<String> customerIds;
    /**
     * The customFields property
     */
    private TasksPostRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private TasksPostRequestBodyDescription description;
    /**
     * The dueDate property
     */
    private TasksPostRequestBodyDueDate dueDate;
    /**
     * The inboxThreadIds property
     */
    private java.util.List<String> inboxThreadIds;
    /**
     * The invoiceIds property
     */
    private java.util.List<String> invoiceIds;
    /**
     * The labelIds property
     */
    private java.util.List<String> labelIds;
    /**
     * The laneId property
     */
    private TasksPostRequestBodyLaneId laneId;
    /**
     * The metadata property
     */
    private TasksPostRequestBodyMetadata metadata;
    /**
     * The meterIds property
     */
    private java.util.List<String> meterIds;
    /**
     * The name property
     */
    private String name;
    /**
     * The parentId property
     */
    private String parentId;
    /**
     * The priority property
     */
    private TasksPostRequestBodyPriority priority;
    /**
     * The productIds property
     */
    private java.util.List<String> productIds;
    /**
     * The remindAt property
     */
    private TasksPostRequestBodyRemindAt remindAt;
    /**
     * The remindByEmail property
     */
    private Boolean remindByEmail;
    /**
     * The remindByPush property
     */
    private Boolean remindByPush;
    /**
     * The remindRrule property
     */
    private TasksPostRequestBodyRemindRrule remindRrule;
    /**
     * The reservationIds property
     */
    private java.util.List<String> reservationIds;
    /**
     * The status property
     */
    private TasksPostRequestBodyStatus status;
    /**
     * The subtasks property
     */
    private java.util.List<TasksPostRequestBodySubtasks> subtasks;
    /**
     * The terrainIds property
     */
    private java.util.List<String> terrainIds;
    /**
     * The viewIds property
     */
    private java.util.List<String> viewIds;
    /**
     * The voipCallIds property
     */
    private java.util.List<String> voipCallIds;
    /**
     * Instantiates a new {@link TasksPostRequestBody} and sets the default values.
     */
    public TasksPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TasksPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TasksPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TasksPostRequestBody();
    }
    /**
     * Gets the actions property value. The actions property
     * @return a {@link java.util.List<TasksPostRequestBodyActions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TasksPostRequestBodyActions> getActions() {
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
     * Gets the assigneeGroupIds property value. The assigneeGroupIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAssigneeGroupIds() {
        return this.assigneeGroupIds;
    }
    /**
     * Gets the assigneeIds property value. The assigneeIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAssigneeIds() {
        return this.assigneeIds;
    }
    /**
     * Gets the attachmentIds property value. The attachmentIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAttachmentIds() {
        return this.attachmentIds;
    }
    /**
     * Gets the bankAccountTransactionIds property value. The bankAccountTransactionIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getBankAccountTransactionIds() {
        return this.bankAccountTransactionIds;
    }
    /**
     * Gets the blockedByIds property value. The blockedByIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getBlockedByIds() {
        return this.blockedByIds;
    }
    /**
     * Gets the blockingIds property value. The blockingIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getBlockingIds() {
        return this.blockingIds;
    }
    /**
     * Gets the commentId property value. The commentId property
     * @return a {@link TasksPostRequestBodyCommentId}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyCommentId getCommentId() {
        return this.commentId;
    }
    /**
     * Gets the customerIds property value. The customerIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCustomerIds() {
        return this.customerIds;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link TasksPostRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link TasksPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the dueDate property value. The dueDate property
     * @return a {@link TasksPostRequestBodyDueDate}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyDueDate getDueDate() {
        return this.dueDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(32);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(TasksPostRequestBodyActions::createFromDiscriminatorValue)); });
        deserializerMap.put("assigneeGroupIds", (n) -> { this.setAssigneeGroupIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("assigneeIds", (n) -> { this.setAssigneeIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("attachmentIds", (n) -> { this.setAttachmentIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("bankAccountTransactionIds", (n) -> { this.setBankAccountTransactionIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("blockedByIds", (n) -> { this.setBlockedByIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("blockingIds", (n) -> { this.setBlockingIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(n.getObjectValue(TasksPostRequestBodyCommentId::createFromDiscriminatorValue)); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(TasksPostRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customerIds", (n) -> { this.setCustomerIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(TasksPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getObjectValue(TasksPostRequestBodyDueDate::createFromDiscriminatorValue)); });
        deserializerMap.put("inboxThreadIds", (n) -> { this.setInboxThreadIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("invoiceIds", (n) -> { this.setInvoiceIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("labelIds", (n) -> { this.setLabelIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("laneId", (n) -> { this.setLaneId(n.getObjectValue(TasksPostRequestBodyLaneId::createFromDiscriminatorValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(TasksPostRequestBodyMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("meterIds", (n) -> { this.setMeterIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("parentId", (n) -> { this.setParentId(n.getStringValue()); });
        deserializerMap.put("priority", (n) -> { this.setPriority(n.getEnumValue(TasksPostRequestBodyPriority::forValue)); });
        deserializerMap.put("productIds", (n) -> { this.setProductIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("remindAt", (n) -> { this.setRemindAt(n.getObjectValue(TasksPostRequestBodyRemindAt::createFromDiscriminatorValue)); });
        deserializerMap.put("remindByEmail", (n) -> { this.setRemindByEmail(n.getBooleanValue()); });
        deserializerMap.put("remindByPush", (n) -> { this.setRemindByPush(n.getBooleanValue()); });
        deserializerMap.put("remindRrule", (n) -> { this.setRemindRrule(n.getObjectValue(TasksPostRequestBodyRemindRrule::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationIds", (n) -> { this.setReservationIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(TasksPostRequestBodyStatus::forValue)); });
        deserializerMap.put("subtasks", (n) -> { this.setSubtasks(n.getCollectionOfObjectValues(TasksPostRequestBodySubtasks::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainIds", (n) -> { this.setTerrainIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("viewIds", (n) -> { this.setViewIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("voipCallIds", (n) -> { this.setVoipCallIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the inboxThreadIds property value. The inboxThreadIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getInboxThreadIds() {
        return this.inboxThreadIds;
    }
    /**
     * Gets the invoiceIds property value. The invoiceIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getInvoiceIds() {
        return this.invoiceIds;
    }
    /**
     * Gets the labelIds property value. The labelIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getLabelIds() {
        return this.labelIds;
    }
    /**
     * Gets the laneId property value. The laneId property
     * @return a {@link TasksPostRequestBodyLaneId}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyLaneId getLaneId() {
        return this.laneId;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link TasksPostRequestBodyMetadata}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the meterIds property value. The meterIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getMeterIds() {
        return this.meterIds;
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
     * Gets the parentId property value. The parentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParentId() {
        return this.parentId;
    }
    /**
     * Gets the priority property value. The priority property
     * @return a {@link TasksPostRequestBodyPriority}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyPriority getPriority() {
        return this.priority;
    }
    /**
     * Gets the productIds property value. The productIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getProductIds() {
        return this.productIds;
    }
    /**
     * Gets the remindAt property value. The remindAt property
     * @return a {@link TasksPostRequestBodyRemindAt}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyRemindAt getRemindAt() {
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
     * Gets the remindRrule property value. The remindRrule property
     * @return a {@link TasksPostRequestBodyRemindRrule}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyRemindRrule getRemindRrule() {
        return this.remindRrule;
    }
    /**
     * Gets the reservationIds property value. The reservationIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getReservationIds() {
        return this.reservationIds;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link TasksPostRequestBodyStatus}
     */
    @jakarta.annotation.Nullable
    public TasksPostRequestBodyStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the subtasks property value. The subtasks property
     * @return a {@link java.util.List<TasksPostRequestBodySubtasks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TasksPostRequestBodySubtasks> getSubtasks() {
        return this.subtasks;
    }
    /**
     * Gets the terrainIds property value. The terrainIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTerrainIds() {
        return this.terrainIds;
    }
    /**
     * Gets the viewIds property value. The viewIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getViewIds() {
        return this.viewIds;
    }
    /**
     * Gets the voipCallIds property value. The voipCallIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getVoipCallIds() {
        return this.voipCallIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("actions", this.getActions());
        writer.writeCollectionOfPrimitiveValues("assigneeGroupIds", this.getAssigneeGroupIds());
        writer.writeCollectionOfPrimitiveValues("assigneeIds", this.getAssigneeIds());
        writer.writeCollectionOfPrimitiveValues("attachmentIds", this.getAttachmentIds());
        writer.writeCollectionOfPrimitiveValues("bankAccountTransactionIds", this.getBankAccountTransactionIds());
        writer.writeCollectionOfPrimitiveValues("blockedByIds", this.getBlockedByIds());
        writer.writeCollectionOfPrimitiveValues("blockingIds", this.getBlockingIds());
        writer.writeObjectValue("commentId", this.getCommentId());
        writer.writeCollectionOfPrimitiveValues("customerIds", this.getCustomerIds());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeObjectValue("dueDate", this.getDueDate());
        writer.writeCollectionOfPrimitiveValues("inboxThreadIds", this.getInboxThreadIds());
        writer.writeCollectionOfPrimitiveValues("invoiceIds", this.getInvoiceIds());
        writer.writeCollectionOfPrimitiveValues("labelIds", this.getLabelIds());
        writer.writeObjectValue("laneId", this.getLaneId());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeCollectionOfPrimitiveValues("meterIds", this.getMeterIds());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("parentId", this.getParentId());
        writer.writeEnumValue("priority", this.getPriority());
        writer.writeCollectionOfPrimitiveValues("productIds", this.getProductIds());
        writer.writeObjectValue("remindAt", this.getRemindAt());
        writer.writeBooleanValue("remindByEmail", this.getRemindByEmail());
        writer.writeBooleanValue("remindByPush", this.getRemindByPush());
        writer.writeObjectValue("remindRrule", this.getRemindRrule());
        writer.writeCollectionOfPrimitiveValues("reservationIds", this.getReservationIds());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeCollectionOfObjectValues("subtasks", this.getSubtasks());
        writer.writeCollectionOfPrimitiveValues("terrainIds", this.getTerrainIds());
        writer.writeCollectionOfPrimitiveValues("viewIds", this.getViewIds());
        writer.writeCollectionOfPrimitiveValues("voipCallIds", this.getVoipCallIds());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actions property value. The actions property
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<TasksPostRequestBodyActions> value) {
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
     * Sets the assigneeGroupIds property value. The assigneeGroupIds property
     * @param value Value to set for the assigneeGroupIds property.
     */
    public void setAssigneeGroupIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.assigneeGroupIds = value;
    }
    /**
     * Sets the assigneeIds property value. The assigneeIds property
     * @param value Value to set for the assigneeIds property.
     */
    public void setAssigneeIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.assigneeIds = value;
    }
    /**
     * Sets the attachmentIds property value. The attachmentIds property
     * @param value Value to set for the attachmentIds property.
     */
    public void setAttachmentIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.attachmentIds = value;
    }
    /**
     * Sets the bankAccountTransactionIds property value. The bankAccountTransactionIds property
     * @param value Value to set for the bankAccountTransactionIds property.
     */
    public void setBankAccountTransactionIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.bankAccountTransactionIds = value;
    }
    /**
     * Sets the blockedByIds property value. The blockedByIds property
     * @param value Value to set for the blockedByIds property.
     */
    public void setBlockedByIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.blockedByIds = value;
    }
    /**
     * Sets the blockingIds property value. The blockingIds property
     * @param value Value to set for the blockingIds property.
     */
    public void setBlockingIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.blockingIds = value;
    }
    /**
     * Sets the commentId property value. The commentId property
     * @param value Value to set for the commentId property.
     */
    public void setCommentId(@jakarta.annotation.Nullable final TasksPostRequestBodyCommentId value) {
        this.commentId = value;
    }
    /**
     * Sets the customerIds property value. The customerIds property
     * @param value Value to set for the customerIds property.
     */
    public void setCustomerIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.customerIds = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final TasksPostRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final TasksPostRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the dueDate property value. The dueDate property
     * @param value Value to set for the dueDate property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final TasksPostRequestBodyDueDate value) {
        this.dueDate = value;
    }
    /**
     * Sets the inboxThreadIds property value. The inboxThreadIds property
     * @param value Value to set for the inboxThreadIds property.
     */
    public void setInboxThreadIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.inboxThreadIds = value;
    }
    /**
     * Sets the invoiceIds property value. The invoiceIds property
     * @param value Value to set for the invoiceIds property.
     */
    public void setInvoiceIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.invoiceIds = value;
    }
    /**
     * Sets the labelIds property value. The labelIds property
     * @param value Value to set for the labelIds property.
     */
    public void setLabelIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.labelIds = value;
    }
    /**
     * Sets the laneId property value. The laneId property
     * @param value Value to set for the laneId property.
     */
    public void setLaneId(@jakarta.annotation.Nullable final TasksPostRequestBodyLaneId value) {
        this.laneId = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final TasksPostRequestBodyMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the meterIds property value. The meterIds property
     * @param value Value to set for the meterIds property.
     */
    public void setMeterIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.meterIds = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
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
    public void setPriority(@jakarta.annotation.Nullable final TasksPostRequestBodyPriority value) {
        this.priority = value;
    }
    /**
     * Sets the productIds property value. The productIds property
     * @param value Value to set for the productIds property.
     */
    public void setProductIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.productIds = value;
    }
    /**
     * Sets the remindAt property value. The remindAt property
     * @param value Value to set for the remindAt property.
     */
    public void setRemindAt(@jakarta.annotation.Nullable final TasksPostRequestBodyRemindAt value) {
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
     * Sets the remindRrule property value. The remindRrule property
     * @param value Value to set for the remindRrule property.
     */
    public void setRemindRrule(@jakarta.annotation.Nullable final TasksPostRequestBodyRemindRrule value) {
        this.remindRrule = value;
    }
    /**
     * Sets the reservationIds property value. The reservationIds property
     * @param value Value to set for the reservationIds property.
     */
    public void setReservationIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.reservationIds = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final TasksPostRequestBodyStatus value) {
        this.status = value;
    }
    /**
     * Sets the subtasks property value. The subtasks property
     * @param value Value to set for the subtasks property.
     */
    public void setSubtasks(@jakarta.annotation.Nullable final java.util.List<TasksPostRequestBodySubtasks> value) {
        this.subtasks = value;
    }
    /**
     * Sets the terrainIds property value. The terrainIds property
     * @param value Value to set for the terrainIds property.
     */
    public void setTerrainIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.terrainIds = value;
    }
    /**
     * Sets the viewIds property value. The viewIds property
     * @param value Value to set for the viewIds property.
     */
    public void setViewIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.viewIds = value;
    }
    /**
     * Sets the voipCallIds property value. The voipCallIds property
     * @param value Value to set for the voipCallIds property.
     */
    public void setVoipCallIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.voipCallIds = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyCommentIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyCommentId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyCommentIdMember1}
         */
        private TasksPostRequestBodyCommentIdMember1 tasksPostRequestBodyCommentIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyCommentId}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyCommentId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyCommentId result = new TasksPostRequestBodyCommentId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyCommentIdMember1(new TasksPostRequestBodyCommentIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyCommentIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyCommentIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_commentIdMember1 property value. Composed type representation for type {@link TasksPostRequestBodyCommentIdMember1}
         * @return a {@link TasksPostRequestBodyCommentIdMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyCommentIdMember1 getTasksPostRequestBodyCommentIdMember1() {
            return this.tasksPostRequestBodyCommentIdMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyCommentIdMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_commentIdMember1 property value. Composed type representation for type {@link TasksPostRequestBodyCommentIdMember1}
         * @param value Value to set for the tasksPostRequestBody_commentIdMember1 property.
         */
        public void setTasksPostRequestBodyCommentIdMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyCommentIdMember1 value) {
            this.tasksPostRequestBodyCommentIdMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyDescriptionMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyDescriptionMember1}
         */
        private TasksPostRequestBodyDescriptionMember1 tasksPostRequestBodyDescriptionMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyDescription result = new TasksPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyDescriptionMember1(new TasksPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TasksPostRequestBodyDescriptionMember1}
         * @return a {@link TasksPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyDescriptionMember1 getTasksPostRequestBodyDescriptionMember1() {
            return this.tasksPostRequestBodyDescriptionMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link TasksPostRequestBodyDescriptionMember1}
         * @param value Value to set for the tasksPostRequestBody_descriptionMember1 property.
         */
        public void setTasksPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyDescriptionMember1 value) {
            this.tasksPostRequestBodyDescriptionMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link TasksPostRequestBodyDueDateMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyDueDate implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyDueDateMember1}
         */
        private TasksPostRequestBodyDueDateMember1 tasksPostRequestBodyDueDateMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyDueDate}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyDueDate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyDueDate result = new TasksPostRequestBodyDueDate();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setTasksPostRequestBodyDueDateMember1(new TasksPostRequestBodyDueDateMember1());
            }
            return result;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyDueDateMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyDueDateMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the tasksPostRequestBody_dueDateMember1 property value. Composed type representation for type {@link TasksPostRequestBodyDueDateMember1}
         * @return a {@link TasksPostRequestBodyDueDateMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyDueDateMember1 getTasksPostRequestBodyDueDateMember1() {
            return this.tasksPostRequestBodyDueDateMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyDueDateMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the tasksPostRequestBody_dueDateMember1 property value. Composed type representation for type {@link TasksPostRequestBodyDueDateMember1}
         * @param value Value to set for the tasksPostRequestBody_dueDateMember1 property.
         */
        public void setTasksPostRequestBodyDueDateMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyDueDateMember1 value) {
            this.tasksPostRequestBodyDueDateMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyLaneIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyLaneId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyLaneIdMember1}
         */
        private TasksPostRequestBodyLaneIdMember1 tasksPostRequestBodyLaneIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyLaneId}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyLaneId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyLaneId result = new TasksPostRequestBodyLaneId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyLaneIdMember1(new TasksPostRequestBodyLaneIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyLaneIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyLaneIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_laneIdMember1 property value. Composed type representation for type {@link TasksPostRequestBodyLaneIdMember1}
         * @return a {@link TasksPostRequestBodyLaneIdMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyLaneIdMember1 getTasksPostRequestBodyLaneIdMember1() {
            return this.tasksPostRequestBodyLaneIdMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyLaneIdMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_laneIdMember1 property value. Composed type representation for type {@link TasksPostRequestBodyLaneIdMember1}
         * @param value Value to set for the tasksPostRequestBody_laneIdMember1 property.
         */
        public void setTasksPostRequestBodyLaneIdMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyLaneIdMember1 value) {
            this.tasksPostRequestBodyLaneIdMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link TasksPostRequestBodyRemindAtMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyRemindAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyRemindAtMember1}
         */
        private TasksPostRequestBodyRemindAtMember1 tasksPostRequestBodyRemindAtMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyRemindAt}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyRemindAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyRemindAt result = new TasksPostRequestBodyRemindAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setTasksPostRequestBodyRemindAtMember1(new TasksPostRequestBodyRemindAtMember1());
            }
            return result;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyRemindAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyRemindAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the tasksPostRequestBody_remindAtMember1 property value. Composed type representation for type {@link TasksPostRequestBodyRemindAtMember1}
         * @return a {@link TasksPostRequestBodyRemindAtMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyRemindAtMember1 getTasksPostRequestBodyRemindAtMember1() {
            return this.tasksPostRequestBodyRemindAtMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyRemindAtMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the tasksPostRequestBody_remindAtMember1 property value. Composed type representation for type {@link TasksPostRequestBodyRemindAtMember1}
         * @param value Value to set for the tasksPostRequestBody_remindAtMember1 property.
         */
        public void setTasksPostRequestBodyRemindAtMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyRemindAtMember1 value) {
            this.tasksPostRequestBodyRemindAtMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link TasksPostRequestBodyRemindRruleMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TasksPostRequestBodyRemindRrule implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TasksPostRequestBodyRemindRruleMember1}
         */
        private TasksPostRequestBodyRemindRruleMember1 tasksPostRequestBodyRemindRruleMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TasksPostRequestBodyRemindRrule}
         */
        @jakarta.annotation.Nonnull
        public static TasksPostRequestBodyRemindRrule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TasksPostRequestBodyRemindRrule result = new TasksPostRequestBodyRemindRrule();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTasksPostRequestBodyRemindRruleMember1(new TasksPostRequestBodyRemindRruleMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTasksPostRequestBodyRemindRruleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTasksPostRequestBodyRemindRruleMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the tasksPostRequestBody_remindRruleMember1 property value. Composed type representation for type {@link TasksPostRequestBodyRemindRruleMember1}
         * @return a {@link TasksPostRequestBodyRemindRruleMember1}
         */
        @jakarta.annotation.Nullable
        public TasksPostRequestBodyRemindRruleMember1 getTasksPostRequestBodyRemindRruleMember1() {
            return this.tasksPostRequestBodyRemindRruleMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTasksPostRequestBodyRemindRruleMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the tasksPostRequestBody_remindRruleMember1 property value. Composed type representation for type {@link TasksPostRequestBodyRemindRruleMember1}
         * @param value Value to set for the tasksPostRequestBody_remindRruleMember1 property.
         */
        public void setTasksPostRequestBodyRemindRruleMember1(@jakarta.annotation.Nullable final TasksPostRequestBodyRemindRruleMember1 value) {
            this.tasksPostRequestBodyRemindRruleMember1 = value;
        }
    }
}
