package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeviceGetResponseVerification implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The codeExpiresAt property
     */
    private Double codeExpiresAt;
    /**
     * The cooldownExpiresAt property
     */
    private Double cooldownExpiresAt;
    /**
     * Instantiates a new {@link DeviceGetResponseVerification} and sets the default values.
     */
    public DeviceGetResponseVerification() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeviceGetResponseVerification}
     */
    @jakarta.annotation.Nonnull
    public static DeviceGetResponseVerification createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeviceGetResponseVerification();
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
     * Gets the codeExpiresAt property value. The codeExpiresAt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCodeExpiresAt() {
        return this.codeExpiresAt;
    }
    /**
     * Gets the cooldownExpiresAt property value. The cooldownExpiresAt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCooldownExpiresAt() {
        return this.cooldownExpiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("codeExpiresAt", (n) -> { this.setCodeExpiresAt(n.getDoubleValue()); });
        deserializerMap.put("cooldownExpiresAt", (n) -> { this.setCooldownExpiresAt(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("codeExpiresAt", this.getCodeExpiresAt());
        writer.writeDoubleValue("cooldownExpiresAt", this.getCooldownExpiresAt());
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
     * Sets the codeExpiresAt property value. The codeExpiresAt property
     * @param value Value to set for the codeExpiresAt property.
     */
    public void setCodeExpiresAt(@jakarta.annotation.Nullable final Double value) {
        this.codeExpiresAt = value;
    }
    /**
     * Sets the cooldownExpiresAt property value. The cooldownExpiresAt property
     * @param value Value to set for the cooldownExpiresAt property.
     */
    public void setCooldownExpiresAt(@jakarta.annotation.Nullable final Double value) {
        this.cooldownExpiresAt = value;
    }
}
