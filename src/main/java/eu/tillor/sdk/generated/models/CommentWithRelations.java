package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommentWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=attachments`.
     */
    private java.util.List<Attachment> attachments;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The content property
     */
    private String content;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=createdBy`.
     */
    private CommentWithRelationsCreatedBy createdBy;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private CommentWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * Only in the response when the request has `include=emailReplyTokens`.
     */
    private java.util.List<CommentWithRelationsEmailReplyTokens> emailReplyTokens;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The id property
     */
    private String id;
    /**
     * The inboundEmailId property
     */
    private String inboundEmailId;
    /**
     * Only in the response when the request has `include=invoice`.
     */
    private CommentWithRelationsInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * Only in the response when the request has `include=mentionedUsers`.
     */
    private java.util.List<User> mentionedUsers;
    /**
     * Only in the response when the request has `include=meter`.
     */
    private CommentWithRelationsMeter meter;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * Only in the response when the request has `include=parent`.
     */
    private CommentWithRelationsParent parent;
    /**
     * The parentId property
     */
    private String parentId;
    /**
     * Only in the response when the request has `include=payment`.
     */
    private CommentWithRelationsPayment payment;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * Only in the response when the request has `include=paymentReport`.
     */
    private CommentWithRelationsPaymentReport paymentReport;
    /**
     * The paymentReportId property
     */
    private String paymentReportId;
    /**
     * The pinned property
     */
    private Boolean pinned;
    /**
     * Only in the response when the request has `include=replies`.
     */
    private java.util.List<Comment> replies;
    /**
     * Only in the response when the request has `include=reservation`.
     */
    private CommentWithRelationsReservation reservation;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The resolvedAt property
     */
    private OffsetDateTime resolvedAt;
    /**
     * Only in the response when the request has `include=resolvedBy`.
     */
    private CommentWithRelationsResolvedBy resolvedBy;
    /**
     * The resolvedById property
     */
    private String resolvedById;
    /**
     * The sanitizedContent property
     */
    private String sanitizedContent;
    /**
     * The style property
     */
    private CommentWithRelationsStyle style;
    /**
     * Only in the response when the request has `include=task`.
     */
    private CommentWithRelationsTask task;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * Only in the response when the request has `include=terrain`.
     */
    private CommentWithRelationsTerrain terrain;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link CommentWithRelations} and sets the default values.
     */
    public CommentWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommentWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static CommentWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommentWithRelations();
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
     * Gets the content property value. The content property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContent() {
        return this.content;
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
     * @return a {@link CommentWithRelationsCreatedBy}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsCreatedBy getCreatedBy() {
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
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link CommentWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsCustomer getCustomer() {
        return this.customer;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the emailReplyTokens property value. Only in the response when the request has `include=emailReplyTokens`.
     * @return a {@link java.util.List<CommentWithRelationsEmailReplyTokens>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CommentWithRelationsEmailReplyTokens> getEmailReplyTokens() {
        return this.emailReplyTokens;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(38);
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(Attachment::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("content", (n) -> { this.setContent(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getObjectValue(CommentWithRelationsCreatedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(CommentWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("emailReplyTokens", (n) -> { this.setEmailReplyTokens(n.getCollectionOfObjectValues(CommentWithRelationsEmailReplyTokens::createFromDiscriminatorValue)); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inboundEmailId", (n) -> { this.setInboundEmailId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(CommentWithRelationsInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("mentionedUsers", (n) -> { this.setMentionedUsers(n.getCollectionOfObjectValues(User::createFromDiscriminatorValue)); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(CommentWithRelationsMeter::createFromDiscriminatorValue)); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("parent", (n) -> { this.setParent(n.getObjectValue(CommentWithRelationsParent::createFromDiscriminatorValue)); });
        deserializerMap.put("parentId", (n) -> { this.setParentId(n.getStringValue()); });
        deserializerMap.put("payment", (n) -> { this.setPayment(n.getObjectValue(CommentWithRelationsPayment::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("paymentReport", (n) -> { this.setPaymentReport(n.getObjectValue(CommentWithRelationsPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentReportId", (n) -> { this.setPaymentReportId(n.getStringValue()); });
        deserializerMap.put("pinned", (n) -> { this.setPinned(n.getBooleanValue()); });
        deserializerMap.put("replies", (n) -> { this.setReplies(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("reservation", (n) -> { this.setReservation(n.getObjectValue(CommentWithRelationsReservation::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("resolvedAt", (n) -> { this.setResolvedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("resolvedBy", (n) -> { this.setResolvedBy(n.getObjectValue(CommentWithRelationsResolvedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("resolvedById", (n) -> { this.setResolvedById(n.getStringValue()); });
        deserializerMap.put("sanitizedContent", (n) -> { this.setSanitizedContent(n.getStringValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getEnumValue(CommentWithRelationsStyle::forValue)); });
        deserializerMap.put("task", (n) -> { this.setTask(n.getObjectValue(CommentWithRelationsTask::createFromDiscriminatorValue)); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("terrain", (n) -> { this.setTerrain(n.getObjectValue(CommentWithRelationsTerrain::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the inboundEmailId property value. The inboundEmailId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInboundEmailId() {
        return this.inboundEmailId;
    }
    /**
     * Gets the invoice property value. Only in the response when the request has `include=invoice`.
     * @return a {@link CommentWithRelationsInvoice}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsInvoice getInvoice() {
        return this.invoice;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the mentionedUsers property value. Only in the response when the request has `include=mentionedUsers`.
     * @return a {@link java.util.List<User>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<User> getMentionedUsers() {
        return this.mentionedUsers;
    }
    /**
     * Gets the meter property value. Only in the response when the request has `include=meter`.
     * @return a {@link CommentWithRelationsMeter}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsMeter getMeter() {
        return this.meter;
    }
    /**
     * Gets the meterId property value. The meterId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterId() {
        return this.meterId;
    }
    /**
     * Gets the parent property value. Only in the response when the request has `include=parent`.
     * @return a {@link CommentWithRelationsParent}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsParent getParent() {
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
     * Gets the payment property value. Only in the response when the request has `include=payment`.
     * @return a {@link CommentWithRelationsPayment}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsPayment getPayment() {
        return this.payment;
    }
    /**
     * Gets the paymentId property value. The paymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentId() {
        return this.paymentId;
    }
    /**
     * Gets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @return a {@link CommentWithRelationsPaymentReport}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsPaymentReport getPaymentReport() {
        return this.paymentReport;
    }
    /**
     * Gets the paymentReportId property value. The paymentReportId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentReportId() {
        return this.paymentReportId;
    }
    /**
     * Gets the pinned property value. The pinned property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPinned() {
        return this.pinned;
    }
    /**
     * Gets the replies property value. Only in the response when the request has `include=replies`.
     * @return a {@link java.util.List<Comment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Comment> getReplies() {
        return this.replies;
    }
    /**
     * Gets the reservation property value. Only in the response when the request has `include=reservation`.
     * @return a {@link CommentWithRelationsReservation}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsReservation getReservation() {
        return this.reservation;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the resolvedAt property value. The resolvedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getResolvedAt() {
        return this.resolvedAt;
    }
    /**
     * Gets the resolvedBy property value. Only in the response when the request has `include=resolvedBy`.
     * @return a {@link CommentWithRelationsResolvedBy}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsResolvedBy getResolvedBy() {
        return this.resolvedBy;
    }
    /**
     * Gets the resolvedById property value. The resolvedById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getResolvedById() {
        return this.resolvedById;
    }
    /**
     * Gets the sanitizedContent property value. The sanitizedContent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSanitizedContent() {
        return this.sanitizedContent;
    }
    /**
     * Gets the style property value. The style property
     * @return a {@link CommentWithRelationsStyle}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsStyle getStyle() {
        return this.style;
    }
    /**
     * Gets the task property value. Only in the response when the request has `include=task`.
     * @return a {@link CommentWithRelationsTask}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsTask getTask() {
        return this.task;
    }
    /**
     * Gets the taskId property value. The taskId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskId() {
        return this.taskId;
    }
    /**
     * Gets the tasks property value. Only in the response when the request has `include=tasks`.
     * @return a {@link java.util.List<Task>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Task> getTasks() {
        return this.tasks;
    }
    /**
     * Gets the terrain property value. Only in the response when the request has `include=terrain`.
     * @return a {@link CommentWithRelationsTerrain}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsTerrain getTerrain() {
        return this.terrain;
    }
    /**
     * Gets the terrainId property value. The terrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainId() {
        return this.terrainId;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("attachments", this.getAttachments());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeStringValue("content", this.getContent());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdBy", this.getCreatedBy());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeCollectionOfObjectValues("emailReplyTokens", this.getEmailReplyTokens());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("inboundEmailId", this.getInboundEmailId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeCollectionOfObjectValues("mentionedUsers", this.getMentionedUsers());
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeObjectValue("parent", this.getParent());
        writer.writeStringValue("parentId", this.getParentId());
        writer.writeObjectValue("payment", this.getPayment());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeObjectValue("paymentReport", this.getPaymentReport());
        writer.writeStringValue("paymentReportId", this.getPaymentReportId());
        writer.writeBooleanValue("pinned", this.getPinned());
        writer.writeCollectionOfObjectValues("replies", this.getReplies());
        writer.writeObjectValue("reservation", this.getReservation());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeOffsetDateTimeValue("resolvedAt", this.getResolvedAt());
        writer.writeObjectValue("resolvedBy", this.getResolvedBy());
        writer.writeStringValue("resolvedById", this.getResolvedById());
        writer.writeStringValue("sanitizedContent", this.getSanitizedContent());
        writer.writeEnumValue("style", this.getStyle());
        writer.writeObjectValue("task", this.getTask());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeObjectValue("terrain", this.getTerrain());
        writer.writeStringValue("terrainId", this.getTerrainId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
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
     * Sets the content property value. The content property
     * @param value Value to set for the content property.
     */
    public void setContent(@jakarta.annotation.Nullable final String value) {
        this.content = value;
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
    public void setCreatedBy(@jakarta.annotation.Nullable final CommentWithRelationsCreatedBy value) {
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
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final CommentWithRelationsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the emailReplyTokens property value. Only in the response when the request has `include=emailReplyTokens`.
     * @param value Value to set for the emailReplyTokens property.
     */
    public void setEmailReplyTokens(@jakarta.annotation.Nullable final java.util.List<CommentWithRelationsEmailReplyTokens> value) {
        this.emailReplyTokens = value;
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
     * Sets the inboundEmailId property value. The inboundEmailId property
     * @param value Value to set for the inboundEmailId property.
     */
    public void setInboundEmailId(@jakarta.annotation.Nullable final String value) {
        this.inboundEmailId = value;
    }
    /**
     * Sets the invoice property value. Only in the response when the request has `include=invoice`.
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final CommentWithRelationsInvoice value) {
        this.invoice = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the mentionedUsers property value. Only in the response when the request has `include=mentionedUsers`.
     * @param value Value to set for the mentionedUsers property.
     */
    public void setMentionedUsers(@jakarta.annotation.Nullable final java.util.List<User> value) {
        this.mentionedUsers = value;
    }
    /**
     * Sets the meter property value. Only in the response when the request has `include=meter`.
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final CommentWithRelationsMeter value) {
        this.meter = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
    }
    /**
     * Sets the parent property value. Only in the response when the request has `include=parent`.
     * @param value Value to set for the parent property.
     */
    public void setParent(@jakarta.annotation.Nullable final CommentWithRelationsParent value) {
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
     * Sets the payment property value. Only in the response when the request has `include=payment`.
     * @param value Value to set for the payment property.
     */
    public void setPayment(@jakarta.annotation.Nullable final CommentWithRelationsPayment value) {
        this.payment = value;
    }
    /**
     * Sets the paymentId property value. The paymentId property
     * @param value Value to set for the paymentId property.
     */
    public void setPaymentId(@jakarta.annotation.Nullable final String value) {
        this.paymentId = value;
    }
    /**
     * Sets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @param value Value to set for the paymentReport property.
     */
    public void setPaymentReport(@jakarta.annotation.Nullable final CommentWithRelationsPaymentReport value) {
        this.paymentReport = value;
    }
    /**
     * Sets the paymentReportId property value. The paymentReportId property
     * @param value Value to set for the paymentReportId property.
     */
    public void setPaymentReportId(@jakarta.annotation.Nullable final String value) {
        this.paymentReportId = value;
    }
    /**
     * Sets the pinned property value. The pinned property
     * @param value Value to set for the pinned property.
     */
    public void setPinned(@jakarta.annotation.Nullable final Boolean value) {
        this.pinned = value;
    }
    /**
     * Sets the replies property value. Only in the response when the request has `include=replies`.
     * @param value Value to set for the replies property.
     */
    public void setReplies(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.replies = value;
    }
    /**
     * Sets the reservation property value. Only in the response when the request has `include=reservation`.
     * @param value Value to set for the reservation property.
     */
    public void setReservation(@jakarta.annotation.Nullable final CommentWithRelationsReservation value) {
        this.reservation = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the resolvedAt property value. The resolvedAt property
     * @param value Value to set for the resolvedAt property.
     */
    public void setResolvedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.resolvedAt = value;
    }
    /**
     * Sets the resolvedBy property value. Only in the response when the request has `include=resolvedBy`.
     * @param value Value to set for the resolvedBy property.
     */
    public void setResolvedBy(@jakarta.annotation.Nullable final CommentWithRelationsResolvedBy value) {
        this.resolvedBy = value;
    }
    /**
     * Sets the resolvedById property value. The resolvedById property
     * @param value Value to set for the resolvedById property.
     */
    public void setResolvedById(@jakarta.annotation.Nullable final String value) {
        this.resolvedById = value;
    }
    /**
     * Sets the sanitizedContent property value. The sanitizedContent property
     * @param value Value to set for the sanitizedContent property.
     */
    public void setSanitizedContent(@jakarta.annotation.Nullable final String value) {
        this.sanitizedContent = value;
    }
    /**
     * Sets the style property value. The style property
     * @param value Value to set for the style property.
     */
    public void setStyle(@jakarta.annotation.Nullable final CommentWithRelationsStyle value) {
        this.style = value;
    }
    /**
     * Sets the task property value. Only in the response when the request has `include=task`.
     * @param value Value to set for the task property.
     */
    public void setTask(@jakarta.annotation.Nullable final CommentWithRelationsTask value) {
        this.task = value;
    }
    /**
     * Sets the taskId property value. The taskId property
     * @param value Value to set for the taskId property.
     */
    public void setTaskId(@jakarta.annotation.Nullable final String value) {
        this.taskId = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the terrain property value. Only in the response when the request has `include=terrain`.
     * @param value Value to set for the terrain property.
     */
    public void setTerrain(@jakarta.annotation.Nullable final CommentWithRelationsTerrain value) {
        this.terrain = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
