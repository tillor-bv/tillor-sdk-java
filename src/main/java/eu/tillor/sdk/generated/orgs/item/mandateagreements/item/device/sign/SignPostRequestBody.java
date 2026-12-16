package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device.sign;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SignPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The consent property
     */
    private Boolean consent;
    /**
     * The iban property
     */
    private String iban;
    /**
     * The signature property
     */
    private String signature;
    /**
     * The useForUtilityBills property
     */
    private Boolean useForUtilityBills;
    /**
     * The verificationCode property
     */
    private String verificationCode;
    /**
     * Instantiates a new {@link SignPostRequestBody} and sets the default values.
     */
    public SignPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SignPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static SignPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SignPostRequestBody();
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
     * Gets the consent property value. The consent property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsent() {
        return this.consent;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("consent", (n) -> { this.setConsent(n.getBooleanValue()); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getStringValue()); });
        deserializerMap.put("signature", (n) -> { this.setSignature(n.getStringValue()); });
        deserializerMap.put("useForUtilityBills", (n) -> { this.setUseForUtilityBills(n.getBooleanValue()); });
        deserializerMap.put("verificationCode", (n) -> { this.setVerificationCode(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the signature property value. The signature property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignature() {
        return this.signature;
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
     * Gets the verificationCode property value. The verificationCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVerificationCode() {
        return this.verificationCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("consent", this.getConsent());
        writer.writeStringValue("iban", this.getIban());
        writer.writeStringValue("signature", this.getSignature());
        writer.writeBooleanValue("useForUtilityBills", this.getUseForUtilityBills());
        writer.writeStringValue("verificationCode", this.getVerificationCode());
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
     * Sets the consent property value. The consent property
     * @param value Value to set for the consent property.
     */
    public void setConsent(@jakarta.annotation.Nullable final Boolean value) {
        this.consent = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final String value) {
        this.iban = value;
    }
    /**
     * Sets the signature property value. The signature property
     * @param value Value to set for the signature property.
     */
    public void setSignature(@jakarta.annotation.Nullable final String value) {
        this.signature = value;
    }
    /**
     * Sets the useForUtilityBills property value. The useForUtilityBills property
     * @param value Value to set for the useForUtilityBills property.
     */
    public void setUseForUtilityBills(@jakarta.annotation.Nullable final Boolean value) {
        this.useForUtilityBills = value;
    }
    /**
     * Sets the verificationCode property value. The verificationCode property
     * @param value Value to set for the verificationCode property.
     */
    public void setVerificationCode(@jakarta.annotation.Nullable final String value) {
        this.verificationCode = value;
    }
}
