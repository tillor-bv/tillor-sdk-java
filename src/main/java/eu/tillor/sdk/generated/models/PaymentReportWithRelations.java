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
public class PaymentReportWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=bankAccountTransactions`.
     */
    private java.util.List<BankAccountTransaction> bankAccountTransactions;
    /**
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<Comment> comments;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The displayId property
     */
    private String displayId;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The mollieSettlement property
     */
    private Object mollieSettlement;
    /**
     * The mollieSettlementId property
     */
    private String mollieSettlementId;
    /**
     * The paymentCount property
     */
    private Double paymentCount;
    /**
     * Only in the response when the request has `include=payments`.
     */
    private java.util.List<Payment> payments;
    /**
     * Only in the response when the request has `include=printQueueJobs`.
     */
    private java.util.List<PrintQueueJob> printQueueJobs;
    /**
     * The reportDate property
     */
    private OffsetDateTime reportDate;
    /**
     * The status property
     */
    private PaymentReportWithRelationsStatus status;
    /**
     * The totalAmount property
     */
    private Double totalAmount;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link PaymentReportWithRelations} and sets the default values.
     */
    public PaymentReportWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PaymentReportWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static PaymentReportWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PaymentReportWithRelations();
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
     * Gets the bankAccountTransactions property value. Only in the response when the request has `include=bankAccountTransactions`.
     * @return a {@link java.util.List<BankAccountTransaction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<BankAccountTransaction> getBankAccountTransactions() {
        return this.bankAccountTransactions;
    }
    /**
     * Gets the comments property value. Only in the response when the request has `include=comments`.
     * @return a {@link java.util.List<Comment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Comment> getComments() {
        return this.comments;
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
     * Gets the displayId property value. The displayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayId() {
        return this.displayId;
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
        deserializerMap.put("bankAccountTransactions", (n) -> { this.setBankAccountTransactions(n.getCollectionOfObjectValues(BankAccountTransaction::createFromDiscriminatorValue)); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("mollieSettlement", (n) -> { this.setMollieSettlement(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("mollieSettlementId", (n) -> { this.setMollieSettlementId(n.getStringValue()); });
        deserializerMap.put("paymentCount", (n) -> { this.setPaymentCount(n.getDoubleValue()); });
        deserializerMap.put("payments", (n) -> { this.setPayments(n.getCollectionOfObjectValues(Payment::createFromDiscriminatorValue)); });
        deserializerMap.put("printQueueJobs", (n) -> { this.setPrintQueueJobs(n.getCollectionOfObjectValues(PrintQueueJob::createFromDiscriminatorValue)); });
        deserializerMap.put("reportDate", (n) -> { this.setReportDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PaymentReportWithRelationsStatus::forValue)); });
        deserializerMap.put("totalAmount", (n) -> { this.setTotalAmount(n.getDoubleValue()); });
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the mollieSettlement property value. The mollieSettlement property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMollieSettlement() {
        return this.mollieSettlement;
    }
    /**
     * Gets the mollieSettlementId property value. The mollieSettlementId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMollieSettlementId() {
        return this.mollieSettlementId;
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
     * Gets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @return a {@link java.util.List<PrintQueueJob>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PrintQueueJob> getPrintQueueJobs() {
        return this.printQueueJobs;
    }
    /**
     * Gets the reportDate property value. The reportDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getReportDate() {
        return this.reportDate;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PaymentReportWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public PaymentReportWithRelationsStatus getStatus() {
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
        writer.writeCollectionOfObjectValues("bankAccountTransactions", this.getBankAccountTransactions());
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeObjectValue("mollieSettlement", eu.tillor.sdk.internal.Json.toNode(this.getMollieSettlement()));
        writer.writeStringValue("mollieSettlementId", this.getMollieSettlementId());
        writer.writeDoubleValue("paymentCount", this.getPaymentCount());
        writer.writeCollectionOfObjectValues("payments", this.getPayments());
        writer.writeCollectionOfObjectValues("printQueueJobs", this.getPrintQueueJobs());
        writer.writeOffsetDateTimeValue("reportDate", this.getReportDate());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeDoubleValue("totalAmount", this.getTotalAmount());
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
     * Sets the bankAccountTransactions property value. Only in the response when the request has `include=bankAccountTransactions`.
     * @param value Value to set for the bankAccountTransactions property.
     */
    public void setBankAccountTransactions(@jakarta.annotation.Nullable final java.util.List<BankAccountTransaction> value) {
        this.bankAccountTransactions = value;
    }
    /**
     * Sets the comments property value. Only in the response when the request has `include=comments`.
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.comments = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final String value) {
        this.displayId = value;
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
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the mollieSettlement property value. The mollieSettlement property
     * @param value Value to set for the mollieSettlement property.
     */
    public void setMollieSettlement(@jakarta.annotation.Nullable final Object value) {
        this.mollieSettlement = value;
    }
    /**
     * Sets the mollieSettlementId property value. The mollieSettlementId property
     * @param value Value to set for the mollieSettlementId property.
     */
    public void setMollieSettlementId(@jakarta.annotation.Nullable final String value) {
        this.mollieSettlementId = value;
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
     * Sets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @param value Value to set for the printQueueJobs property.
     */
    public void setPrintQueueJobs(@jakarta.annotation.Nullable final java.util.List<PrintQueueJob> value) {
        this.printQueueJobs = value;
    }
    /**
     * Sets the reportDate property value. The reportDate property
     * @param value Value to set for the reportDate property.
     */
    public void setReportDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.reportDate = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PaymentReportWithRelationsStatus value) {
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
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
