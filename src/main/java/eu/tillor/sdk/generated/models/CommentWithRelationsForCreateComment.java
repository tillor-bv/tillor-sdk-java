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
public class CommentWithRelationsForCreateComment implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The attachments property
     */
    private java.util.List<CommentWithRelationsForCreateCommentAttachments> attachments;
    /**
     * The content property
     */
    private String content;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdBy property
     */
    private CommentWithRelationsForCreateCommentCreatedBy createdBy;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The customer property
     */
    private CommentWithRelationsForCreateCommentCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The id property
     */
    private String id;
    /**
     * The inboundEmailId property
     */
    private String inboundEmailId;
    /**
     * The invoice property
     */
    private CommentWithRelationsForCreateCommentInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The meter property
     */
    private CommentWithRelationsForCreateCommentMeter meter;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The parentId property
     */
    private String parentId;
    /**
     * The payment property
     */
    private CommentWithRelationsForCreateCommentPayment payment;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * The paymentReport property
     */
    private CommentWithRelationsForCreateCommentPaymentReport paymentReport;
    /**
     * The paymentReportId property
     */
    private String paymentReportId;
    /**
     * The pinned property
     */
    private Boolean pinned;
    /**
     * The reservation property
     */
    private CommentWithRelationsForCreateCommentReservation reservation;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The resolvedAt property
     */
    private OffsetDateTime resolvedAt;
    /**
     * The resolvedBy property
     */
    private CommentWithRelationsForCreateCommentResolvedBy resolvedBy;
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
    private CommentWithRelationsForCreateCommentStyle style;
    /**
     * The task property
     */
    private CommentWithRelationsForCreateCommentTask task;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * The tasks property
     */
    private java.util.List<TaskWithRelations> tasks;
    /**
     * The terrain property
     */
    private CommentWithRelationsForCreateCommentTerrain terrain;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link CommentWithRelationsForCreateComment} and sets the default values.
     */
    public CommentWithRelationsForCreateComment() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommentWithRelationsForCreateComment}
     */
    @jakarta.annotation.Nonnull
    public static CommentWithRelationsForCreateComment createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommentWithRelationsForCreateComment();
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
     * Gets the attachments property value. The attachments property
     * @return a {@link java.util.List<CommentWithRelationsForCreateCommentAttachments>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CommentWithRelationsForCreateCommentAttachments> getAttachments() {
        return this.attachments;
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
     * Gets the createdBy property value. The createdBy property
     * @return a {@link CommentWithRelationsForCreateCommentCreatedBy}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentCreatedBy getCreatedBy() {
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
     * Gets the customer property value. The customer property
     * @return a {@link CommentWithRelationsForCreateCommentCustomer}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentCustomer getCustomer() {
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(32);
        deserializerMap.put("attachments", (n) -> { this.setAttachments(n.getCollectionOfObjectValues(CommentWithRelationsForCreateCommentAttachments::createFromDiscriminatorValue)); });
        deserializerMap.put("content", (n) -> { this.setContent(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdBy", (n) -> { this.setCreatedBy(n.getObjectValue(CommentWithRelationsForCreateCommentCreatedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(CommentWithRelationsForCreateCommentCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inboundEmailId", (n) -> { this.setInboundEmailId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(CommentWithRelationsForCreateCommentInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(CommentWithRelationsForCreateCommentMeter::createFromDiscriminatorValue)); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("parentId", (n) -> { this.setParentId(n.getStringValue()); });
        deserializerMap.put("payment", (n) -> { this.setPayment(n.getObjectValue(CommentWithRelationsForCreateCommentPayment::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("paymentReport", (n) -> { this.setPaymentReport(n.getObjectValue(CommentWithRelationsForCreateCommentPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentReportId", (n) -> { this.setPaymentReportId(n.getStringValue()); });
        deserializerMap.put("pinned", (n) -> { this.setPinned(n.getBooleanValue()); });
        deserializerMap.put("reservation", (n) -> { this.setReservation(n.getObjectValue(CommentWithRelationsForCreateCommentReservation::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("resolvedAt", (n) -> { this.setResolvedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("resolvedBy", (n) -> { this.setResolvedBy(n.getObjectValue(CommentWithRelationsForCreateCommentResolvedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("resolvedById", (n) -> { this.setResolvedById(n.getStringValue()); });
        deserializerMap.put("sanitizedContent", (n) -> { this.setSanitizedContent(n.getStringValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getEnumValue(CommentWithRelationsForCreateCommentStyle::forValue)); });
        deserializerMap.put("task", (n) -> { this.setTask(n.getObjectValue(CommentWithRelationsForCreateCommentTask::createFromDiscriminatorValue)); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(TaskWithRelations::createFromDiscriminatorValue)); });
        deserializerMap.put("terrain", (n) -> { this.setTerrain(n.getObjectValue(CommentWithRelationsForCreateCommentTerrain::createFromDiscriminatorValue)); });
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
     * Gets the invoice property value. The invoice property
     * @return a {@link CommentWithRelationsForCreateCommentInvoice}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentInvoice getInvoice() {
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
     * Gets the meter property value. The meter property
     * @return a {@link CommentWithRelationsForCreateCommentMeter}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentMeter getMeter() {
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
     * Gets the parentId property value. The parentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParentId() {
        return this.parentId;
    }
    /**
     * Gets the payment property value. The payment property
     * @return a {@link CommentWithRelationsForCreateCommentPayment}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentPayment getPayment() {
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
     * Gets the paymentReport property value. The paymentReport property
     * @return a {@link CommentWithRelationsForCreateCommentPaymentReport}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentPaymentReport getPaymentReport() {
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
     * Gets the reservation property value. The reservation property
     * @return a {@link CommentWithRelationsForCreateCommentReservation}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentReservation getReservation() {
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
     * Gets the resolvedBy property value. The resolvedBy property
     * @return a {@link CommentWithRelationsForCreateCommentResolvedBy}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentResolvedBy getResolvedBy() {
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
     * @return a {@link CommentWithRelationsForCreateCommentStyle}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentStyle getStyle() {
        return this.style;
    }
    /**
     * Gets the task property value. The task property
     * @return a {@link CommentWithRelationsForCreateCommentTask}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentTask getTask() {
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
     * Gets the tasks property value. The tasks property
     * @return a {@link java.util.List<TaskWithRelations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelations> getTasks() {
        return this.tasks;
    }
    /**
     * Gets the terrain property value. The terrain property
     * @return a {@link CommentWithRelationsForCreateCommentTerrain}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsForCreateCommentTerrain getTerrain() {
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
        writer.writeStringValue("content", this.getContent());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("createdBy", this.getCreatedBy());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("inboundEmailId", this.getInboundEmailId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeStringValue("parentId", this.getParentId());
        writer.writeObjectValue("payment", this.getPayment());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeObjectValue("paymentReport", this.getPaymentReport());
        writer.writeStringValue("paymentReportId", this.getPaymentReportId());
        writer.writeBooleanValue("pinned", this.getPinned());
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
     * Sets the attachments property value. The attachments property
     * @param value Value to set for the attachments property.
     */
    public void setAttachments(@jakarta.annotation.Nullable final java.util.List<CommentWithRelationsForCreateCommentAttachments> value) {
        this.attachments = value;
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
     * Sets the createdBy property value. The createdBy property
     * @param value Value to set for the createdBy property.
     */
    public void setCreatedBy(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentCreatedBy value) {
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
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentCustomer value) {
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
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentInvoice value) {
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
     * Sets the meter property value. The meter property
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentMeter value) {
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
     * Sets the parentId property value. The parentId property
     * @param value Value to set for the parentId property.
     */
    public void setParentId(@jakarta.annotation.Nullable final String value) {
        this.parentId = value;
    }
    /**
     * Sets the payment property value. The payment property
     * @param value Value to set for the payment property.
     */
    public void setPayment(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentPayment value) {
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
     * Sets the paymentReport property value. The paymentReport property
     * @param value Value to set for the paymentReport property.
     */
    public void setPaymentReport(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentPaymentReport value) {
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
     * Sets the reservation property value. The reservation property
     * @param value Value to set for the reservation property.
     */
    public void setReservation(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentReservation value) {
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
     * Sets the resolvedBy property value. The resolvedBy property
     * @param value Value to set for the resolvedBy property.
     */
    public void setResolvedBy(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentResolvedBy value) {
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
    public void setStyle(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentStyle value) {
        this.style = value;
    }
    /**
     * Sets the task property value. The task property
     * @param value Value to set for the task property.
     */
    public void setTask(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentTask value) {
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
     * Sets the tasks property value. The tasks property
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<TaskWithRelations> value) {
        this.tasks = value;
    }
    /**
     * Sets the terrain property value. The terrain property
     * @param value Value to set for the terrain property.
     */
    public void setTerrain(@jakarta.annotation.Nullable final CommentWithRelationsForCreateCommentTerrain value) {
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
