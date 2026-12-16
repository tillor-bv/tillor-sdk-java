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
public class SignatureRequestSigner implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The codeSentAt property
     */
    private OffsetDateTime codeSentAt;
    /**
     * The consentText property
     */
    private String consentText;
    /**
     * The contactId property
     */
    private String contactId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The declinedAt property
     */
    private OffsetDateTime declinedAt;
    /**
     * The declineReason property
     */
    private String declineReason;
    /**
     * The email property
     */
    private String email;
    /**
     * The firstViewedAt property
     */
    private OffsetDateTime firstViewedAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The initialsImage property
     */
    private String initialsImage;
    /**
     * The kind property
     */
    private SignatureRequestSignerKind kind;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The name property
     */
    private String name;
    /**
     * The notifiedAt property
     */
    private OffsetDateTime notifiedAt;
    /**
     * The order property
     */
    private Double order;
    /**
     * The phone property
     */
    private String phone;
    /**
     * The remindedAt property
     */
    private OffsetDateTime remindedAt;
    /**
     * The reminderCount property
     */
    private Double reminderCount;
    /**
     * The requestId property
     */
    private String requestId;
    /**
     * The role property
     */
    private String role;
    /**
     * The signatureImage property
     */
    private String signatureImage;
    /**
     * The signatureMethod property
     */
    private SignatureRequestSignerSignatureMethod signatureMethod;
    /**
     * The signedAt property
     */
    private OffsetDateTime signedAt;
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
    private SignatureRequestSignerStatus status;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The userId property
     */
    private String userId;
    /**
     * The verificationCodeHash property
     */
    private String verificationCodeHash;
    /**
     * The verificationTarget property
     */
    private String verificationTarget;
    /**
     * The viewToken property
     */
    private String viewToken;
    /**
     * The viewTokenHash property
     */
    private String viewTokenHash;
    /**
     * Instantiates a new {@link SignatureRequestSigner} and sets the default values.
     */
    public SignatureRequestSigner() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SignatureRequestSigner}
     */
    @jakarta.annotation.Nonnull
    public static SignatureRequestSigner createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SignatureRequestSigner();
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
     * Gets the codeSentAt property value. The codeSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCodeSentAt() {
        return this.codeSentAt;
    }
    /**
     * Gets the consentText property value. The consentText property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConsentText() {
        return this.consentText;
    }
    /**
     * Gets the contactId property value. The contactId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContactId() {
        return this.contactId;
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
     * Gets the declinedAt property value. The declinedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeclinedAt() {
        return this.declinedAt;
    }
    /**
     * Gets the declineReason property value. The declineReason property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeclineReason() {
        return this.declineReason;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(32);
        deserializerMap.put("codeSentAt", (n) -> { this.setCodeSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("consentText", (n) -> { this.setConsentText(n.getStringValue()); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("declineReason", (n) -> { this.setDeclineReason(n.getStringValue()); });
        deserializerMap.put("declinedAt", (n) -> { this.setDeclinedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("firstViewedAt", (n) -> { this.setFirstViewedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("initialsImage", (n) -> { this.setInitialsImage(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(SignatureRequestSignerKind::forValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("notifiedAt", (n) -> { this.setNotifiedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("order", (n) -> { this.setOrder(n.getDoubleValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("remindedAt", (n) -> { this.setRemindedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("reminderCount", (n) -> { this.setReminderCount(n.getDoubleValue()); });
        deserializerMap.put("requestId", (n) -> { this.setRequestId(n.getStringValue()); });
        deserializerMap.put("role", (n) -> { this.setRole(n.getStringValue()); });
        deserializerMap.put("signatureImage", (n) -> { this.setSignatureImage(n.getStringValue()); });
        deserializerMap.put("signatureMethod", (n) -> { this.setSignatureMethod(n.getEnumValue(SignatureRequestSignerSignatureMethod::forValue)); });
        deserializerMap.put("signedAt", (n) -> { this.setSignedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("signerIp", (n) -> { this.setSignerIp(n.getStringValue()); });
        deserializerMap.put("signerUserAgent", (n) -> { this.setSignerUserAgent(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(SignatureRequestSignerStatus::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getStringValue()); });
        deserializerMap.put("verificationCodeHash", (n) -> { this.setVerificationCodeHash(n.getStringValue()); });
        deserializerMap.put("verificationTarget", (n) -> { this.setVerificationTarget(n.getStringValue()); });
        deserializerMap.put("viewToken", (n) -> { this.setViewToken(n.getStringValue()); });
        deserializerMap.put("viewTokenHash", (n) -> { this.setViewTokenHash(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstViewedAt property value. The firstViewedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFirstViewedAt() {
        return this.firstViewedAt;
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
     * Gets the initialsImage property value. The initialsImage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInitialsImage() {
        return this.initialsImage;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link SignatureRequestSignerKind}
     */
    @jakarta.annotation.Nullable
    public SignatureRequestSignerKind getKind() {
        return this.kind;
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the notifiedAt property value. The notifiedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getNotifiedAt() {
        return this.notifiedAt;
    }
    /**
     * Gets the order property value. The order property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOrder() {
        return this.order;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the remindedAt property value. The remindedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRemindedAt() {
        return this.remindedAt;
    }
    /**
     * Gets the reminderCount property value. The reminderCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getReminderCount() {
        return this.reminderCount;
    }
    /**
     * Gets the requestId property value. The requestId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestId() {
        return this.requestId;
    }
    /**
     * Gets the role property value. The role property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRole() {
        return this.role;
    }
    /**
     * Gets the signatureImage property value. The signatureImage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignatureImage() {
        return this.signatureImage;
    }
    /**
     * Gets the signatureMethod property value. The signatureMethod property
     * @return a {@link SignatureRequestSignerSignatureMethod}
     */
    @jakarta.annotation.Nullable
    public SignatureRequestSignerSignatureMethod getSignatureMethod() {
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
     * @return a {@link SignatureRequestSignerStatus}
     */
    @jakarta.annotation.Nullable
    public SignatureRequestSignerStatus getStatus() {
        return this.status;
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
     * Gets the userId property value. The userId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserId() {
        return this.userId;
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
     * Gets the viewToken property value. The viewToken property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getViewToken() {
        return this.viewToken;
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
        writer.writeOffsetDateTimeValue("codeSentAt", this.getCodeSentAt());
        writer.writeStringValue("consentText", this.getConsentText());
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("declinedAt", this.getDeclinedAt());
        writer.writeStringValue("declineReason", this.getDeclineReason());
        writer.writeStringValue("email", this.getEmail());
        writer.writeOffsetDateTimeValue("firstViewedAt", this.getFirstViewedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("initialsImage", this.getInitialsImage());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeStringValue("name", this.getName());
        writer.writeOffsetDateTimeValue("notifiedAt", this.getNotifiedAt());
        writer.writeDoubleValue("order", this.getOrder());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeOffsetDateTimeValue("remindedAt", this.getRemindedAt());
        writer.writeDoubleValue("reminderCount", this.getReminderCount());
        writer.writeStringValue("requestId", this.getRequestId());
        writer.writeStringValue("role", this.getRole());
        writer.writeStringValue("signatureImage", this.getSignatureImage());
        writer.writeEnumValue("signatureMethod", this.getSignatureMethod());
        writer.writeOffsetDateTimeValue("signedAt", this.getSignedAt());
        writer.writeStringValue("signerIp", this.getSignerIp());
        writer.writeStringValue("signerUserAgent", this.getSignerUserAgent());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("userId", this.getUserId());
        writer.writeStringValue("verificationCodeHash", this.getVerificationCodeHash());
        writer.writeStringValue("verificationTarget", this.getVerificationTarget());
        writer.writeStringValue("viewToken", this.getViewToken());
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
     * Sets the codeSentAt property value. The codeSentAt property
     * @param value Value to set for the codeSentAt property.
     */
    public void setCodeSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.codeSentAt = value;
    }
    /**
     * Sets the consentText property value. The consentText property
     * @param value Value to set for the consentText property.
     */
    public void setConsentText(@jakarta.annotation.Nullable final String value) {
        this.consentText = value;
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final String value) {
        this.contactId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the declinedAt property value. The declinedAt property
     * @param value Value to set for the declinedAt property.
     */
    public void setDeclinedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.declinedAt = value;
    }
    /**
     * Sets the declineReason property value. The declineReason property
     * @param value Value to set for the declineReason property.
     */
    public void setDeclineReason(@jakarta.annotation.Nullable final String value) {
        this.declineReason = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the firstViewedAt property value. The firstViewedAt property
     * @param value Value to set for the firstViewedAt property.
     */
    public void setFirstViewedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.firstViewedAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the initialsImage property value. The initialsImage property
     * @param value Value to set for the initialsImage property.
     */
    public void setInitialsImage(@jakarta.annotation.Nullable final String value) {
        this.initialsImage = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final SignatureRequestSignerKind value) {
        this.kind = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the notifiedAt property value. The notifiedAt property
     * @param value Value to set for the notifiedAt property.
     */
    public void setNotifiedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.notifiedAt = value;
    }
    /**
     * Sets the order property value. The order property
     * @param value Value to set for the order property.
     */
    public void setOrder(@jakarta.annotation.Nullable final Double value) {
        this.order = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the remindedAt property value. The remindedAt property
     * @param value Value to set for the remindedAt property.
     */
    public void setRemindedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.remindedAt = value;
    }
    /**
     * Sets the reminderCount property value. The reminderCount property
     * @param value Value to set for the reminderCount property.
     */
    public void setReminderCount(@jakarta.annotation.Nullable final Double value) {
        this.reminderCount = value;
    }
    /**
     * Sets the requestId property value. The requestId property
     * @param value Value to set for the requestId property.
     */
    public void setRequestId(@jakarta.annotation.Nullable final String value) {
        this.requestId = value;
    }
    /**
     * Sets the role property value. The role property
     * @param value Value to set for the role property.
     */
    public void setRole(@jakarta.annotation.Nullable final String value) {
        this.role = value;
    }
    /**
     * Sets the signatureImage property value. The signatureImage property
     * @param value Value to set for the signatureImage property.
     */
    public void setSignatureImage(@jakarta.annotation.Nullable final String value) {
        this.signatureImage = value;
    }
    /**
     * Sets the signatureMethod property value. The signatureMethod property
     * @param value Value to set for the signatureMethod property.
     */
    public void setSignatureMethod(@jakarta.annotation.Nullable final SignatureRequestSignerSignatureMethod value) {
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
    public void setStatus(@jakarta.annotation.Nullable final SignatureRequestSignerStatus value) {
        this.status = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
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
     * Sets the viewToken property value. The viewToken property
     * @param value Value to set for the viewToken property.
     */
    public void setViewToken(@jakarta.annotation.Nullable final String value) {
        this.viewToken = value;
    }
    /**
     * Sets the viewTokenHash property value. The viewTokenHash property
     * @param value Value to set for the viewTokenHash property.
     */
    public void setViewTokenHash(@jakarta.annotation.Nullable final String value) {
        this.viewTokenHash = value;
    }
}
