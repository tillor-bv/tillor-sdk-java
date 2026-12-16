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
public class BankAccountTransactionWithPaymentAndPaymentReportAndTasks implements AdditionalDataHolder, Parsable {
    /**
     * The accountId property
     */
    private String accountId;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The additionalInformation property
     */
    private String additionalInformation;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The bankTransactionCode property
     */
    private String bankTransactionCode;
    /**
     * The cardReference property
     */
    private String cardReference;
    /**
     * The cardReferenceType property
     */
    private String cardReferenceType;
    /**
     * The counterpartName property
     */
    private String counterpartName;
    /**
     * The counterpartReference property
     */
    private String counterpartReference;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The creditorId property
     */
    private String creditorId;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The description property
     */
    private String description;
    /**
     * The digest property
     */
    private String digest;
    /**
     * The endToEndId property
     */
    private String endToEndId;
    /**
     * The executionDate property
     */
    private OffsetDateTime executionDate;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The fee property
     */
    private Double fee;
    /**
     * The id property
     */
    private String id;
    /**
     * The internalReference property
     */
    private String internalReference;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * Only in the response when the request has `include=payment`.
     */
    private BankAccountTransactionWithPaymentAndPaymentReportAndTasksPayment payment;
    /**
     * The paymentId property
     */
    private String paymentId;
    /**
     * Only in the response when the request has `include=paymentReport`.
     */
    private BankAccountTransactionWithPaymentAndPaymentReportAndTasksPaymentReport paymentReport;
    /**
     * The paymentReportId property
     */
    private String paymentReportId;
    /**
     * The proprietaryBankTransactionCode property
     */
    private String proprietaryBankTransactionCode;
    /**
     * The purposeCode property
     */
    private String purposeCode;
    /**
     * The rawData property
     */
    private Object rawData;
    /**
     * The remittanceInformation property
     */
    private String remittanceInformation;
    /**
     * The remittanceInformationType property
     */
    private String remittanceInformationType;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The valueDate property
     */
    private OffsetDateTime valueDate;
    /**
     * Instantiates a new {@link BankAccountTransactionWithPaymentAndPaymentReportAndTasks} and sets the default values.
     */
    public BankAccountTransactionWithPaymentAndPaymentReportAndTasks() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BankAccountTransactionWithPaymentAndPaymentReportAndTasks}
     */
    @jakarta.annotation.Nonnull
    public static BankAccountTransactionWithPaymentAndPaymentReportAndTasks createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BankAccountTransactionWithPaymentAndPaymentReportAndTasks();
    }
    /**
     * Gets the accountId property value. The accountId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccountId() {
        return this.accountId;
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
     * Gets the additionalInformation property value. The additionalInformation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAdditionalInformation() {
        return this.additionalInformation;
    }
    /**
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * Gets the bankTransactionCode property value. The bankTransactionCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBankTransactionCode() {
        return this.bankTransactionCode;
    }
    /**
     * Gets the cardReference property value. The cardReference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCardReference() {
        return this.cardReference;
    }
    /**
     * Gets the cardReferenceType property value. The cardReferenceType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCardReferenceType() {
        return this.cardReferenceType;
    }
    /**
     * Gets the counterpartName property value. The counterpartName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCounterpartName() {
        return this.counterpartName;
    }
    /**
     * Gets the counterpartReference property value. The counterpartReference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCounterpartReference() {
        return this.counterpartReference;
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
     * Gets the creditorId property value. The creditorId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreditorId() {
        return this.creditorId;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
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
     * Gets the digest property value. The digest property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDigest() {
        return this.digest;
    }
    /**
     * Gets the endToEndId property value. The endToEndId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndToEndId() {
        return this.endToEndId;
    }
    /**
     * Gets the executionDate property value. The executionDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExecutionDate() {
        return this.executionDate;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * Gets the fee property value. The fee property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFee() {
        return this.fee;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(32);
        deserializerMap.put("accountId", (n) -> { this.setAccountId(n.getStringValue()); });
        deserializerMap.put("additionalInformation", (n) -> { this.setAdditionalInformation(n.getStringValue()); });
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("bankTransactionCode", (n) -> { this.setBankTransactionCode(n.getStringValue()); });
        deserializerMap.put("cardReference", (n) -> { this.setCardReference(n.getStringValue()); });
        deserializerMap.put("cardReferenceType", (n) -> { this.setCardReferenceType(n.getStringValue()); });
        deserializerMap.put("counterpartName", (n) -> { this.setCounterpartName(n.getStringValue()); });
        deserializerMap.put("counterpartReference", (n) -> { this.setCounterpartReference(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("creditorId", (n) -> { this.setCreditorId(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("digest", (n) -> { this.setDigest(n.getStringValue()); });
        deserializerMap.put("endToEndId", (n) -> { this.setEndToEndId(n.getStringValue()); });
        deserializerMap.put("executionDate", (n) -> { this.setExecutionDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("fee", (n) -> { this.setFee(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("internalReference", (n) -> { this.setInternalReference(n.getStringValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("payment", (n) -> { this.setPayment(n.getObjectValue(BankAccountTransactionWithPaymentAndPaymentReportAndTasksPayment::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentId", (n) -> { this.setPaymentId(n.getStringValue()); });
        deserializerMap.put("paymentReport", (n) -> { this.setPaymentReport(n.getObjectValue(BankAccountTransactionWithPaymentAndPaymentReportAndTasksPaymentReport::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentReportId", (n) -> { this.setPaymentReportId(n.getStringValue()); });
        deserializerMap.put("proprietaryBankTransactionCode", (n) -> { this.setProprietaryBankTransactionCode(n.getStringValue()); });
        deserializerMap.put("purposeCode", (n) -> { this.setPurposeCode(n.getStringValue()); });
        deserializerMap.put("rawData", (n) -> { this.setRawData(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("remittanceInformation", (n) -> { this.setRemittanceInformation(n.getStringValue()); });
        deserializerMap.put("remittanceInformationType", (n) -> { this.setRemittanceInformationType(n.getStringValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("valueDate", (n) -> { this.setValueDate(n.getOffsetDateTimeValue()); });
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
     * Gets the internalReference property value. The internalReference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInternalReference() {
        return this.internalReference;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMandateId() {
        return this.mandateId;
    }
    /**
     * Gets the payment property value. Only in the response when the request has `include=payment`.
     * @return a {@link BankAccountTransactionWithPaymentAndPaymentReportAndTasksPayment}
     */
    @jakarta.annotation.Nullable
    public BankAccountTransactionWithPaymentAndPaymentReportAndTasksPayment getPayment() {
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
     * @return a {@link BankAccountTransactionWithPaymentAndPaymentReportAndTasksPaymentReport}
     */
    @jakarta.annotation.Nullable
    public BankAccountTransactionWithPaymentAndPaymentReportAndTasksPaymentReport getPaymentReport() {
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
     * Gets the proprietaryBankTransactionCode property value. The proprietaryBankTransactionCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProprietaryBankTransactionCode() {
        return this.proprietaryBankTransactionCode;
    }
    /**
     * Gets the purposeCode property value. The purposeCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPurposeCode() {
        return this.purposeCode;
    }
    /**
     * Gets the rawData property value. The rawData property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getRawData() {
        return this.rawData;
    }
    /**
     * Gets the remittanceInformation property value. The remittanceInformation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRemittanceInformation() {
        return this.remittanceInformation;
    }
    /**
     * Gets the remittanceInformationType property value. The remittanceInformationType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRemittanceInformationType() {
        return this.remittanceInformationType;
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
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the valueDate property value. The valueDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getValueDate() {
        return this.valueDate;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("accountId", this.getAccountId());
        writer.writeStringValue("additionalInformation", this.getAdditionalInformation());
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeStringValue("bankTransactionCode", this.getBankTransactionCode());
        writer.writeStringValue("cardReference", this.getCardReference());
        writer.writeStringValue("cardReferenceType", this.getCardReferenceType());
        writer.writeStringValue("counterpartName", this.getCounterpartName());
        writer.writeStringValue("counterpartReference", this.getCounterpartReference());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("creditorId", this.getCreditorId());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("digest", this.getDigest());
        writer.writeStringValue("endToEndId", this.getEndToEndId());
        writer.writeOffsetDateTimeValue("executionDate", this.getExecutionDate());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeDoubleValue("fee", this.getFee());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("internalReference", this.getInternalReference());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeObjectValue("payment", this.getPayment());
        writer.writeStringValue("paymentId", this.getPaymentId());
        writer.writeObjectValue("paymentReport", this.getPaymentReport());
        writer.writeStringValue("paymentReportId", this.getPaymentReportId());
        writer.writeStringValue("proprietaryBankTransactionCode", this.getProprietaryBankTransactionCode());
        writer.writeStringValue("purposeCode", this.getPurposeCode());
        writer.writeObjectValue("rawData", eu.tillor.sdk.internal.Json.toNode(this.getRawData()));
        writer.writeStringValue("remittanceInformation", this.getRemittanceInformation());
        writer.writeStringValue("remittanceInformationType", this.getRemittanceInformationType());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeOffsetDateTimeValue("valueDate", this.getValueDate());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accountId property value. The accountId property
     * @param value Value to set for the accountId property.
     */
    public void setAccountId(@jakarta.annotation.Nullable final String value) {
        this.accountId = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the additionalInformation property value. The additionalInformation property
     * @param value Value to set for the additionalInformation property.
     */
    public void setAdditionalInformation(@jakarta.annotation.Nullable final String value) {
        this.additionalInformation = value;
    }
    /**
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the bankTransactionCode property value. The bankTransactionCode property
     * @param value Value to set for the bankTransactionCode property.
     */
    public void setBankTransactionCode(@jakarta.annotation.Nullable final String value) {
        this.bankTransactionCode = value;
    }
    /**
     * Sets the cardReference property value. The cardReference property
     * @param value Value to set for the cardReference property.
     */
    public void setCardReference(@jakarta.annotation.Nullable final String value) {
        this.cardReference = value;
    }
    /**
     * Sets the cardReferenceType property value. The cardReferenceType property
     * @param value Value to set for the cardReferenceType property.
     */
    public void setCardReferenceType(@jakarta.annotation.Nullable final String value) {
        this.cardReferenceType = value;
    }
    /**
     * Sets the counterpartName property value. The counterpartName property
     * @param value Value to set for the counterpartName property.
     */
    public void setCounterpartName(@jakarta.annotation.Nullable final String value) {
        this.counterpartName = value;
    }
    /**
     * Sets the counterpartReference property value. The counterpartReference property
     * @param value Value to set for the counterpartReference property.
     */
    public void setCounterpartReference(@jakarta.annotation.Nullable final String value) {
        this.counterpartReference = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the creditorId property value. The creditorId property
     * @param value Value to set for the creditorId property.
     */
    public void setCreditorId(@jakarta.annotation.Nullable final String value) {
        this.creditorId = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the digest property value. The digest property
     * @param value Value to set for the digest property.
     */
    public void setDigest(@jakarta.annotation.Nullable final String value) {
        this.digest = value;
    }
    /**
     * Sets the endToEndId property value. The endToEndId property
     * @param value Value to set for the endToEndId property.
     */
    public void setEndToEndId(@jakarta.annotation.Nullable final String value) {
        this.endToEndId = value;
    }
    /**
     * Sets the executionDate property value. The executionDate property
     * @param value Value to set for the executionDate property.
     */
    public void setExecutionDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.executionDate = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the fee property value. The fee property
     * @param value Value to set for the fee property.
     */
    public void setFee(@jakarta.annotation.Nullable final Double value) {
        this.fee = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the internalReference property value. The internalReference property
     * @param value Value to set for the internalReference property.
     */
    public void setInternalReference(@jakarta.annotation.Nullable final String value) {
        this.internalReference = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the payment property value. Only in the response when the request has `include=payment`.
     * @param value Value to set for the payment property.
     */
    public void setPayment(@jakarta.annotation.Nullable final BankAccountTransactionWithPaymentAndPaymentReportAndTasksPayment value) {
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
    public void setPaymentReport(@jakarta.annotation.Nullable final BankAccountTransactionWithPaymentAndPaymentReportAndTasksPaymentReport value) {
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
     * Sets the proprietaryBankTransactionCode property value. The proprietaryBankTransactionCode property
     * @param value Value to set for the proprietaryBankTransactionCode property.
     */
    public void setProprietaryBankTransactionCode(@jakarta.annotation.Nullable final String value) {
        this.proprietaryBankTransactionCode = value;
    }
    /**
     * Sets the purposeCode property value. The purposeCode property
     * @param value Value to set for the purposeCode property.
     */
    public void setPurposeCode(@jakarta.annotation.Nullable final String value) {
        this.purposeCode = value;
    }
    /**
     * Sets the rawData property value. The rawData property
     * @param value Value to set for the rawData property.
     */
    public void setRawData(@jakarta.annotation.Nullable final Object value) {
        this.rawData = value;
    }
    /**
     * Sets the remittanceInformation property value. The remittanceInformation property
     * @param value Value to set for the remittanceInformation property.
     */
    public void setRemittanceInformation(@jakarta.annotation.Nullable final String value) {
        this.remittanceInformation = value;
    }
    /**
     * Sets the remittanceInformationType property value. The remittanceInformationType property
     * @param value Value to set for the remittanceInformationType property.
     */
    public void setRemittanceInformationType(@jakarta.annotation.Nullable final String value) {
        this.remittanceInformationType = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the valueDate property value. The valueDate property
     * @param value Value to set for the valueDate property.
     */
    public void setValueDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.valueDate = value;
    }
}
