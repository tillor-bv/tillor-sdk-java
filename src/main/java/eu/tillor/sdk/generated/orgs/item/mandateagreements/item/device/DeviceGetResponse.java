package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.OnlineCheckoutMethod;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeviceGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The agreement property
     */
    private DeviceGetResponseAgreement agreement;
    /**
     * The applePayAmount property
     */
    private Double applePayAmount;
    /**
     * The checkoutMethods property
     */
    private java.util.List<OnlineCheckoutMethod> checkoutMethods;
    /**
     * The creditor property
     */
    private DeviceGetResponseCreditor creditor;
    /**
     * The debtorAddress property
     */
    private DeviceGetResponseDebtorAddress debtorAddress;
    /**
     * The firstPaymentState property
     */
    private DeviceGetResponseFirstPaymentState firstPaymentState;
    /**
     * The maskedIban property
     */
    private String maskedIban;
    /**
     * The maskedVerificationTarget property
     */
    private String maskedVerificationTarget;
    /**
     * The organizationName property
     */
    private String organizationName;
    /**
     * The signedDocumentUrl property
     */
    private String signedDocumentUrl;
    /**
     * The verification property
     */
    private DeviceGetResponseVerification verification;
    /**
     * The verificationChannel property
     */
    private DeviceGetResponseVerificationChannel verificationChannel;
    /**
     * Instantiates a new {@link DeviceGetResponse} and sets the default values.
     */
    public DeviceGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeviceGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static DeviceGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeviceGetResponse();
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
     * Gets the agreement property value. The agreement property
     * @return a {@link DeviceGetResponseAgreement}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseAgreement getAgreement() {
        return this.agreement;
    }
    /**
     * Gets the applePayAmount property value. The applePayAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getApplePayAmount() {
        return this.applePayAmount;
    }
    /**
     * Gets the checkoutMethods property value. The checkoutMethods property
     * @return a {@link java.util.List<OnlineCheckoutMethod>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OnlineCheckoutMethod> getCheckoutMethods() {
        return this.checkoutMethods;
    }
    /**
     * Gets the creditor property value. The creditor property
     * @return a {@link DeviceGetResponseCreditor}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseCreditor getCreditor() {
        return this.creditor;
    }
    /**
     * Gets the debtorAddress property value. The debtorAddress property
     * @return a {@link DeviceGetResponseDebtorAddress}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseDebtorAddress getDebtorAddress() {
        return this.debtorAddress;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("agreement", (n) -> { this.setAgreement(n.getObjectValue(DeviceGetResponseAgreement::createFromDiscriminatorValue)); });
        deserializerMap.put("applePayAmount", (n) -> { this.setApplePayAmount(n.getDoubleValue()); });
        deserializerMap.put("checkoutMethods", (n) -> { this.setCheckoutMethods(n.getCollectionOfObjectValues(OnlineCheckoutMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("creditor", (n) -> { this.setCreditor(n.getObjectValue(DeviceGetResponseCreditor::createFromDiscriminatorValue)); });
        deserializerMap.put("debtorAddress", (n) -> { this.setDebtorAddress(n.getObjectValue(DeviceGetResponseDebtorAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("firstPaymentState", (n) -> { this.setFirstPaymentState(n.getEnumValue(DeviceGetResponseFirstPaymentState::forValue)); });
        deserializerMap.put("maskedIban", (n) -> { this.setMaskedIban(n.getStringValue()); });
        deserializerMap.put("maskedVerificationTarget", (n) -> { this.setMaskedVerificationTarget(n.getStringValue()); });
        deserializerMap.put("organizationName", (n) -> { this.setOrganizationName(n.getStringValue()); });
        deserializerMap.put("signedDocumentUrl", (n) -> { this.setSignedDocumentUrl(n.getStringValue()); });
        deserializerMap.put("verification", (n) -> { this.setVerification(n.getObjectValue(DeviceGetResponseVerification::createFromDiscriminatorValue)); });
        deserializerMap.put("verificationChannel", (n) -> { this.setVerificationChannel(n.getEnumValue(DeviceGetResponseVerificationChannel::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the firstPaymentState property value. The firstPaymentState property
     * @return a {@link DeviceGetResponseFirstPaymentState}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseFirstPaymentState getFirstPaymentState() {
        return this.firstPaymentState;
    }
    /**
     * Gets the maskedIban property value. The maskedIban property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMaskedIban() {
        return this.maskedIban;
    }
    /**
     * Gets the maskedVerificationTarget property value. The maskedVerificationTarget property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMaskedVerificationTarget() {
        return this.maskedVerificationTarget;
    }
    /**
     * Gets the organizationName property value. The organizationName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationName() {
        return this.organizationName;
    }
    /**
     * Gets the signedDocumentUrl property value. The signedDocumentUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignedDocumentUrl() {
        return this.signedDocumentUrl;
    }
    /**
     * Gets the verification property value. The verification property
     * @return a {@link DeviceGetResponseVerification}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseVerification getVerification() {
        return this.verification;
    }
    /**
     * Gets the verificationChannel property value. The verificationChannel property
     * @return a {@link DeviceGetResponseVerificationChannel}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseVerificationChannel getVerificationChannel() {
        return this.verificationChannel;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("agreement", this.getAgreement());
        writer.writeDoubleValue("applePayAmount", this.getApplePayAmount());
        writer.writeCollectionOfObjectValues("checkoutMethods", this.getCheckoutMethods());
        writer.writeObjectValue("creditor", this.getCreditor());
        writer.writeObjectValue("debtorAddress", this.getDebtorAddress());
        writer.writeEnumValue("firstPaymentState", this.getFirstPaymentState());
        writer.writeStringValue("maskedIban", this.getMaskedIban());
        writer.writeStringValue("maskedVerificationTarget", this.getMaskedVerificationTarget());
        writer.writeStringValue("organizationName", this.getOrganizationName());
        writer.writeStringValue("signedDocumentUrl", this.getSignedDocumentUrl());
        writer.writeObjectValue("verification", this.getVerification());
        writer.writeEnumValue("verificationChannel", this.getVerificationChannel());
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
     * Sets the agreement property value. The agreement property
     * @param value Value to set for the agreement property.
     */
    public void setAgreement(@jakarta.annotation.Nullable final DeviceGetResponseAgreement value) {
        this.agreement = value;
    }
    /**
     * Sets the applePayAmount property value. The applePayAmount property
     * @param value Value to set for the applePayAmount property.
     */
    public void setApplePayAmount(@jakarta.annotation.Nullable final Double value) {
        this.applePayAmount = value;
    }
    /**
     * Sets the checkoutMethods property value. The checkoutMethods property
     * @param value Value to set for the checkoutMethods property.
     */
    public void setCheckoutMethods(@jakarta.annotation.Nullable final java.util.List<OnlineCheckoutMethod> value) {
        this.checkoutMethods = value;
    }
    /**
     * Sets the creditor property value. The creditor property
     * @param value Value to set for the creditor property.
     */
    public void setCreditor(@jakarta.annotation.Nullable final DeviceGetResponseCreditor value) {
        this.creditor = value;
    }
    /**
     * Sets the debtorAddress property value. The debtorAddress property
     * @param value Value to set for the debtorAddress property.
     */
    public void setDebtorAddress(@jakarta.annotation.Nullable final DeviceGetResponseDebtorAddress value) {
        this.debtorAddress = value;
    }
    /**
     * Sets the firstPaymentState property value. The firstPaymentState property
     * @param value Value to set for the firstPaymentState property.
     */
    public void setFirstPaymentState(@jakarta.annotation.Nullable final DeviceGetResponseFirstPaymentState value) {
        this.firstPaymentState = value;
    }
    /**
     * Sets the maskedIban property value. The maskedIban property
     * @param value Value to set for the maskedIban property.
     */
    public void setMaskedIban(@jakarta.annotation.Nullable final String value) {
        this.maskedIban = value;
    }
    /**
     * Sets the maskedVerificationTarget property value. The maskedVerificationTarget property
     * @param value Value to set for the maskedVerificationTarget property.
     */
    public void setMaskedVerificationTarget(@jakarta.annotation.Nullable final String value) {
        this.maskedVerificationTarget = value;
    }
    /**
     * Sets the organizationName property value. The organizationName property
     * @param value Value to set for the organizationName property.
     */
    public void setOrganizationName(@jakarta.annotation.Nullable final String value) {
        this.organizationName = value;
    }
    /**
     * Sets the signedDocumentUrl property value. The signedDocumentUrl property
     * @param value Value to set for the signedDocumentUrl property.
     */
    public void setSignedDocumentUrl(@jakarta.annotation.Nullable final String value) {
        this.signedDocumentUrl = value;
    }
    /**
     * Sets the verification property value. The verification property
     * @param value Value to set for the verification property.
     */
    public void setVerification(@jakarta.annotation.Nullable final DeviceGetResponseVerification value) {
        this.verification = value;
    }
    /**
     * Sets the verificationChannel property value. The verificationChannel property
     * @param value Value to set for the verificationChannel property.
     */
    public void setVerificationChannel(@jakarta.annotation.Nullable final DeviceGetResponseVerificationChannel value) {
        this.verificationChannel = value;
    }
}
