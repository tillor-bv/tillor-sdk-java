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
public class MandateAgreementWithCustomerAndMandateAndSignedDocument implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bic property
     */
    private String bic;
    /**
     * The codeSentAt property
     */
    private OffsetDateTime codeSentAt;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The creditorSnapshot property
     */
    private Object creditorSnapshot;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The debtorAddress property
     */
    private Object debtorAddress;
    /**
     * The debtorEmail property
     */
    private String debtorEmail;
    /**
     * The debtorName property
     */
    private String debtorName;
    /**
     * The debtorPhone property
     */
    private String debtorPhone;
    /**
     * The documentSha256 property
     */
    private String documentSha256;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The expiryDayReminderSentAt property
     */
    private OffsetDateTime expiryDayReminderSentAt;
    /**
     * The failureReason property
     */
    private String failureReason;
    /**
     * The halfwayReminderSentAt property
     */
    private OffsetDateTime halfwayReminderSentAt;
    /**
     * The iban property
     */
    private String iban;
    /**
     * The id property
     */
    private String id;
    /**
     * The locale property
     */
    private String locale;
    /**
     * Only in the response when the request has `include=mandate`.
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate mandate;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The reference property
     */
    private String reference;
    /**
     * The selectedMethod property
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod selectedMethod;
    /**
     * The setupPaymentId property
     */
    private String setupPaymentId;
    /**
     * The signatureMethod property
     */
    private String signatureMethod;
    /**
     * The signedAt property
     */
    private OffsetDateTime signedAt;
    /**
     * Only in the response when the request has `include=signedDocument`.
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocument signedDocument;
    /**
     * The signedDocumentId property
     */
    private String signedDocumentId;
    /**
     * The signedOnDeviceById property
     */
    private String signedOnDeviceById;
    /**
     * The signerIp property
     */
    private String signerIp;
    /**
     * The signerUserAgent property
     */
    private String signerUserAgent;
    /**
     * The status property
     */
    private MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus status;
    /**
     * The templateVersion property
     */
    private String templateVersion;
    /**
     * The twoDayReminderSentAt property
     */
    private OffsetDateTime twoDayReminderSentAt;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The useForUtilityBills property
     */
    private Boolean useForUtilityBills;
    /**
     * The verificationCodeHash property
     */
    private String verificationCodeHash;
    /**
     * The verificationTarget property
     */
    private String verificationTarget;
    /**
     * The viewTokenHash property
     */
    private String viewTokenHash;
    /**
     * Instantiates a new {@link MandateAgreementWithCustomerAndMandateAndSignedDocument} and sets the default values.
     */
    public MandateAgreementWithCustomerAndMandateAndSignedDocument() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocument}
     */
    @jakarta.annotation.Nonnull
    public static MandateAgreementWithCustomerAndMandateAndSignedDocument createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MandateAgreementWithCustomerAndMandateAndSignedDocument();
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
     * Gets the bic property value. The bic property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBic() {
        return this.bic;
    }
    /**
     * Gets the codeSentAt property value. The codeSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCodeSentAt() {
        return this.codeSentAt;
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
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the creditorSnapshot property value. The creditorSnapshot property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCreditorSnapshot() {
        return this.creditorSnapshot;
    }
    /**
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentCustomer}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentCustomer getCustomer() {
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
     * Gets the debtorAddress property value. The debtorAddress property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getDebtorAddress() {
        return this.debtorAddress;
    }
    /**
     * Gets the debtorEmail property value. The debtorEmail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDebtorEmail() {
        return this.debtorEmail;
    }
    /**
     * Gets the debtorName property value. The debtorName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDebtorName() {
        return this.debtorName;
    }
    /**
     * Gets the debtorPhone property value. The debtorPhone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDebtorPhone() {
        return this.debtorPhone;
    }
    /**
     * Gets the documentSha256 property value. The documentSha256 property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDocumentSha256() {
        return this.documentSha256;
    }
    /**
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * Gets the expiryDayReminderSentAt property value. The expiryDayReminderSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiryDayReminderSentAt() {
        return this.expiryDayReminderSentAt;
    }
    /**
     * Gets the failureReason property value. The failureReason property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFailureReason() {
        return this.failureReason;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(39);
        deserializerMap.put("bic", (n) -> { this.setBic(n.getStringValue()); });
        deserializerMap.put("codeSentAt", (n) -> { this.setCodeSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("creditorSnapshot", (n) -> { this.setCreditorSnapshot(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("debtorAddress", (n) -> { this.setDebtorAddress(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("debtorEmail", (n) -> { this.setDebtorEmail(n.getStringValue()); });
        deserializerMap.put("debtorName", (n) -> { this.setDebtorName(n.getStringValue()); });
        deserializerMap.put("debtorPhone", (n) -> { this.setDebtorPhone(n.getStringValue()); });
        deserializerMap.put("documentSha256", (n) -> { this.setDocumentSha256(n.getStringValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("expiryDayReminderSentAt", (n) -> { this.setExpiryDayReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("failureReason", (n) -> { this.setFailureReason(n.getStringValue()); });
        deserializerMap.put("halfwayReminderSentAt", (n) -> { this.setHalfwayReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("mandate", (n) -> { this.setMandate(n.getObjectValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate::createFromDiscriminatorValue)); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("reference", (n) -> { this.setReference(n.getStringValue()); });
        deserializerMap.put("selectedMethod", (n) -> { this.setSelectedMethod(n.getEnumValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod::forValue)); });
        deserializerMap.put("setupPaymentId", (n) -> { this.setSetupPaymentId(n.getStringValue()); });
        deserializerMap.put("signatureMethod", (n) -> { this.setSignatureMethod(n.getStringValue()); });
        deserializerMap.put("signedAt", (n) -> { this.setSignedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("signedDocument", (n) -> { this.setSignedDocument(n.getObjectValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocument::createFromDiscriminatorValue)); });
        deserializerMap.put("signedDocumentId", (n) -> { this.setSignedDocumentId(n.getStringValue()); });
        deserializerMap.put("signedOnDeviceById", (n) -> { this.setSignedOnDeviceById(n.getStringValue()); });
        deserializerMap.put("signerIp", (n) -> { this.setSignerIp(n.getStringValue()); });
        deserializerMap.put("signerUserAgent", (n) -> { this.setSignerUserAgent(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus::forValue)); });
        deserializerMap.put("templateVersion", (n) -> { this.setTemplateVersion(n.getStringValue()); });
        deserializerMap.put("twoDayReminderSentAt", (n) -> { this.setTwoDayReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("useForUtilityBills", (n) -> { this.setUseForUtilityBills(n.getBooleanValue()); });
        deserializerMap.put("verificationCodeHash", (n) -> { this.setVerificationCodeHash(n.getStringValue()); });
        deserializerMap.put("verificationTarget", (n) -> { this.setVerificationTarget(n.getStringValue()); });
        deserializerMap.put("viewTokenHash", (n) -> { this.setViewTokenHash(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the halfwayReminderSentAt property value. The halfwayReminderSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getHalfwayReminderSentAt() {
        return this.halfwayReminderSentAt;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIban() {
        return this.iban;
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
     * Gets the locale property value. The locale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocale() {
        return this.locale;
    }
    /**
     * Gets the mandate property value. Only in the response when the request has `include=mandate`.
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate getMandate() {
        return this.mandate;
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
     * Gets the reference property value. The reference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReference() {
        return this.reference;
    }
    /**
     * Gets the selectedMethod property value. The selectedMethod property
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod getSelectedMethod() {
        return this.selectedMethod;
    }
    /**
     * Gets the setupPaymentId property value. The setupPaymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSetupPaymentId() {
        return this.setupPaymentId;
    }
    /**
     * Gets the signatureMethod property value. The signatureMethod property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignatureMethod() {
        return this.signatureMethod;
    }
    /**
     * Gets the signedAt property value. The signedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSignedAt() {
        return this.signedAt;
    }
    /**
     * Gets the signedDocument property value. Only in the response when the request has `include=signedDocument`.
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocument}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocument getSignedDocument() {
        return this.signedDocument;
    }
    /**
     * Gets the signedDocumentId property value. The signedDocumentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignedDocumentId() {
        return this.signedDocumentId;
    }
    /**
     * Gets the signedOnDeviceById property value. The signedOnDeviceById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignedOnDeviceById() {
        return this.signedOnDeviceById;
    }
    /**
     * Gets the signerIp property value. The signerIp property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignerIp() {
        return this.signerIp;
    }
    /**
     * Gets the signerUserAgent property value. The signerUserAgent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignerUserAgent() {
        return this.signerUserAgent;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus}
     */
    @jakarta.annotation.Nullable
    public MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the templateVersion property value. The templateVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateVersion() {
        return this.templateVersion;
    }
    /**
     * Gets the twoDayReminderSentAt property value. The twoDayReminderSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTwoDayReminderSentAt() {
        return this.twoDayReminderSentAt;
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
     * Gets the useForUtilityBills property value. The useForUtilityBills property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getUseForUtilityBills() {
        return this.useForUtilityBills;
    }
    /**
     * Gets the verificationCodeHash property value. The verificationCodeHash property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVerificationCodeHash() {
        return this.verificationCodeHash;
    }
    /**
     * Gets the verificationTarget property value. The verificationTarget property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVerificationTarget() {
        return this.verificationTarget;
    }
    /**
     * Gets the viewTokenHash property value. The viewTokenHash property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getViewTokenHash() {
        return this.viewTokenHash;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("bic", this.getBic());
        writer.writeOffsetDateTimeValue("codeSentAt", this.getCodeSentAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeObjectValue("creditorSnapshot", eu.tillor.sdk.internal.Json.toNode(this.getCreditorSnapshot()));
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("debtorAddress", eu.tillor.sdk.internal.Json.toNode(this.getDebtorAddress()));
        writer.writeStringValue("debtorEmail", this.getDebtorEmail());
        writer.writeStringValue("debtorName", this.getDebtorName());
        writer.writeStringValue("debtorPhone", this.getDebtorPhone());
        writer.writeStringValue("documentSha256", this.getDocumentSha256());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeOffsetDateTimeValue("expiryDayReminderSentAt", this.getExpiryDayReminderSentAt());
        writer.writeStringValue("failureReason", this.getFailureReason());
        writer.writeOffsetDateTimeValue("halfwayReminderSentAt", this.getHalfwayReminderSentAt());
        writer.writeStringValue("iban", this.getIban());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeObjectValue("mandate", this.getMandate());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeStringValue("reference", this.getReference());
        writer.writeEnumValue("selectedMethod", this.getSelectedMethod());
        writer.writeStringValue("setupPaymentId", this.getSetupPaymentId());
        writer.writeStringValue("signatureMethod", this.getSignatureMethod());
        writer.writeOffsetDateTimeValue("signedAt", this.getSignedAt());
        writer.writeObjectValue("signedDocument", this.getSignedDocument());
        writer.writeStringValue("signedDocumentId", this.getSignedDocumentId());
        writer.writeStringValue("signedOnDeviceById", this.getSignedOnDeviceById());
        writer.writeStringValue("signerIp", this.getSignerIp());
        writer.writeStringValue("signerUserAgent", this.getSignerUserAgent());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("templateVersion", this.getTemplateVersion());
        writer.writeOffsetDateTimeValue("twoDayReminderSentAt", this.getTwoDayReminderSentAt());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeBooleanValue("useForUtilityBills", this.getUseForUtilityBills());
        writer.writeStringValue("verificationCodeHash", this.getVerificationCodeHash());
        writer.writeStringValue("verificationTarget", this.getVerificationTarget());
        writer.writeStringValue("viewTokenHash", this.getViewTokenHash());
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
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final String value) {
        this.bic = value;
    }
    /**
     * Sets the codeSentAt property value. The codeSentAt property
     * @param value Value to set for the codeSentAt property.
     */
    public void setCodeSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.codeSentAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the creditorSnapshot property value. The creditorSnapshot property
     * @param value Value to set for the creditorSnapshot property.
     */
    public void setCreditorSnapshot(@jakarta.annotation.Nullable final Object value) {
        this.creditorSnapshot = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentCustomer value) {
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
     * Sets the debtorAddress property value. The debtorAddress property
     * @param value Value to set for the debtorAddress property.
     */
    public void setDebtorAddress(@jakarta.annotation.Nullable final Object value) {
        this.debtorAddress = value;
    }
    /**
     * Sets the debtorEmail property value. The debtorEmail property
     * @param value Value to set for the debtorEmail property.
     */
    public void setDebtorEmail(@jakarta.annotation.Nullable final String value) {
        this.debtorEmail = value;
    }
    /**
     * Sets the debtorName property value. The debtorName property
     * @param value Value to set for the debtorName property.
     */
    public void setDebtorName(@jakarta.annotation.Nullable final String value) {
        this.debtorName = value;
    }
    /**
     * Sets the debtorPhone property value. The debtorPhone property
     * @param value Value to set for the debtorPhone property.
     */
    public void setDebtorPhone(@jakarta.annotation.Nullable final String value) {
        this.debtorPhone = value;
    }
    /**
     * Sets the documentSha256 property value. The documentSha256 property
     * @param value Value to set for the documentSha256 property.
     */
    public void setDocumentSha256(@jakarta.annotation.Nullable final String value) {
        this.documentSha256 = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the expiryDayReminderSentAt property value. The expiryDayReminderSentAt property
     * @param value Value to set for the expiryDayReminderSentAt property.
     */
    public void setExpiryDayReminderSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiryDayReminderSentAt = value;
    }
    /**
     * Sets the failureReason property value. The failureReason property
     * @param value Value to set for the failureReason property.
     */
    public void setFailureReason(@jakarta.annotation.Nullable final String value) {
        this.failureReason = value;
    }
    /**
     * Sets the halfwayReminderSentAt property value. The halfwayReminderSentAt property
     * @param value Value to set for the halfwayReminderSentAt property.
     */
    public void setHalfwayReminderSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.halfwayReminderSentAt = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final String value) {
        this.iban = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the mandate property value. Only in the response when the request has `include=mandate`.
     * @param value Value to set for the mandate property.
     */
    public void setMandate(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentMandate value) {
        this.mandate = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the reference property value. The reference property
     * @param value Value to set for the reference property.
     */
    public void setReference(@jakarta.annotation.Nullable final String value) {
        this.reference = value;
    }
    /**
     * Sets the selectedMethod property value. The selectedMethod property
     * @param value Value to set for the selectedMethod property.
     */
    public void setSelectedMethod(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod value) {
        this.selectedMethod = value;
    }
    /**
     * Sets the setupPaymentId property value. The setupPaymentId property
     * @param value Value to set for the setupPaymentId property.
     */
    public void setSetupPaymentId(@jakarta.annotation.Nullable final String value) {
        this.setupPaymentId = value;
    }
    /**
     * Sets the signatureMethod property value. The signatureMethod property
     * @param value Value to set for the signatureMethod property.
     */
    public void setSignatureMethod(@jakarta.annotation.Nullable final String value) {
        this.signatureMethod = value;
    }
    /**
     * Sets the signedAt property value. The signedAt property
     * @param value Value to set for the signedAt property.
     */
    public void setSignedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.signedAt = value;
    }
    /**
     * Sets the signedDocument property value. Only in the response when the request has `include=signedDocument`.
     * @param value Value to set for the signedDocument property.
     */
    public void setSignedDocument(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentSignedDocument value) {
        this.signedDocument = value;
    }
    /**
     * Sets the signedDocumentId property value. The signedDocumentId property
     * @param value Value to set for the signedDocumentId property.
     */
    public void setSignedDocumentId(@jakarta.annotation.Nullable final String value) {
        this.signedDocumentId = value;
    }
    /**
     * Sets the signedOnDeviceById property value. The signedOnDeviceById property
     * @param value Value to set for the signedOnDeviceById property.
     */
    public void setSignedOnDeviceById(@jakarta.annotation.Nullable final String value) {
        this.signedOnDeviceById = value;
    }
    /**
     * Sets the signerIp property value. The signerIp property
     * @param value Value to set for the signerIp property.
     */
    public void setSignerIp(@jakarta.annotation.Nullable final String value) {
        this.signerIp = value;
    }
    /**
     * Sets the signerUserAgent property value. The signerUserAgent property
     * @param value Value to set for the signerUserAgent property.
     */
    public void setSignerUserAgent(@jakarta.annotation.Nullable final String value) {
        this.signerUserAgent = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final MandateAgreementWithCustomerAndMandateAndSignedDocumentStatus value) {
        this.status = value;
    }
    /**
     * Sets the templateVersion property value. The templateVersion property
     * @param value Value to set for the templateVersion property.
     */
    public void setTemplateVersion(@jakarta.annotation.Nullable final String value) {
        this.templateVersion = value;
    }
    /**
     * Sets the twoDayReminderSentAt property value. The twoDayReminderSentAt property
     * @param value Value to set for the twoDayReminderSentAt property.
     */
    public void setTwoDayReminderSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.twoDayReminderSentAt = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the useForUtilityBills property value. The useForUtilityBills property
     * @param value Value to set for the useForUtilityBills property.
     */
    public void setUseForUtilityBills(@jakarta.annotation.Nullable final Boolean value) {
        this.useForUtilityBills = value;
    }
    /**
     * Sets the verificationCodeHash property value. The verificationCodeHash property
     * @param value Value to set for the verificationCodeHash property.
     */
    public void setVerificationCodeHash(@jakarta.annotation.Nullable final String value) {
        this.verificationCodeHash = value;
    }
    /**
     * Sets the verificationTarget property value. The verificationTarget property
     * @param value Value to set for the verificationTarget property.
     */
    public void setVerificationTarget(@jakarta.annotation.Nullable final String value) {
        this.verificationTarget = value;
    }
    /**
     * Sets the viewTokenHash property value. The viewTokenHash property
     * @param value Value to set for the viewTokenHash property.
     */
    public void setViewTokenHash(@jakarta.annotation.Nullable final String value) {
        this.viewTokenHash = value;
    }
}
