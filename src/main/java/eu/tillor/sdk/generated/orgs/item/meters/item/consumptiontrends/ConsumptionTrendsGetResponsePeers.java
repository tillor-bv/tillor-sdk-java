package eu.tillor.sdk.generated.orgs.item.meters.item.consumptiontrends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConsumptionTrendsGetResponsePeers implements AdditionalDataHolder, Parsable {
    /**
     * The activeMeterCount property
     */
    private Double activeMeterCount;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The consumption property
     */
    private Double consumption;
    /**
     * The medianConsumption property
     */
    private Double medianConsumption;
    /**
     * The percentile property
     */
    private Double percentile;
    /**
     * Instantiates a new {@link ConsumptionTrendsGetResponsePeers} and sets the default values.
     */
    public ConsumptionTrendsGetResponsePeers() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConsumptionTrendsGetResponsePeers}
     */
    @jakarta.annotation.Nonnull
    public static ConsumptionTrendsGetResponsePeers createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConsumptionTrendsGetResponsePeers();
    }
    /**
     * Gets the activeMeterCount property value. The activeMeterCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getActiveMeterCount() {
        return this.activeMeterCount;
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
     * Gets the consumption property value. The consumption property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConsumption() {
        return this.consumption;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("activeMeterCount", (n) -> { this.setActiveMeterCount(n.getDoubleValue()); });
        deserializerMap.put("consumption", (n) -> { this.setConsumption(n.getDoubleValue()); });
        deserializerMap.put("medianConsumption", (n) -> { this.setMedianConsumption(n.getDoubleValue()); });
        deserializerMap.put("percentile", (n) -> { this.setPercentile(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the medianConsumption property value. The medianConsumption property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMedianConsumption() {
        return this.medianConsumption;
    }
    /**
     * Gets the percentile property value. The percentile property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPercentile() {
        return this.percentile;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("activeMeterCount", this.getActiveMeterCount());
        writer.writeDoubleValue("consumption", this.getConsumption());
        writer.writeDoubleValue("medianConsumption", this.getMedianConsumption());
        writer.writeDoubleValue("percentile", this.getPercentile());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the activeMeterCount property value. The activeMeterCount property
     * @param value Value to set for the activeMeterCount property.
     */
    public void setActiveMeterCount(@jakarta.annotation.Nullable final Double value) {
        this.activeMeterCount = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the consumption property value. The consumption property
     * @param value Value to set for the consumption property.
     */
    public void setConsumption(@jakarta.annotation.Nullable final Double value) {
        this.consumption = value;
    }
    /**
     * Sets the medianConsumption property value. The medianConsumption property
     * @param value Value to set for the medianConsumption property.
     */
    public void setMedianConsumption(@jakarta.annotation.Nullable final Double value) {
        this.medianConsumption = value;
    }
    /**
     * Sets the percentile property value. The percentile property
     * @param value Value to set for the percentile property.
     */
    public void setPercentile(@jakarta.annotation.Nullable final Double value) {
        this.percentile = value;
    }
}
