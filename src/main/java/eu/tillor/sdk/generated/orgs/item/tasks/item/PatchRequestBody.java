package eu.tillor.sdk.generated.orgs.item.tasks.item;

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
public class PatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * The actions property
     */
    private java.util.List<PatchRequestBodyActions> actions;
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
    private Object commentId;
    /**
     * The customerIds property
     */
    private java.util.List<String> customerIds;
    /**
     * The customFields property
     */
    private PatchRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private PatchRequestBodyDescription description;
    /**
     * The dueDate property
     */
    private PatchRequestBodyDueDate dueDate;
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
     * The meterIds property
     */
    private java.util.List<String> meterIds;
    /**
     * The name property
     */
    private String name;
    /**
     * The priority property
     */
    private PatchRequestBodyPriority priority;
    /**
     * The productIds property
     */
    private java.util.List<String> productIds;
    /**
     * The remindAt property
     */
    private PatchRequestBodyRemindAt remindAt;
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
    private PatchRequestBodyRemindRrule remindRrule;
    /**
     * The reservationIds property
     */
    private java.util.List<String> reservationIds;
    /**
     * The status property
     */
    private PatchRequestBodyStatus status;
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
     * Instantiates a new {@link PatchRequestBody} and sets the default values.
     */
    public PatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PatchRequestBody();
    }
    /**
     * Gets the actions property value. The actions property
     * @return a {@link java.util.List<PatchRequestBodyActions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PatchRequestBodyActions> getActions() {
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
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCommentId() {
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
     * @return a {@link PatchRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link PatchRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the dueDate property value. The dueDate property
     * @return a {@link PatchRequestBodyDueDate}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyDueDate getDueDate() {
        return this.dueDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(28);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(PatchRequestBodyActions::createFromDiscriminatorValue)); });
        deserializerMap.put("assigneeGroupIds", (n) -> { this.setAssigneeGroupIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("assigneeIds", (n) -> { this.setAssigneeIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("attachmentIds", (n) -> { this.setAttachmentIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("bankAccountTransactionIds", (n) -> { this.setBankAccountTransactionIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("blockedByIds", (n) -> { this.setBlockedByIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("blockingIds", (n) -> { this.setBlockingIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("commentId", (n) -> { this.setCommentId(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(PatchRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customerIds", (n) -> { this.setCustomerIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(PatchRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getObjectValue(PatchRequestBodyDueDate::createFromDiscriminatorValue)); });
        deserializerMap.put("inboxThreadIds", (n) -> { this.setInboxThreadIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("invoiceIds", (n) -> { this.setInvoiceIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("labelIds", (n) -> { this.setLabelIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("meterIds", (n) -> { this.setMeterIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("priority", (n) -> { this.setPriority(n.getEnumValue(PatchRequestBodyPriority::forValue)); });
        deserializerMap.put("productIds", (n) -> { this.setProductIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("remindAt", (n) -> { this.setRemindAt(n.getObjectValue(PatchRequestBodyRemindAt::createFromDiscriminatorValue)); });
        deserializerMap.put("remindByEmail", (n) -> { this.setRemindByEmail(n.getBooleanValue()); });
        deserializerMap.put("remindByPush", (n) -> { this.setRemindByPush(n.getBooleanValue()); });
        deserializerMap.put("remindRrule", (n) -> { this.setRemindRrule(n.getObjectValue(PatchRequestBodyRemindRrule::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationIds", (n) -> { this.setReservationIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PatchRequestBodyStatus::forValue)); });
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
     * Gets the priority property value. The priority property
     * @return a {@link PatchRequestBodyPriority}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyPriority getPriority() {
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
     * @return a {@link PatchRequestBodyRemindAt}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyRemindAt getRemindAt() {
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
     * @return a {@link PatchRequestBodyRemindRrule}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyRemindRrule getRemindRrule() {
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
     * @return a {@link PatchRequestBodyStatus}
     */
    @jakarta.annotation.Nullable
    public PatchRequestBodyStatus getStatus() {
        return this.status;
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
        writer.writeObjectValue("commentId", eu.tillor.sdk.internal.Json.toNode(this.getCommentId()));
        writer.writeCollectionOfPrimitiveValues("customerIds", this.getCustomerIds());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeObjectValue("dueDate", this.getDueDate());
        writer.writeCollectionOfPrimitiveValues("inboxThreadIds", this.getInboxThreadIds());
        writer.writeCollectionOfPrimitiveValues("invoiceIds", this.getInvoiceIds());
        writer.writeCollectionOfPrimitiveValues("labelIds", this.getLabelIds());
        writer.writeCollectionOfPrimitiveValues("meterIds", this.getMeterIds());
        writer.writeStringValue("name", this.getName());
        writer.writeEnumValue("priority", this.getPriority());
        writer.writeCollectionOfPrimitiveValues("productIds", this.getProductIds());
        writer.writeObjectValue("remindAt", this.getRemindAt());
        writer.writeBooleanValue("remindByEmail", this.getRemindByEmail());
        writer.writeBooleanValue("remindByPush", this.getRemindByPush());
        writer.writeObjectValue("remindRrule", this.getRemindRrule());
        writer.writeCollectionOfPrimitiveValues("reservationIds", this.getReservationIds());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeCollectionOfPrimitiveValues("terrainIds", this.getTerrainIds());
        writer.writeCollectionOfPrimitiveValues("viewIds", this.getViewIds());
        writer.writeCollectionOfPrimitiveValues("voipCallIds", this.getVoipCallIds());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actions property value. The actions property
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<PatchRequestBodyActions> value) {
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
    public void setCommentId(@jakarta.annotation.Nullable final Object value) {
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
    public void setCustomFields(@jakarta.annotation.Nullable final PatchRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final PatchRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the dueDate property value. The dueDate property
     * @param value Value to set for the dueDate property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final PatchRequestBodyDueDate value) {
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
     * Sets the priority property value. The priority property
     * @param value Value to set for the priority property.
     */
    public void setPriority(@jakarta.annotation.Nullable final PatchRequestBodyPriority value) {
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
    public void setRemindAt(@jakarta.annotation.Nullable final PatchRequestBodyRemindAt value) {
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
    public void setRemindRrule(@jakarta.annotation.Nullable final PatchRequestBodyRemindRrule value) {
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
    public void setStatus(@jakarta.annotation.Nullable final PatchRequestBodyStatus value) {
        this.status = value;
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
     * Composed type wrapper for classes {@link PatchRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyDescriptionMember1}
         */
        private PatchRequestBodyDescriptionMember1 patchRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyDescription result = new PatchRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyDescriptionMember1(new PatchRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link PatchRequestBodyDescriptionMember1}
         * @return a {@link PatchRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyDescriptionMember1 getPatchRequestBodyDescriptionMember1() {
            return this.patchRequestBodyDescriptionMember1;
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getPatchRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link PatchRequestBodyDescriptionMember1}
         * @param value Value to set for the PatchRequestBody_descriptionMember1 property.
         */
        public void setPatchRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final PatchRequestBodyDescriptionMember1 value) {
            this.patchRequestBodyDescriptionMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link PatchRequestBodyDueDateMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyDueDate implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link PatchRequestBodyDueDateMember1}
         */
        private PatchRequestBodyDueDateMember1 patchRequestBodyDueDateMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyDueDate}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyDueDate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyDueDate result = new PatchRequestBodyDueDate();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setPatchRequestBodyDueDateMember1(new PatchRequestBodyDueDateMember1());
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
            if (this.getPatchRequestBodyDueDateMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyDueDateMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_dueDateMember1 property value. Composed type representation for type {@link PatchRequestBodyDueDateMember1}
         * @return a {@link PatchRequestBodyDueDateMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyDueDateMember1 getPatchRequestBodyDueDateMember1() {
            return this.patchRequestBodyDueDateMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyDueDateMember1());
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
         * Sets the PatchRequestBody_dueDateMember1 property value. Composed type representation for type {@link PatchRequestBodyDueDateMember1}
         * @param value Value to set for the PatchRequestBody_dueDateMember1 property.
         */
        public void setPatchRequestBodyDueDateMember1(@jakarta.annotation.Nullable final PatchRequestBodyDueDateMember1 value) {
            this.patchRequestBodyDueDateMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link PatchRequestBodyRemindAtMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyRemindAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link PatchRequestBodyRemindAtMember1}
         */
        private PatchRequestBodyRemindAtMember1 patchRequestBodyRemindAtMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyRemindAt}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyRemindAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyRemindAt result = new PatchRequestBodyRemindAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setPatchRequestBodyRemindAtMember1(new PatchRequestBodyRemindAtMember1());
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
            if (this.getPatchRequestBodyRemindAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyRemindAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_remindAtMember1 property value. Composed type representation for type {@link PatchRequestBodyRemindAtMember1}
         * @return a {@link PatchRequestBodyRemindAtMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyRemindAtMember1 getPatchRequestBodyRemindAtMember1() {
            return this.patchRequestBodyRemindAtMember1;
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
                writer.writeObjectValue(null, this.getPatchRequestBodyRemindAtMember1());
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
         * Sets the PatchRequestBody_remindAtMember1 property value. Composed type representation for type {@link PatchRequestBodyRemindAtMember1}
         * @param value Value to set for the PatchRequestBody_remindAtMember1 property.
         */
        public void setPatchRequestBodyRemindAtMember1(@jakarta.annotation.Nullable final PatchRequestBodyRemindAtMember1 value) {
            this.patchRequestBodyRemindAtMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PatchRequestBodyRemindRruleMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PatchRequestBodyRemindRrule implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PatchRequestBodyRemindRruleMember1}
         */
        private PatchRequestBodyRemindRruleMember1 patchRequestBodyRemindRruleMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PatchRequestBodyRemindRrule}
         */
        @jakarta.annotation.Nonnull
        public static PatchRequestBodyRemindRrule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PatchRequestBodyRemindRrule result = new PatchRequestBodyRemindRrule();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPatchRequestBodyRemindRruleMember1(new PatchRequestBodyRemindRruleMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPatchRequestBodyRemindRruleMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPatchRequestBodyRemindRruleMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PatchRequestBody_remindRruleMember1 property value. Composed type representation for type {@link PatchRequestBodyRemindRruleMember1}
         * @return a {@link PatchRequestBodyRemindRruleMember1}
         */
        @jakarta.annotation.Nullable
        public PatchRequestBodyRemindRruleMember1 getPatchRequestBodyRemindRruleMember1() {
            return this.patchRequestBodyRemindRruleMember1;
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getPatchRequestBodyRemindRruleMember1());
            }
        }
        /**
         * Sets the PatchRequestBody_remindRruleMember1 property value. Composed type representation for type {@link PatchRequestBodyRemindRruleMember1}
         * @param value Value to set for the PatchRequestBody_remindRruleMember1 property.
         */
        public void setPatchRequestBodyRemindRruleMember1(@jakarta.annotation.Nullable final PatchRequestBodyRemindRruleMember1 value) {
            this.patchRequestBodyRemindRruleMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
