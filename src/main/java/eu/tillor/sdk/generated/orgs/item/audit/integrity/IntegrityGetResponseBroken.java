package eu.tillor.sdk.generated.orgs.item.audit.integrity;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IntegrityGetResponseBroken implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The reason property
     */
    private IntegrityGetResponseBrokenReason reason;
    /**
     * The sequence property
     */
    private Double sequence;
    /**
     * Instantiates a new {@link IntegrityGetResponseBroken} and sets the default values.
     */
    public IntegrityGetResponseBroken() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link IntegrityGetResponseBroken}
     */
    @jakarta.annotation.Nonnull
    public static IntegrityGetResponseBroken createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new IntegrityGetResponseBroken();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("reason", (n) -> { this.setReason(n.getEnumValue(IntegrityGetResponseBrokenReason::forValue)); });
        deserializerMap.put("sequence", (n) -> { this.setSequence(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the reason property value. The reason property
     * @return a {@link IntegrityGetResponseBrokenReason}
     */
    @jakarta.annotation.Nullable
    public IntegrityGetResponseBrokenReason getReason() {
        return this.reason;
    }
    /**
     * Gets the sequence property value. The sequence property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSequence() {
        return this.sequence;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("reason", this.getReason());
        writer.writeDoubleValue("sequence", this.getSequence());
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
     * Sets the reason property value. The reason property
     * @param value Value to set for the reason property.
     */
    public void setReason(@jakarta.annotation.Nullable final IntegrityGetResponseBrokenReason value) {
        this.reason = value;
    }
    /**
     * Sets the sequence property value. The sequence property
     * @param value Value to set for the sequence property.
     */
    public void setSequence(@jakarta.annotation.Nullable final Double value) {
        this.sequence = value;
    }
}
