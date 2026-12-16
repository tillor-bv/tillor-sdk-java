package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=icyMetadata`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetersGetResponseItemsIcyMetadata implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amperage property
     */
    private Double amperage;
    /**
     * The amperageWarningCount property
     */
    private Double amperageWarningCount;
    /**
     * The amperageWarningThreshold property
     */
    private Double amperageWarningThreshold;
    /**
     * The controllerDeviceId property
     */
    private Double controllerDeviceId;
    /**
     * The controllerName property
     */
    private String controllerName;
    /**
     * The deviceSerialNumber property
     */
    private String deviceSerialNumber;
    /**
     * The deviceTypeId property
     */
    private Double deviceTypeId;
    /**
     * The lastSyncedAt property
     */
    private OffsetDateTime lastSyncedAt;
    /**
     * The locationId property
     */
    private String locationId;
    /**
     * The locationName property
     */
    private String locationName;
    /**
     * The maxAmperage property
     */
    private Double maxAmperage;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The offTimeSeconds property
     */
    private Double offTimeSeconds;
    /**
     * The switchState property
     */
    private Boolean switchState;
    /**
     * Instantiates a new {@link MetersGetResponseItemsIcyMetadata} and sets the default values.
     */
    public MetersGetResponseItemsIcyMetadata() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MetersGetResponseItemsIcyMetadata}
     */
    @jakarta.annotation.Nonnull
    public static MetersGetResponseItemsIcyMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MetersGetResponseItemsIcyMetadata();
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
     * Gets the amperage property value. The amperage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmperage() {
        return this.amperage;
    }
    /**
     * Gets the amperageWarningCount property value. The amperageWarningCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmperageWarningCount() {
        return this.amperageWarningCount;
    }
    /**
     * Gets the amperageWarningThreshold property value. The amperageWarningThreshold property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmperageWarningThreshold() {
        return this.amperageWarningThreshold;
    }
    /**
     * Gets the controllerDeviceId property value. The controllerDeviceId property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getControllerDeviceId() {
        return this.controllerDeviceId;
    }
    /**
     * Gets the controllerName property value. The controllerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getControllerName() {
        return this.controllerName;
    }
    /**
     * Gets the deviceSerialNumber property value. The deviceSerialNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeviceSerialNumber() {
        return this.deviceSerialNumber;
    }
    /**
     * Gets the deviceTypeId property value. The deviceTypeId property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDeviceTypeId() {
        return this.deviceTypeId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("amperage", (n) -> { this.setAmperage(n.getDoubleValue()); });
        deserializerMap.put("amperageWarningCount", (n) -> { this.setAmperageWarningCount(n.getDoubleValue()); });
        deserializerMap.put("amperageWarningThreshold", (n) -> { this.setAmperageWarningThreshold(n.getDoubleValue()); });
        deserializerMap.put("controllerDeviceId", (n) -> { this.setControllerDeviceId(n.getDoubleValue()); });
        deserializerMap.put("controllerName", (n) -> { this.setControllerName(n.getStringValue()); });
        deserializerMap.put("deviceSerialNumber", (n) -> { this.setDeviceSerialNumber(n.getStringValue()); });
        deserializerMap.put("deviceTypeId", (n) -> { this.setDeviceTypeId(n.getDoubleValue()); });
        deserializerMap.put("lastSyncedAt", (n) -> { this.setLastSyncedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("locationId", (n) -> { this.setLocationId(n.getStringValue()); });
        deserializerMap.put("locationName", (n) -> { this.setLocationName(n.getStringValue()); });
        deserializerMap.put("maxAmperage", (n) -> { this.setMaxAmperage(n.getDoubleValue()); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("offTimeSeconds", (n) -> { this.setOffTimeSeconds(n.getDoubleValue()); });
        deserializerMap.put("switchState", (n) -> { this.setSwitchState(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastSyncedAt property value. The lastSyncedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSyncedAt() {
        return this.lastSyncedAt;
    }
    /**
     * Gets the locationId property value. The locationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocationId() {
        return this.locationId;
    }
    /**
     * Gets the locationName property value. The locationName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocationName() {
        return this.locationName;
    }
    /**
     * Gets the maxAmperage property value. The maxAmperage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxAmperage() {
        return this.maxAmperage;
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
     * Gets the offTimeSeconds property value. The offTimeSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOffTimeSeconds() {
        return this.offTimeSeconds;
    }
    /**
     * Gets the switchState property value. The switchState property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSwitchState() {
        return this.switchState;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amperage", this.getAmperage());
        writer.writeDoubleValue("amperageWarningCount", this.getAmperageWarningCount());
        writer.writeDoubleValue("amperageWarningThreshold", this.getAmperageWarningThreshold());
        writer.writeDoubleValue("controllerDeviceId", this.getControllerDeviceId());
        writer.writeStringValue("controllerName", this.getControllerName());
        writer.writeStringValue("deviceSerialNumber", this.getDeviceSerialNumber());
        writer.writeDoubleValue("deviceTypeId", this.getDeviceTypeId());
        writer.writeOffsetDateTimeValue("lastSyncedAt", this.getLastSyncedAt());
        writer.writeStringValue("locationId", this.getLocationId());
        writer.writeStringValue("locationName", this.getLocationName());
        writer.writeDoubleValue("maxAmperage", this.getMaxAmperage());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeDoubleValue("offTimeSeconds", this.getOffTimeSeconds());
        writer.writeBooleanValue("switchState", this.getSwitchState());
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
     * Sets the amperage property value. The amperage property
     * @param value Value to set for the amperage property.
     */
    public void setAmperage(@jakarta.annotation.Nullable final Double value) {
        this.amperage = value;
    }
    /**
     * Sets the amperageWarningCount property value. The amperageWarningCount property
     * @param value Value to set for the amperageWarningCount property.
     */
    public void setAmperageWarningCount(@jakarta.annotation.Nullable final Double value) {
        this.amperageWarningCount = value;
    }
    /**
     * Sets the amperageWarningThreshold property value. The amperageWarningThreshold property
     * @param value Value to set for the amperageWarningThreshold property.
     */
    public void setAmperageWarningThreshold(@jakarta.annotation.Nullable final Double value) {
        this.amperageWarningThreshold = value;
    }
    /**
     * Sets the controllerDeviceId property value. The controllerDeviceId property
     * @param value Value to set for the controllerDeviceId property.
     */
    public void setControllerDeviceId(@jakarta.annotation.Nullable final Double value) {
        this.controllerDeviceId = value;
    }
    /**
     * Sets the controllerName property value. The controllerName property
     * @param value Value to set for the controllerName property.
     */
    public void setControllerName(@jakarta.annotation.Nullable final String value) {
        this.controllerName = value;
    }
    /**
     * Sets the deviceSerialNumber property value. The deviceSerialNumber property
     * @param value Value to set for the deviceSerialNumber property.
     */
    public void setDeviceSerialNumber(@jakarta.annotation.Nullable final String value) {
        this.deviceSerialNumber = value;
    }
    /**
     * Sets the deviceTypeId property value. The deviceTypeId property
     * @param value Value to set for the deviceTypeId property.
     */
    public void setDeviceTypeId(@jakarta.annotation.Nullable final Double value) {
        this.deviceTypeId = value;
    }
    /**
     * Sets the lastSyncedAt property value. The lastSyncedAt property
     * @param value Value to set for the lastSyncedAt property.
     */
    public void setLastSyncedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSyncedAt = value;
    }
    /**
     * Sets the locationId property value. The locationId property
     * @param value Value to set for the locationId property.
     */
    public void setLocationId(@jakarta.annotation.Nullable final String value) {
        this.locationId = value;
    }
    /**
     * Sets the locationName property value. The locationName property
     * @param value Value to set for the locationName property.
     */
    public void setLocationName(@jakarta.annotation.Nullable final String value) {
        this.locationName = value;
    }
    /**
     * Sets the maxAmperage property value. The maxAmperage property
     * @param value Value to set for the maxAmperage property.
     */
    public void setMaxAmperage(@jakarta.annotation.Nullable final Double value) {
        this.maxAmperage = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
    }
    /**
     * Sets the offTimeSeconds property value. The offTimeSeconds property
     * @param value Value to set for the offTimeSeconds property.
     */
    public void setOffTimeSeconds(@jakarta.annotation.Nullable final Double value) {
        this.offTimeSeconds = value;
    }
    /**
     * Sets the switchState property value. The switchState property
     * @param value Value to set for the switchState property.
     */
    public void setSwitchState(@jakarta.annotation.Nullable final Boolean value) {
        this.switchState = value;
    }
}
