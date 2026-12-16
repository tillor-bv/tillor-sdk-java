package eu.tillor.sdk.generated.orgs.item.customers.item.keyinfo;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.IntegrationAlarm;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class KeyInfoGetResponseAlarmedMeters implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The alarms property
     */
    private java.util.List<IntegrationAlarm> alarms;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The icyMetadata property
     */
    private KeyInfoGetResponseAlarmedMetersIcyMetadata icyMetadata;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastReadingId property
     */
    private String lastReadingId;
    /**
     * The manualMetadata property
     */
    private Object manualMetadata;
    /**
     * The meterCabinetId property
     */
    private String meterCabinetId;
    /**
     * The name property
     */
    private String name;
    /**
     * The provider property
     */
    private KeyInfoGetResponseAlarmedMetersProvider provider;
    /**
     * The serial property
     */
    private String serial;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The type property
     */
    private KeyInfoGetResponseAlarmedMetersType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link KeyInfoGetResponseAlarmedMeters} and sets the default values.
     */
    public KeyInfoGetResponseAlarmedMeters() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link KeyInfoGetResponseAlarmedMeters}
     */
    @jakarta.annotation.Nonnull
    public static KeyInfoGetResponseAlarmedMeters createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new KeyInfoGetResponseAlarmedMeters();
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
     * Gets the alarms property value. The alarms property
     * @return a {@link java.util.List<IntegrationAlarm>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<IntegrationAlarm> getAlarms() {
        return this.alarms;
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
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("alarms", (n) -> { this.setAlarms(n.getCollectionOfObjectValues(IntegrationAlarm::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("icyMetadata", (n) -> { this.setIcyMetadata(n.getObjectValue(KeyInfoGetResponseAlarmedMetersIcyMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastReadingId", (n) -> { this.setLastReadingId(n.getStringValue()); });
        deserializerMap.put("manualMetadata", (n) -> { this.setManualMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterCabinetId", (n) -> { this.setMeterCabinetId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(KeyInfoGetResponseAlarmedMetersProvider::forValue)); });
        deserializerMap.put("serial", (n) -> { this.setSerial(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(KeyInfoGetResponseAlarmedMetersType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the icyMetadata property value. The icyMetadata property
     * @return a {@link KeyInfoGetResponseAlarmedMetersIcyMetadata}
     */
    @jakarta.annotation.Nullable
    public KeyInfoGetResponseAlarmedMetersIcyMetadata getIcyMetadata() {
        return this.icyMetadata;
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
     * Gets the lastReadingId property value. The lastReadingId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastReadingId() {
        return this.lastReadingId;
    }
    /**
     * Gets the manualMetadata property value. The manualMetadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getManualMetadata() {
        return this.manualMetadata;
    }
    /**
     * Gets the meterCabinetId property value. The meterCabinetId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterCabinetId() {
        return this.meterCabinetId;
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
     * Gets the provider property value. The provider property
     * @return a {@link KeyInfoGetResponseAlarmedMetersProvider}
     */
    @jakarta.annotation.Nullable
    public KeyInfoGetResponseAlarmedMetersProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the serial property value. The serial property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSerial() {
        return this.serial;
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
     * Gets the type property value. The type property
     * @return a {@link KeyInfoGetResponseAlarmedMetersType}
     */
    @jakarta.annotation.Nullable
    public KeyInfoGetResponseAlarmedMetersType getType() {
        return this.type;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("alarms", this.getAlarms());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeObjectValue("icyMetadata", this.getIcyMetadata());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("lastReadingId", this.getLastReadingId());
        writer.writeObjectValue("manualMetadata", eu.tillor.sdk.internal.Json.toNode(this.getManualMetadata()));
        writer.writeStringValue("meterCabinetId", this.getMeterCabinetId());
        writer.writeStringValue("name", this.getName());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeStringValue("serial", this.getSerial());
        writer.writeStringValue("terrainId", this.getTerrainId());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the alarms property value. The alarms property
     * @param value Value to set for the alarms property.
     */
    public void setAlarms(@jakarta.annotation.Nullable final java.util.List<IntegrationAlarm> value) {
        this.alarms = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the icyMetadata property value. The icyMetadata property
     * @param value Value to set for the icyMetadata property.
     */
    public void setIcyMetadata(@jakarta.annotation.Nullable final KeyInfoGetResponseAlarmedMetersIcyMetadata value) {
        this.icyMetadata = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastReadingId property value. The lastReadingId property
     * @param value Value to set for the lastReadingId property.
     */
    public void setLastReadingId(@jakarta.annotation.Nullable final String value) {
        this.lastReadingId = value;
    }
    /**
     * Sets the manualMetadata property value. The manualMetadata property
     * @param value Value to set for the manualMetadata property.
     */
    public void setManualMetadata(@jakarta.annotation.Nullable final Object value) {
        this.manualMetadata = value;
    }
    /**
     * Sets the meterCabinetId property value. The meterCabinetId property
     * @param value Value to set for the meterCabinetId property.
     */
    public void setMeterCabinetId(@jakarta.annotation.Nullable final String value) {
        this.meterCabinetId = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final KeyInfoGetResponseAlarmedMetersProvider value) {
        this.provider = value;
    }
    /**
     * Sets the serial property value. The serial property
     * @param value Value to set for the serial property.
     */
    public void setSerial(@jakarta.annotation.Nullable final String value) {
        this.serial = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final KeyInfoGetResponseAlarmedMetersType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
