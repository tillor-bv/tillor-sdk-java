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
public class PrintQueueJobWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessMethod`.
     */
    private PrintQueueJobWithRelationsAccessMethod accessMethod;
    /**
     * The accessMethodId property
     */
    private String accessMethodId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The attemptCount property
     */
    private Double attemptCount;
    /**
     * The claimedAt property
     */
    private OffsetDateTime claimedAt;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The dispatchRevision property
     */
    private Double dispatchRevision;
    /**
     * Only in the response when the request has `include=document`.
     */
    private PrintQueueJobWithRelationsDocument document;
    /**
     * The documentId property
     */
    private String documentId;
    /**
     * The finishedAt property
     */
    private OffsetDateTime finishedAt;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=identityDocumentScan`.
     */
    private PrintQueueJobWithRelationsIdentityDocumentScan identityDocumentScan;
    /**
     * The identityDocumentScanId property
     */
    private String identityDocumentScanId;
    /**
     * Only in the response when the request has `include=invoice`.
     */
    private PrintQueueJobWithRelationsInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The lastError property
     */
    private String lastError;
    /**
     * The outcomeUncertain property
     */
    private Boolean outcomeUncertain;
    /**
     * Only in the response when the request has `include=paymentReport`.
     */
    private PrintQueueJobWithRelationsPaymentReport paymentReport;
    /**
     * The paymentReportId property
     */
    private String paymentReportId;
    /**
     * The pdfUrl property
     */
    private String pdfUrl;
    /**
     * The referenceId property
     */
    private String referenceId;
    /**
     * The scheduledAt property
     */
    private OffsetDateTime scheduledAt;
    /**
     * The status property
     */
    private PrintQueueJobWithRelationsStatus status;
    /**
     * Only in the response when the request has `include=task`.
     */
    private PrintQueueJobWithRelationsTask task;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * The type property
     */
    private PrintQueueJobWithRelationsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link PrintQueueJobWithRelations} and sets the default values.
     */
    public PrintQueueJobWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PrintQueueJobWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static PrintQueueJobWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PrintQueueJobWithRelations();
    }
    /**
     * Gets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @return a {@link PrintQueueJobWithRelationsAccessMethod}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsAccessMethod getAccessMethod() {
        return this.accessMethod;
    }
    /**
     * Gets the accessMethodId property value. The accessMethodId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccessMethodId() {
        return this.accessMethodId;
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
     * Gets the attemptCount property value. The attemptCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAttemptCount() {
        return this.attemptCount;
    }
    /**
     * Gets the claimedAt property value. The claimedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getClaimedAt() {
        return this.claimedAt;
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
     * Gets the dispatchRevision property value. The dispatchRevision property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDispatchRevision() {
        return this.dispatchRevision;
    }
    /**
     * Gets the document property value. Only in the response when the request has `include=document`.
     * @return a {@link PrintQueueJobWithRelationsDocument}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsDocument getDocument() {
        return this.document;
    }
    /**
     * Gets the documentId property value. The documentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDocumentId() {
        return this.documentId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(26);
        deserializerMap.put("accessMethod", (n) -> { this.setAccessMethod(n.getObjectValue(PrintQueueJobWithRelationsAccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("accessMethodId", (n) -> { this.setAccessMethodId(n.getStringValue()); });
        deserializerMap.put("attemptCount", (n) -> { this.setAttemptCount(n.getDoubleValue()); });
        deserializerMap.put("claimedAt", (n) -> { this.setClaimedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("dispatchRevision", (n) -> { this.setDispatchRevision(n.getDoubleValue()); });
        deserializerMap.put("document", (n) -> { this.setDocument(n.getObjectValue(PrintQueueJobWithRelationsDocument::createFromDiscriminatorValue)); });
        deserializerMap.put("documentId", (n) -> { this.setDocumentId(n.getStringValue()); });
        deserializerMap.put("finishedAt", (n) -> { this.setFinishedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("identityDocumentScan", (n) -> { this.setIdentityDocumentScan(n.getObjectValue(PrintQueueJobWithRelationsIdentityDocumentScan::createFromDiscriminatorValue)); });
        deserializerMap.put("identityDocumentScanId", (n) -> { this.setIdentityDocumentScanId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(PrintQueueJobWithRelationsInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("lastError", (n) -> { this.setLastError(n.getStringValue()); });
        deserializerMap.put("outcomeUncertain", (n) -> { this.setOutcomeUncertain(n.getBooleanValue()); });
        deserializerMap.put("paymentReport", (n) -> { this.setPaymentReport(n.getObjectValue(PrintQueueJobWithRelationsPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentReportId", (n) -> { this.setPaymentReportId(n.getStringValue()); });
        deserializerMap.put("pdfUrl", (n) -> { this.setPdfUrl(n.getStringValue()); });
        deserializerMap.put("referenceId", (n) -> { this.setReferenceId(n.getStringValue()); });
        deserializerMap.put("scheduledAt", (n) -> { this.setScheduledAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(PrintQueueJobWithRelationsStatus::forValue)); });
        deserializerMap.put("task", (n) -> { this.setTask(n.getObjectValue(PrintQueueJobWithRelationsTask::createFromDiscriminatorValue)); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(PrintQueueJobWithRelationsType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the finishedAt property value. The finishedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFinishedAt() {
        return this.finishedAt;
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
     * Gets the identityDocumentScan property value. Only in the response when the request has `include=identityDocumentScan`.
     * @return a {@link PrintQueueJobWithRelationsIdentityDocumentScan}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsIdentityDocumentScan getIdentityDocumentScan() {
        return this.identityDocumentScan;
    }
    /**
     * Gets the identityDocumentScanId property value. The identityDocumentScanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIdentityDocumentScanId() {
        return this.identityDocumentScanId;
    }
    /**
     * Gets the invoice property value. Only in the response when the request has `include=invoice`.
     * @return a {@link PrintQueueJobWithRelationsInvoice}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsInvoice getInvoice() {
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
     * Gets the lastError property value. The lastError property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastError() {
        return this.lastError;
    }
    /**
     * Gets the outcomeUncertain property value. The outcomeUncertain property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getOutcomeUncertain() {
        return this.outcomeUncertain;
    }
    /**
     * Gets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @return a {@link PrintQueueJobWithRelationsPaymentReport}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsPaymentReport getPaymentReport() {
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
     * Gets the pdfUrl property value. The pdfUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPdfUrl() {
        return this.pdfUrl;
    }
    /**
     * Gets the referenceId property value. The referenceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReferenceId() {
        return this.referenceId;
    }
    /**
     * Gets the scheduledAt property value. The scheduledAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getScheduledAt() {
        return this.scheduledAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link PrintQueueJobWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the task property value. Only in the response when the request has `include=task`.
     * @return a {@link PrintQueueJobWithRelationsTask}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsTask getTask() {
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
     * Gets the type property value. The type property
     * @return a {@link PrintQueueJobWithRelationsType}
     */
    @jakarta.annotation.Nullable
    public PrintQueueJobWithRelationsType getType() {
        return this.type;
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
        writer.writeObjectValue("accessMethod", this.getAccessMethod());
        writer.writeStringValue("accessMethodId", this.getAccessMethodId());
        writer.writeDoubleValue("attemptCount", this.getAttemptCount());
        writer.writeOffsetDateTimeValue("claimedAt", this.getClaimedAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeDoubleValue("dispatchRevision", this.getDispatchRevision());
        writer.writeObjectValue("document", this.getDocument());
        writer.writeStringValue("documentId", this.getDocumentId());
        writer.writeOffsetDateTimeValue("finishedAt", this.getFinishedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("identityDocumentScan", this.getIdentityDocumentScan());
        writer.writeStringValue("identityDocumentScanId", this.getIdentityDocumentScanId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeStringValue("lastError", this.getLastError());
        writer.writeBooleanValue("outcomeUncertain", this.getOutcomeUncertain());
        writer.writeObjectValue("paymentReport", this.getPaymentReport());
        writer.writeStringValue("paymentReportId", this.getPaymentReportId());
        writer.writeStringValue("pdfUrl", this.getPdfUrl());
        writer.writeStringValue("referenceId", this.getReferenceId());
        writer.writeOffsetDateTimeValue("scheduledAt", this.getScheduledAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeObjectValue("task", this.getTask());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethod property value. Only in the response when the request has `include=accessMethod`.
     * @param value Value to set for the accessMethod property.
     */
    public void setAccessMethod(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsAccessMethod value) {
        this.accessMethod = value;
    }
    /**
     * Sets the accessMethodId property value. The accessMethodId property
     * @param value Value to set for the accessMethodId property.
     */
    public void setAccessMethodId(@jakarta.annotation.Nullable final String value) {
        this.accessMethodId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the attemptCount property value. The attemptCount property
     * @param value Value to set for the attemptCount property.
     */
    public void setAttemptCount(@jakarta.annotation.Nullable final Double value) {
        this.attemptCount = value;
    }
    /**
     * Sets the claimedAt property value. The claimedAt property
     * @param value Value to set for the claimedAt property.
     */
    public void setClaimedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.claimedAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the dispatchRevision property value. The dispatchRevision property
     * @param value Value to set for the dispatchRevision property.
     */
    public void setDispatchRevision(@jakarta.annotation.Nullable final Double value) {
        this.dispatchRevision = value;
    }
    /**
     * Sets the document property value. Only in the response when the request has `include=document`.
     * @param value Value to set for the document property.
     */
    public void setDocument(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsDocument value) {
        this.document = value;
    }
    /**
     * Sets the documentId property value. The documentId property
     * @param value Value to set for the documentId property.
     */
    public void setDocumentId(@jakarta.annotation.Nullable final String value) {
        this.documentId = value;
    }
    /**
     * Sets the finishedAt property value. The finishedAt property
     * @param value Value to set for the finishedAt property.
     */
    public void setFinishedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.finishedAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the identityDocumentScan property value. Only in the response when the request has `include=identityDocumentScan`.
     * @param value Value to set for the identityDocumentScan property.
     */
    public void setIdentityDocumentScan(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsIdentityDocumentScan value) {
        this.identityDocumentScan = value;
    }
    /**
     * Sets the identityDocumentScanId property value. The identityDocumentScanId property
     * @param value Value to set for the identityDocumentScanId property.
     */
    public void setIdentityDocumentScanId(@jakarta.annotation.Nullable final String value) {
        this.identityDocumentScanId = value;
    }
    /**
     * Sets the invoice property value. Only in the response when the request has `include=invoice`.
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsInvoice value) {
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
     * Sets the lastError property value. The lastError property
     * @param value Value to set for the lastError property.
     */
    public void setLastError(@jakarta.annotation.Nullable final String value) {
        this.lastError = value;
    }
    /**
     * Sets the outcomeUncertain property value. The outcomeUncertain property
     * @param value Value to set for the outcomeUncertain property.
     */
    public void setOutcomeUncertain(@jakarta.annotation.Nullable final Boolean value) {
        this.outcomeUncertain = value;
    }
    /**
     * Sets the paymentReport property value. Only in the response when the request has `include=paymentReport`.
     * @param value Value to set for the paymentReport property.
     */
    public void setPaymentReport(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsPaymentReport value) {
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
     * Sets the pdfUrl property value. The pdfUrl property
     * @param value Value to set for the pdfUrl property.
     */
    public void setPdfUrl(@jakarta.annotation.Nullable final String value) {
        this.pdfUrl = value;
    }
    /**
     * Sets the referenceId property value. The referenceId property
     * @param value Value to set for the referenceId property.
     */
    public void setReferenceId(@jakarta.annotation.Nullable final String value) {
        this.referenceId = value;
    }
    /**
     * Sets the scheduledAt property value. The scheduledAt property
     * @param value Value to set for the scheduledAt property.
     */
    public void setScheduledAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.scheduledAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the task property value. Only in the response when the request has `include=task`.
     * @param value Value to set for the task property.
     */
    public void setTask(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsTask value) {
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
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final PrintQueueJobWithRelationsType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
