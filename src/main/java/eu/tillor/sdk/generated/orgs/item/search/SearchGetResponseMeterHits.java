package eu.tillor.sdk.generated.orgs.item.search;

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
public class SearchGetResponseMeterHits implements AdditionalDataHolder, Parsable {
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
     * The description property
     */
    private String description;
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
    private SearchGetResponseMeterHitsProvider provider;
    /**
     * The score property
     */
    private Double score;
    /**
     * The serial property
     */
    private String serial;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The title property
     */
    private String title;
    /**
     * The type property
     */
    private SearchGetResponseMeterHitsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link SearchGetResponseMeterHits} and sets the default values.
     */
    public SearchGetResponseMeterHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseMeterHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseMeterHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseMeterHits();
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(16);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastReadingId", (n) -> { this.setLastReadingId(n.getStringValue()); });
        deserializerMap.put("manualMetadata", (n) -> { this.setManualMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterCabinetId", (n) -> { this.setMeterCabinetId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(SearchGetResponseMeterHitsProvider::forValue)); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("serial", (n) -> { this.setSerial(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(SearchGetResponseMeterHitsType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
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
     * @return a {@link SearchGetResponseMeterHitsProvider}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseMeterHitsProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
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
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link SearchGetResponseMeterHitsType}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseMeterHitsType getType() {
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("lastReadingId", this.getLastReadingId());
        writer.writeObjectValue("manualMetadata", eu.tillor.sdk.internal.Json.toNode(this.getManualMetadata()));
        writer.writeStringValue("meterCabinetId", this.getMeterCabinetId());
        writer.writeStringValue("name", this.getName());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeStringValue("serial", this.getSerial());
        writer.writeStringValue("terrainId", this.getTerrainId());
        writer.writeStringValue("title", this.getTitle());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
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
    public void setProvider(@jakarta.annotation.Nullable final SearchGetResponseMeterHitsProvider value) {
        this.provider = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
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
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final SearchGetResponseMeterHitsType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
