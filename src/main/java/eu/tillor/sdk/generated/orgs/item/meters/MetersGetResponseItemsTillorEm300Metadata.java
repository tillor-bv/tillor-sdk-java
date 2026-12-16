package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=tillorEm300Metadata`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetersGetResponseItemsTillorEm300Metadata implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The batteryLevel property
     */
    private Double batteryLevel;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The offsetCubicMeters property
     */
    private Double offsetCubicMeters;
    /**
     * The pulsesPerCubicMeter property
     */
    private Double pulsesPerCubicMeter;
    /**
     * The rssi property
     */
    private Double rssi;
    /**
     * The sf property
     */
    private Double sf;
    /**
     * The signalQuality property
     */
    private Double signalQuality;
    /**
     * The snr property
     */
    private Double snr;
    /**
     * Instantiates a new {@link MetersGetResponseItemsTillorEm300Metadata} and sets the default values.
     */
    public MetersGetResponseItemsTillorEm300Metadata() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MetersGetResponseItemsTillorEm300Metadata}
     */
    @jakarta.annotation.Nonnull
    public static MetersGetResponseItemsTillorEm300Metadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MetersGetResponseItemsTillorEm300Metadata();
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
     * Gets the batteryLevel property value. The batteryLevel property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBatteryLevel() {
        return this.batteryLevel;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("batteryLevel", (n) -> { this.setBatteryLevel(n.getDoubleValue()); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("offsetCubicMeters", (n) -> { this.setOffsetCubicMeters(n.getDoubleValue()); });
        deserializerMap.put("pulsesPerCubicMeter", (n) -> { this.setPulsesPerCubicMeter(n.getDoubleValue()); });
        deserializerMap.put("rssi", (n) -> { this.setRssi(n.getDoubleValue()); });
        deserializerMap.put("sf", (n) -> { this.setSf(n.getDoubleValue()); });
        deserializerMap.put("signalQuality", (n) -> { this.setSignalQuality(n.getDoubleValue()); });
        deserializerMap.put("snr", (n) -> { this.setSnr(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the meterId property value. The meterId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterId() {
        return this.meterId;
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
     * Gets the rssi property value. The rssi property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRssi() {
        return this.rssi;
    }
    /**
     * Gets the sf property value. The sf property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSf() {
        return this.sf;
    }
    /**
     * Gets the signalQuality property value. The signalQuality property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSignalQuality() {
        return this.signalQuality;
    }
    /**
     * Gets the snr property value. The snr property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSnr() {
        return this.snr;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("batteryLevel", this.getBatteryLevel());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeDoubleValue("offsetCubicMeters", this.getOffsetCubicMeters());
        writer.writeDoubleValue("pulsesPerCubicMeter", this.getPulsesPerCubicMeter());
        writer.writeDoubleValue("rssi", this.getRssi());
        writer.writeDoubleValue("sf", this.getSf());
        writer.writeDoubleValue("signalQuality", this.getSignalQuality());
        writer.writeDoubleValue("snr", this.getSnr());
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
     * Sets the batteryLevel property value. The batteryLevel property
     * @param value Value to set for the batteryLevel property.
     */
    public void setBatteryLevel(@jakarta.annotation.Nullable final Double value) {
        this.batteryLevel = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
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
    /**
     * Sets the rssi property value. The rssi property
     * @param value Value to set for the rssi property.
     */
    public void setRssi(@jakarta.annotation.Nullable final Double value) {
        this.rssi = value;
    }
    /**
     * Sets the sf property value. The sf property
     * @param value Value to set for the sf property.
     */
    public void setSf(@jakarta.annotation.Nullable final Double value) {
        this.sf = value;
    }
    /**
     * Sets the signalQuality property value. The signalQuality property
     * @param value Value to set for the signalQuality property.
     */
    public void setSignalQuality(@jakarta.annotation.Nullable final Double value) {
        this.signalQuality = value;
    }
    /**
     * Sets the snr property value. The snr property
     * @param value Value to set for the snr property.
     */
    public void setSnr(@jakarta.annotation.Nullable final Double value) {
        this.snr = value;
    }
}
