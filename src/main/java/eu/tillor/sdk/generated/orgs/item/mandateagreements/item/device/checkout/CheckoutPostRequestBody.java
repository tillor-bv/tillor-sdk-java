package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device.checkout;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CheckoutPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The consent property
     */
    private Boolean consent;
    /**
     * The method property
     */
    private CheckoutPostRequestBodyMethod method;
    /**
     * The signature property
     */
    private String signature;
    /**
     * The useForUtilityBills property
     */
    private Boolean useForUtilityBills;
    /**
     * Instantiates a new {@link CheckoutPostRequestBody} and sets the default values.
     */
    public CheckoutPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CheckoutPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static CheckoutPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CheckoutPostRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("consent", (n) -> { this.setConsent(n.getBooleanValue()); });
        deserializerMap.put("method", (n) -> { this.setMethod(n.getEnumValue(CheckoutPostRequestBodyMethod::forValue)); });
        deserializerMap.put("signature", (n) -> { this.setSignature(n.getStringValue()); });
        deserializerMap.put("useForUtilityBills", (n) -> { this.setUseForUtilityBills(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the method property value. The method property
     * @return a {@link CheckoutPostRequestBodyMethod}
     */
    @jakarta.annotation.Nullable
    public CheckoutPostRequestBodyMethod getMethod() {
        return this.method;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("consent", this.getConsent());
        writer.writeEnumValue("method", this.getMethod());
        writer.writeStringValue("signature", this.getSignature());
        writer.writeBooleanValue("useForUtilityBills", this.getUseForUtilityBills());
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
     * Sets the method property value. The method property
     * @param value Value to set for the method property.
     */
    public void setMethod(@jakarta.annotation.Nullable final CheckoutPostRequestBodyMethod value) {
        this.method = value;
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
}
