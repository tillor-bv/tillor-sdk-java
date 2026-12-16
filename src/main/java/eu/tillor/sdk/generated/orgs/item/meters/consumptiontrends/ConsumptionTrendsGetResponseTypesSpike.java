package eu.tillor.sdk.generated.orgs.item.meters.consumptiontrends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConsumptionTrendsGetResponseTypesSpike implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The isElevated property
     */
    private Boolean isElevated;
    /**
     * The ratio property
     */
    private Double ratio;
    /**
     * Instantiates a new {@link ConsumptionTrendsGetResponseTypesSpike} and sets the default values.
     */
    public ConsumptionTrendsGetResponseTypesSpike() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConsumptionTrendsGetResponseTypesSpike}
     */
    @jakarta.annotation.Nonnull
    public static ConsumptionTrendsGetResponseTypesSpike createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConsumptionTrendsGetResponseTypesSpike();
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
        deserializerMap.put("isElevated", (n) -> { this.setIsElevated(n.getBooleanValue()); });
        deserializerMap.put("ratio", (n) -> { this.setRatio(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the isElevated property value. The isElevated property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsElevated() {
        return this.isElevated;
    }
    /**
     * Gets the ratio property value. The ratio property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRatio() {
        return this.ratio;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("isElevated", this.getIsElevated());
        writer.writeDoubleValue("ratio", this.getRatio());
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
     * Sets the isElevated property value. The isElevated property
     * @param value Value to set for the isElevated property.
     */
    public void setIsElevated(@jakarta.annotation.Nullable final Boolean value) {
        this.isElevated = value;
    }
    /**
     * Sets the ratio property value. The ratio property
     * @param value Value to set for the ratio property.
     */
    public void setRatio(@jakarta.annotation.Nullable final Double value) {
        this.ratio = value;
    }
}
