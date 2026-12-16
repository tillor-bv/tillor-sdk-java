package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetersPostRequestBodyMember4TillorEm300Metadata implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The offsetCubicMeters property
     */
    private Double offsetCubicMeters;
    /**
     * The pulsesPerCubicMeter property
     */
    private Double pulsesPerCubicMeter;
    /**
     * Instantiates a new {@link MetersPostRequestBodyMember4TillorEm300Metadata} and sets the default values.
     */
    public MetersPostRequestBodyMember4TillorEm300Metadata() {
        this.setAdditionalData(new HashMap<>());
        this.setOffsetCubicMeters(0d);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MetersPostRequestBodyMember4TillorEm300Metadata}
     */
    @jakarta.annotation.Nonnull
    public static MetersPostRequestBodyMember4TillorEm300Metadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MetersPostRequestBodyMember4TillorEm300Metadata();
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
        deserializerMap.put("offsetCubicMeters", (n) -> { this.setOffsetCubicMeters(n.getDoubleValue()); });
        deserializerMap.put("pulsesPerCubicMeter", (n) -> { this.setPulsesPerCubicMeter(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the offsetCubicMeters property value. The offsetCubicMeters property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOffsetCubicMeters() {
        return this.offsetCubicMeters;
    }
    /**
     * Gets the pulsesPerCubicMeter property value. The pulsesPerCubicMeter property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPulsesPerCubicMeter() {
        return this.pulsesPerCubicMeter;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("offsetCubicMeters", this.getOffsetCubicMeters());
        writer.writeDoubleValue("pulsesPerCubicMeter", this.getPulsesPerCubicMeter());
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
     * Sets the offsetCubicMeters property value. The offsetCubicMeters property
     * @param value Value to set for the offsetCubicMeters property.
     */
    public void setOffsetCubicMeters(@jakarta.annotation.Nullable final Double value) {
        this.offsetCubicMeters = value;
    }
    /**
     * Sets the pulsesPerCubicMeter property value. The pulsesPerCubicMeter property
     * @param value Value to set for the pulsesPerCubicMeter property.
     */
    public void setPulsesPerCubicMeter(@jakarta.annotation.Nullable final Double value) {
        this.pulsesPerCubicMeter = value;
    }
}
