package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ThermostatWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The controlStatus property
     */
    private ThermostatWithRelationsControlStatus controlStatus;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The devEui property
     */
    private String devEui;
    /**
     * The downlinkSettledAt property
     */
    private OffsetDateTime downlinkSettledAt;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The fanMode property
     */
    private ThermostatWithRelationsFanMode fanMode;
    /**
     * The fanStatus property
     */
    private ThermostatWithRelationsFanStatus fanStatus;
    /**
     * The firmwareVersion property
     */
    private String firmwareVersion;
    /**
     * The hardwareVersion property
     */
    private String hardwareVersion;
    /**
     * The heardDownlinkFrame property
     */
    private Double heardDownlinkFrame;
    /**
     * The heardDownlinkFrameAt property
     */
    private OffsetDateTime heardDownlinkFrameAt;
    /**
     * The humidity property
     */
    private Double humidity;
    /**
     * The humiditySensorError property
     */
    private ThermostatWithRelationsHumiditySensorError humiditySensorError;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastDownlinkAt property
     */
    private OffsetDateTime lastDownlinkAt;
    /**
     * The lastSeenAt property
     */
    private OffsetDateTime lastSeenAt;
    /**
     * The loraApplicationId property
     */
    private String loraApplicationId;
    /**
     * The lorawanClass property
     */
    private ThermostatWithRelationsLorawanClass lorawanClass;
    /**
     * The mode property
     */
    private ThermostatWithRelationsMode mode;
    /**
     * The name property
     */
    private String name;
    /**
     * The pendingSettings property
     */
    private java.util.List<ThermostatCommand> pendingSettings;
    /**
     * The planEvent property
     */
    private ThermostatWithRelationsPlanEvent planEvent;
    /**
     * The relays property
     */
    private Object relays;
    /**
     * The rssi property
     */
    private Double rssi;
    /**
     * The serialNumber property
     */
    private String serialNumber;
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
     * The supported property
     */
    private Object supported;
    /**
     * The systemOn property
     */
    private Boolean systemOn;
    /**
     * The targetTemperature property
     */
    private Double targetTemperature;
    /**
     * The temperature property
     */
    private Double temperature;
    /**
     * The temperatureAlarm property
     */
    private ThermostatWithRelationsTemperatureAlarm temperatureAlarm;
    /**
     * The temperatureAlarmAt property
     */
    private OffsetDateTime temperatureAlarmAt;
    /**
     * The temperatureSensorError property
     */
    private ThermostatWithRelationsTemperatureSensorError temperatureSensorError;
    /**
     * Only in the response when the request has `include=terrain`.
     */
    private ThermostatWithRelationsTerrain terrain;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * Only in the response when the request has `include=thermostatCommands`.
     */
    private java.util.List<ThermostatCommand> thermostatCommands;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The wiring property
     */
    private Object wiring;
    /**
     * Instantiates a new {@link ThermostatWithRelations} and sets the default values.
     */
    public ThermostatWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ThermostatWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static ThermostatWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ThermostatWithRelations();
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the controlStatus property value. The controlStatus property
     * @return a {@link ThermostatWithRelationsControlStatus}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsControlStatus getControlStatus() {
        return this.controlStatus;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the devEui property value. The devEui property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDevEui() {
        return this.devEui;
    }
    /**
     * Gets the downlinkSettledAt property value. The downlinkSettledAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDownlinkSettledAt() {
        return this.downlinkSettledAt;
    }
    /**
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * Gets the fanMode property value. The fanMode property
     * @return a {@link ThermostatWithRelationsFanMode}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsFanMode getFanMode() {
        return this.fanMode;
    }
    /**
     * Gets the fanStatus property value. The fanStatus property
     * @return a {@link ThermostatWithRelationsFanStatus}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsFanStatus getFanStatus() {
        return this.fanStatus;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(41);
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("controlStatus", (n) -> { this.setControlStatus(n.getEnumValue(ThermostatWithRelationsControlStatus::forValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("devEui", (n) -> { this.setDevEui(n.getStringValue()); });
        deserializerMap.put("downlinkSettledAt", (n) -> { this.setDownlinkSettledAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("fanMode", (n) -> { this.setFanMode(n.getEnumValue(ThermostatWithRelationsFanMode::forValue)); });
        deserializerMap.put("fanStatus", (n) -> { this.setFanStatus(n.getEnumValue(ThermostatWithRelationsFanStatus::forValue)); });
        deserializerMap.put("firmwareVersion", (n) -> { this.setFirmwareVersion(n.getStringValue()); });
        deserializerMap.put("hardwareVersion", (n) -> { this.setHardwareVersion(n.getStringValue()); });
        deserializerMap.put("heardDownlinkFrame", (n) -> { this.setHeardDownlinkFrame(n.getDoubleValue()); });
        deserializerMap.put("heardDownlinkFrameAt", (n) -> { this.setHeardDownlinkFrameAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("humidity", (n) -> { this.setHumidity(n.getDoubleValue()); });
        deserializerMap.put("humiditySensorError", (n) -> { this.setHumiditySensorError(n.getEnumValue(ThermostatWithRelationsHumiditySensorError::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastDownlinkAt", (n) -> { this.setLastDownlinkAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastSeenAt", (n) -> { this.setLastSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("loraApplicationId", (n) -> { this.setLoraApplicationId(n.getStringValue()); });
        deserializerMap.put("lorawanClass", (n) -> { this.setLorawanClass(n.getEnumValue(ThermostatWithRelationsLorawanClass::forValue)); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getEnumValue(ThermostatWithRelationsMode::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("pendingSettings", (n) -> { this.setPendingSettings(n.getCollectionOfObjectValues(ThermostatCommand::createFromDiscriminatorValue)); });
        deserializerMap.put("planEvent", (n) -> { this.setPlanEvent(n.getEnumValue(ThermostatWithRelationsPlanEvent::forValue)); });
        deserializerMap.put("relays", (n) -> { this.setRelays(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("rssi", (n) -> { this.setRssi(n.getDoubleValue()); });
        deserializerMap.put("serialNumber", (n) -> { this.setSerialNumber(n.getStringValue()); });
        deserializerMap.put("sf", (n) -> { this.setSf(n.getDoubleValue()); });
        deserializerMap.put("signalQuality", (n) -> { this.setSignalQuality(n.getDoubleValue()); });
        deserializerMap.put("snr", (n) -> { this.setSnr(n.getDoubleValue()); });
        deserializerMap.put("supported", (n) -> { this.setSupported(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("systemOn", (n) -> { this.setSystemOn(n.getBooleanValue()); });
        deserializerMap.put("targetTemperature", (n) -> { this.setTargetTemperature(n.getDoubleValue()); });
        deserializerMap.put("temperature", (n) -> { this.setTemperature(n.getDoubleValue()); });
        deserializerMap.put("temperatureAlarm", (n) -> { this.setTemperatureAlarm(n.getEnumValue(ThermostatWithRelationsTemperatureAlarm::forValue)); });
        deserializerMap.put("temperatureAlarmAt", (n) -> { this.setTemperatureAlarmAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("temperatureSensorError", (n) -> { this.setTemperatureSensorError(n.getEnumValue(ThermostatWithRelationsTemperatureSensorError::forValue)); });
        deserializerMap.put("terrain", (n) -> { this.setTerrain(n.getObjectValue(ThermostatWithRelationsTerrain::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("thermostatCommands", (n) -> { this.setThermostatCommands(n.getCollectionOfObjectValues(ThermostatCommand::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("wiring", (n) -> { this.setWiring(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        return deserializerMap;
    }
    /**
     * Gets the firmwareVersion property value. The firmwareVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }
    /**
     * Gets the hardwareVersion property value. The hardwareVersion property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHardwareVersion() {
        return this.hardwareVersion;
    }
    /**
     * Gets the heardDownlinkFrame property value. The heardDownlinkFrame property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHeardDownlinkFrame() {
        return this.heardDownlinkFrame;
    }
    /**
     * Gets the heardDownlinkFrameAt property value. The heardDownlinkFrameAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getHeardDownlinkFrameAt() {
        return this.heardDownlinkFrameAt;
    }
    /**
     * Gets the humidity property value. The humidity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHumidity() {
        return this.humidity;
    }
    /**
     * Gets the humiditySensorError property value. The humiditySensorError property
     * @return a {@link ThermostatWithRelationsHumiditySensorError}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsHumiditySensorError getHumiditySensorError() {
        return this.humiditySensorError;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the lastDownlinkAt property value. The lastDownlinkAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastDownlinkAt() {
        return this.lastDownlinkAt;
    }
    /**
     * Gets the lastSeenAt property value. The lastSeenAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSeenAt() {
        return this.lastSeenAt;
    }
    /**
     * Gets the loraApplicationId property value. The loraApplicationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLoraApplicationId() {
        return this.loraApplicationId;
    }
    /**
     * Gets the lorawanClass property value. The lorawanClass property
     * @return a {@link ThermostatWithRelationsLorawanClass}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsLorawanClass getLorawanClass() {
        return this.lorawanClass;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link ThermostatWithRelationsMode}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsMode getMode() {
        return this.mode;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the pendingSettings property value. The pendingSettings property
     * @return a {@link java.util.List<ThermostatCommand>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ThermostatCommand> getPendingSettings() {
        return this.pendingSettings;
    }
    /**
     * Gets the planEvent property value. The planEvent property
     * @return a {@link ThermostatWithRelationsPlanEvent}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsPlanEvent getPlanEvent() {
        return this.planEvent;
    }
    /**
     * Gets the relays property value. The relays property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getRelays() {
        return this.relays;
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
     * Gets the serialNumber property value. The serialNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSerialNumber() {
        return this.serialNumber;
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
     * Gets the supported property value. The supported property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getSupported() {
        return this.supported;
    }
    /**
     * Gets the systemOn property value. The systemOn property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSystemOn() {
        return this.systemOn;
    }
    /**
     * Gets the targetTemperature property value. The targetTemperature property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTargetTemperature() {
        return this.targetTemperature;
    }
    /**
     * Gets the temperature property value. The temperature property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTemperature() {
        return this.temperature;
    }
    /**
     * Gets the temperatureAlarm property value. The temperatureAlarm property
     * @return a {@link ThermostatWithRelationsTemperatureAlarm}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsTemperatureAlarm getTemperatureAlarm() {
        return this.temperatureAlarm;
    }
    /**
     * Gets the temperatureAlarmAt property value. The temperatureAlarmAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getTemperatureAlarmAt() {
        return this.temperatureAlarmAt;
    }
    /**
     * Gets the temperatureSensorError property value. The temperatureSensorError property
     * @return a {@link ThermostatWithRelationsTemperatureSensorError}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsTemperatureSensorError getTemperatureSensorError() {
        return this.temperatureSensorError;
    }
    /**
     * Gets the terrain property value. Only in the response when the request has `include=terrain`.
     * @return a {@link ThermostatWithRelationsTerrain}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsTerrain getTerrain() {
        return this.terrain;
    }
    /**
     * Gets the terrainId property value. The terrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainId() {
        return this.terrainId;
    }
    /**
     * Gets the thermostatCommands property value. Only in the response when the request has `include=thermostatCommands`.
     * @return a {@link java.util.List<ThermostatCommand>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ThermostatCommand> getThermostatCommands() {
        return this.thermostatCommands;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the wiring property value. The wiring property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getWiring() {
        return this.wiring;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeEnumValue("controlStatus", this.getControlStatus());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("devEui", this.getDevEui());
        writer.writeOffsetDateTimeValue("downlinkSettledAt", this.getDownlinkSettledAt());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeEnumValue("fanMode", this.getFanMode());
        writer.writeEnumValue("fanStatus", this.getFanStatus());
        writer.writeStringValue("firmwareVersion", this.getFirmwareVersion());
        writer.writeStringValue("hardwareVersion", this.getHardwareVersion());
        writer.writeDoubleValue("heardDownlinkFrame", this.getHeardDownlinkFrame());
        writer.writeOffsetDateTimeValue("heardDownlinkFrameAt", this.getHeardDownlinkFrameAt());
        writer.writeDoubleValue("humidity", this.getHumidity());
        writer.writeEnumValue("humiditySensorError", this.getHumiditySensorError());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastDownlinkAt", this.getLastDownlinkAt());
        writer.writeOffsetDateTimeValue("lastSeenAt", this.getLastSeenAt());
        writer.writeStringValue("loraApplicationId", this.getLoraApplicationId());
        writer.writeEnumValue("lorawanClass", this.getLorawanClass());
        writer.writeEnumValue("mode", this.getMode());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfObjectValues("pendingSettings", this.getPendingSettings());
        writer.writeEnumValue("planEvent", this.getPlanEvent());
        writer.writeObjectValue("relays", eu.tillor.sdk.internal.Json.toNode(this.getRelays()));
        writer.writeDoubleValue("rssi", this.getRssi());
        writer.writeStringValue("serialNumber", this.getSerialNumber());
        writer.writeDoubleValue("sf", this.getSf());
        writer.writeDoubleValue("signalQuality", this.getSignalQuality());
        writer.writeDoubleValue("snr", this.getSnr());
        writer.writeObjectValue("supported", eu.tillor.sdk.internal.Json.toNode(this.getSupported()));
        writer.writeBooleanValue("systemOn", this.getSystemOn());
        writer.writeDoubleValue("targetTemperature", this.getTargetTemperature());
        writer.writeDoubleValue("temperature", this.getTemperature());
        writer.writeEnumValue("temperatureAlarm", this.getTemperatureAlarm());
        writer.writeOffsetDateTimeValue("temperatureAlarmAt", this.getTemperatureAlarmAt());
        writer.writeEnumValue("temperatureSensorError", this.getTemperatureSensorError());
        writer.writeObjectValue("terrain", this.getTerrain());
        writer.writeStringValue("terrainId", this.getTerrainId());
        writer.writeCollectionOfObjectValues("thermostatCommands", this.getThermostatCommands());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeObjectValue("wiring", eu.tillor.sdk.internal.Json.toNode(this.getWiring()));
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the controlStatus property value. The controlStatus property
     * @param value Value to set for the controlStatus property.
     */
    public void setControlStatus(@jakarta.annotation.Nullable final ThermostatWithRelationsControlStatus value) {
        this.controlStatus = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the devEui property value. The devEui property
     * @param value Value to set for the devEui property.
     */
    public void setDevEui(@jakarta.annotation.Nullable final String value) {
        this.devEui = value;
    }
    /**
     * Sets the downlinkSettledAt property value. The downlinkSettledAt property
     * @param value Value to set for the downlinkSettledAt property.
     */
    public void setDownlinkSettledAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.downlinkSettledAt = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the fanMode property value. The fanMode property
     * @param value Value to set for the fanMode property.
     */
    public void setFanMode(@jakarta.annotation.Nullable final ThermostatWithRelationsFanMode value) {
        this.fanMode = value;
    }
    /**
     * Sets the fanStatus property value. The fanStatus property
     * @param value Value to set for the fanStatus property.
     */
    public void setFanStatus(@jakarta.annotation.Nullable final ThermostatWithRelationsFanStatus value) {
        this.fanStatus = value;
    }
    /**
     * Sets the firmwareVersion property value. The firmwareVersion property
     * @param value Value to set for the firmwareVersion property.
     */
    public void setFirmwareVersion(@jakarta.annotation.Nullable final String value) {
        this.firmwareVersion = value;
    }
    /**
     * Sets the hardwareVersion property value. The hardwareVersion property
     * @param value Value to set for the hardwareVersion property.
     */
    public void setHardwareVersion(@jakarta.annotation.Nullable final String value) {
        this.hardwareVersion = value;
    }
    /**
     * Sets the heardDownlinkFrame property value. The heardDownlinkFrame property
     * @param value Value to set for the heardDownlinkFrame property.
     */
    public void setHeardDownlinkFrame(@jakarta.annotation.Nullable final Double value) {
        this.heardDownlinkFrame = value;
    }
    /**
     * Sets the heardDownlinkFrameAt property value. The heardDownlinkFrameAt property
     * @param value Value to set for the heardDownlinkFrameAt property.
     */
    public void setHeardDownlinkFrameAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.heardDownlinkFrameAt = value;
    }
    /**
     * Sets the humidity property value. The humidity property
     * @param value Value to set for the humidity property.
     */
    public void setHumidity(@jakarta.annotation.Nullable final Double value) {
        this.humidity = value;
    }
    /**
     * Sets the humiditySensorError property value. The humiditySensorError property
     * @param value Value to set for the humiditySensorError property.
     */
    public void setHumiditySensorError(@jakarta.annotation.Nullable final ThermostatWithRelationsHumiditySensorError value) {
        this.humiditySensorError = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastDownlinkAt property value. The lastDownlinkAt property
     * @param value Value to set for the lastDownlinkAt property.
     */
    public void setLastDownlinkAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastDownlinkAt = value;
    }
    /**
     * Sets the lastSeenAt property value. The lastSeenAt property
     * @param value Value to set for the lastSeenAt property.
     */
    public void setLastSeenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSeenAt = value;
    }
    /**
     * Sets the loraApplicationId property value. The loraApplicationId property
     * @param value Value to set for the loraApplicationId property.
     */
    public void setLoraApplicationId(@jakarta.annotation.Nullable final String value) {
        this.loraApplicationId = value;
    }
    /**
     * Sets the lorawanClass property value. The lorawanClass property
     * @param value Value to set for the lorawanClass property.
     */
    public void setLorawanClass(@jakarta.annotation.Nullable final ThermostatWithRelationsLorawanClass value) {
        this.lorawanClass = value;
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final ThermostatWithRelationsMode value) {
        this.mode = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the pendingSettings property value. The pendingSettings property
     * @param value Value to set for the pendingSettings property.
     */
    public void setPendingSettings(@jakarta.annotation.Nullable final java.util.List<ThermostatCommand> value) {
        this.pendingSettings = value;
    }
    /**
     * Sets the planEvent property value. The planEvent property
     * @param value Value to set for the planEvent property.
     */
    public void setPlanEvent(@jakarta.annotation.Nullable final ThermostatWithRelationsPlanEvent value) {
        this.planEvent = value;
    }
    /**
     * Sets the relays property value. The relays property
     * @param value Value to set for the relays property.
     */
    public void setRelays(@jakarta.annotation.Nullable final Object value) {
        this.relays = value;
    }
    /**
     * Sets the rssi property value. The rssi property
     * @param value Value to set for the rssi property.
     */
    public void setRssi(@jakarta.annotation.Nullable final Double value) {
        this.rssi = value;
    }
    /**
     * Sets the serialNumber property value. The serialNumber property
     * @param value Value to set for the serialNumber property.
     */
    public void setSerialNumber(@jakarta.annotation.Nullable final String value) {
        this.serialNumber = value;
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
    /**
     * Sets the supported property value. The supported property
     * @param value Value to set for the supported property.
     */
    public void setSupported(@jakarta.annotation.Nullable final Object value) {
        this.supported = value;
    }
    /**
     * Sets the systemOn property value. The systemOn property
     * @param value Value to set for the systemOn property.
     */
    public void setSystemOn(@jakarta.annotation.Nullable final Boolean value) {
        this.systemOn = value;
    }
    /**
     * Sets the targetTemperature property value. The targetTemperature property
     * @param value Value to set for the targetTemperature property.
     */
    public void setTargetTemperature(@jakarta.annotation.Nullable final Double value) {
        this.targetTemperature = value;
    }
    /**
     * Sets the temperature property value. The temperature property
     * @param value Value to set for the temperature property.
     */
    public void setTemperature(@jakarta.annotation.Nullable final Double value) {
        this.temperature = value;
    }
    /**
     * Sets the temperatureAlarm property value. The temperatureAlarm property
     * @param value Value to set for the temperatureAlarm property.
     */
    public void setTemperatureAlarm(@jakarta.annotation.Nullable final ThermostatWithRelationsTemperatureAlarm value) {
        this.temperatureAlarm = value;
    }
    /**
     * Sets the temperatureAlarmAt property value. The temperatureAlarmAt property
     * @param value Value to set for the temperatureAlarmAt property.
     */
    public void setTemperatureAlarmAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.temperatureAlarmAt = value;
    }
    /**
     * Sets the temperatureSensorError property value. The temperatureSensorError property
     * @param value Value to set for the temperatureSensorError property.
     */
    public void setTemperatureSensorError(@jakarta.annotation.Nullable final ThermostatWithRelationsTemperatureSensorError value) {
        this.temperatureSensorError = value;
    }
    /**
     * Sets the terrain property value. Only in the response when the request has `include=terrain`.
     * @param value Value to set for the terrain property.
     */
    public void setTerrain(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrain value) {
        this.terrain = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Sets the thermostatCommands property value. Only in the response when the request has `include=thermostatCommands`.
     * @param value Value to set for the thermostatCommands property.
     */
    public void setThermostatCommands(@jakarta.annotation.Nullable final java.util.List<ThermostatCommand> value) {
        this.thermostatCommands = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the wiring property value. The wiring property
     * @param value Value to set for the wiring property.
     */
    public void setWiring(@jakarta.annotation.Nullable final Object value) {
        this.wiring = value;
    }
}
