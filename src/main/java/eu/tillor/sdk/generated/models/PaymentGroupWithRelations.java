package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaymentGroupWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The assignedAt property
     */
    private OffsetDateTime assignedAt;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=invoice`.
     */
    private PaymentGroupWithRelationsInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * The paymentCount property
     */
    private Double paymentCount;
    /**
     * Only in the response when the request has `include=payments`.
     */
    private java.util.List<Payment> payments;
    /**
     * The status property
     */
    private PaymentGroupWithRelationsStatus status;
    /**
     * The totalAmount property
     */
    private Double totalAmount;
    /**
     * The totalAmountRemaining property
     */
    private Double totalAmountRemaining;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link PaymentGroupWithRelations} and sets the default values.
     */
    public PaymentGroupWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PaymentGroupWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static PaymentGroupWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PaymentGroupWithRelations();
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
     * Gets the assignedAt property value. The assignedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAssignedAt() {
        return this.assignedAt;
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(16);
        deserializerMap.put("assignedAt", (n) -> { this.setAssignedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(PaymentGroupWithRelationsInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("paymentCount", (n) -> { this.setPaymentCount(n.getDoubleValue()); });
        deserializerMap.put("payments", (n) -> { this.setPayments(n.getCollectionOfObjectValues(Payment::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PaymentGroupWithRelationsStatus::forValue)); });
        deserializerMap.put("totalAmount", (n) -> { this.setTotalAmount(n.getDoubleValue()); });
        deserializerMap.put("totalAmountRemaining", (n) -> { this.setTotalAmountRemaining(n.getDoubleValue()); });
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
     * Gets the invoice property value. Only in the response when the request has `include=invoice`.
     * @return a {@link PaymentGroupWithRelationsInvoice}
     */
    @jakarta.annotation.Nullable
    public PaymentGroupWithRelationsInvoice getInvoice() {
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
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
     * Gets the paymentCount property value. The paymentCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPaymentCount() {
        return this.paymentCount;
    }
    /**
     * Gets the payments property value. Only in the response when the request has `include=payments`.
     * @return a {@link java.util.List<Payment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Payment> getPayments() {
        return this.payments;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PaymentGroupWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public PaymentGroupWithRelationsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the totalAmount property value. The totalAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalAmount() {
        return this.totalAmount;
    }
    /**
     * Gets the totalAmountRemaining property value. The totalAmountRemaining property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalAmountRemaining() {
        return this.totalAmountRemaining;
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
        writer.writeOffsetDateTimeValue("assignedAt", this.getAssignedAt());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("paymentCount", this.getPaymentCount());
        writer.writeCollectionOfObjectValues("payments", this.getPayments());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeDoubleValue("totalAmount", this.getTotalAmount());
        writer.writeDoubleValue("totalAmountRemaining", this.getTotalAmountRemaining());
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
     * Sets the assignedAt property value. The assignedAt property
     * @param value Value to set for the assignedAt property.
     */
    public void setAssignedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.assignedAt = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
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
     * Sets the invoice property value. Only in the response when the request has `include=invoice`.
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final PaymentGroupWithRelationsInvoice value) {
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
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the paymentCount property value. The paymentCount property
     * @param value Value to set for the paymentCount property.
     */
    public void setPaymentCount(@jakarta.annotation.Nullable final Double value) {
        this.paymentCount = value;
    }
    /**
     * Sets the payments property value. Only in the response when the request has `include=payments`.
     * @param value Value to set for the payments property.
     */
    public void setPayments(@jakarta.annotation.Nullable final java.util.List<Payment> value) {
        this.payments = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PaymentGroupWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the totalAmount property value. The totalAmount property
     * @param value Value to set for the totalAmount property.
     */
    public void setTotalAmount(@jakarta.annotation.Nullable final Double value) {
        this.totalAmount = value;
    }
    /**
     * Sets the totalAmountRemaining property value. The totalAmountRemaining property
     * @param value Value to set for the totalAmountRemaining property.
     */
    public void setTotalAmountRemaining(@jakarta.annotation.Nullable final Double value) {
        this.totalAmountRemaining = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
