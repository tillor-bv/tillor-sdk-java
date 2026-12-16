package eu.tillor.sdk.generated.orgs.item.meters.item;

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
public class WithMeterDeleteResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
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
    private WithMeterDeleteResponseIcyMetadata icyMetadata;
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
    private WithMeterDeleteResponseProvider provider;
    /**
     * The serial property
     */
    private String serial;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The tillorEm300Metadata property
     */
    private WithMeterDeleteResponseTillorEm300Metadata tillorEm300Metadata;
    /**
     * The tillorHydrodigitMetadata property
     */
    private WithMeterDeleteResponseTillorHydrodigitMetadata tillorHydrodigitMetadata;
    /**
     * The type property
     */
    private WithMeterDeleteResponseType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link WithMeterDeleteResponse} and sets the default values.
     */
    public WithMeterDeleteResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithMeterDeleteResponse}
     */
    @jakarta.annotation.Nonnull
    public static WithMeterDeleteResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithMeterDeleteResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("icyMetadata", (n) -> { this.setIcyMetadata(n.getObjectValue(WithMeterDeleteResponseIcyMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastReadingId", (n) -> { this.setLastReadingId(n.getStringValue()); });
        deserializerMap.put("manualMetadata", (n) -> { this.setManualMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterCabinetId", (n) -> { this.setMeterCabinetId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(WithMeterDeleteResponseProvider::forValue)); });
        deserializerMap.put("serial", (n) -> { this.setSerial(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("tillorEm300Metadata", (n) -> { this.setTillorEm300Metadata(n.getObjectValue(WithMeterDeleteResponseTillorEm300Metadata::createFromDiscriminatorValue)); });
        deserializerMap.put("tillorHydrodigitMetadata", (n) -> { this.setTillorHydrodigitMetadata(n.getObjectValue(WithMeterDeleteResponseTillorHydrodigitMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(WithMeterDeleteResponseType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the icyMetadata property value. The icyMetadata property
     * @return a {@link WithMeterDeleteResponseIcyMetadata}
     */
    @jakarta.annotation.Nullable
    public WithMeterDeleteResponseIcyMetadata getIcyMetadata() {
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
     * @return a {@link WithMeterDeleteResponseProvider}
     */
    @jakarta.annotation.Nullable
    public WithMeterDeleteResponseProvider getProvider() {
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
     * Gets the tillorEm300Metadata property value. The tillorEm300Metadata property
     * @return a {@link WithMeterDeleteResponseTillorEm300Metadata}
     */
    @jakarta.annotation.Nullable
    public WithMeterDeleteResponseTillorEm300Metadata getTillorEm300Metadata() {
        return this.tillorEm300Metadata;
    }
    /**
     * Gets the tillorHydrodigitMetadata property value. The tillorHydrodigitMetadata property
     * @return a {@link WithMeterDeleteResponseTillorHydrodigitMetadata}
     */
    @jakarta.annotation.Nullable
    public WithMeterDeleteResponseTillorHydrodigitMetadata getTillorHydrodigitMetadata() {
        return this.tillorHydrodigitMetadata;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link WithMeterDeleteResponseType}
     */
    @jakarta.annotation.Nullable
    public WithMeterDeleteResponseType getType() {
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
        writer.writeObjectValue("tillorEm300Metadata", this.getTillorEm300Metadata());
        writer.writeObjectValue("tillorHydrodigitMetadata", this.getTillorHydrodigitMetadata());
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
    public void setIcyMetadata(@jakarta.annotation.Nullable final WithMeterDeleteResponseIcyMetadata value) {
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
    public void setProvider(@jakarta.annotation.Nullable final WithMeterDeleteResponseProvider value) {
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
     * Sets the tillorEm300Metadata property value. The tillorEm300Metadata property
     * @param value Value to set for the tillorEm300Metadata property.
     */
    public void setTillorEm300Metadata(@jakarta.annotation.Nullable final WithMeterDeleteResponseTillorEm300Metadata value) {
        this.tillorEm300Metadata = value;
    }
    /**
     * Sets the tillorHydrodigitMetadata property value. The tillorHydrodigitMetadata property
     * @param value Value to set for the tillorHydrodigitMetadata property.
     */
    public void setTillorHydrodigitMetadata(@jakarta.annotation.Nullable final WithMeterDeleteResponseTillorHydrodigitMetadata value) {
        this.tillorHydrodigitMetadata = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final WithMeterDeleteResponseType value) {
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
