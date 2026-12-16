package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=terrain`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ThermostatWithRelationsTerrain implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bookable property
     */
    private Boolean bookable;
    /**
     * The calculatedTariff property
     */
    private Object calculatedTariff;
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
     * The geoJson property
     */
    private ThermostatWithRelationsTerrainGeoJson geoJson;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * The surfaceArea property
     */
    private Double surfaceArea;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link ThermostatWithRelationsTerrain} and sets the default values.
     */
    public ThermostatWithRelationsTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ThermostatWithRelationsTerrain}
     */
    @jakarta.annotation.Nonnull
    public static ThermostatWithRelationsTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ThermostatWithRelationsTerrain();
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
     * Gets the bookable property value. The bookable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBookable() {
        return this.bookable;
    }
    /**
     * Gets the calculatedTariff property value. The calculatedTariff property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCalculatedTariff() {
        return this.calculatedTariff;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("bookable", (n) -> { this.setBookable(n.getBooleanValue()); });
        deserializerMap.put("calculatedTariff", (n) -> { this.setCalculatedTariff(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(ThermostatWithRelationsTerrainGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link ThermostatWithRelationsTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public ThermostatWithRelationsTerrainGeoJson getGeoJson() {
        return this.geoJson;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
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
     * Gets the surfaceArea property value. The surfaceArea property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSurfaceArea() {
        return this.surfaceArea;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTypeId() {
        return this.terrainTypeId;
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
        writer.writeBooleanValue("bookable", this.getBookable());
        writer.writeObjectValue("calculatedTariff", eu.tillor.sdk.internal.Json.toNode(this.getCalculatedTariff()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("geoJson", this.getGeoJson());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("surfaceArea", this.getSurfaceArea());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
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
     * Sets the bookable property value. The bookable property
     * @param value Value to set for the bookable property.
     */
    public void setBookable(@jakarta.annotation.Nullable final Boolean value) {
        this.bookable = value;
    }
    /**
     * Sets the calculatedTariff property value. The calculatedTariff property
     * @param value Value to set for the calculatedTariff property.
     */
    public void setCalculatedTariff(@jakarta.annotation.Nullable final Object value) {
        this.calculatedTariff = value;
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
     * Sets the geoJson property value. The geoJson property
     * @param value Value to set for the geoJson property.
     */
    public void setGeoJson(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJson value) {
        this.geoJson = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the surfaceArea property value. The surfaceArea property
     * @param value Value to set for the surfaceArea property.
     */
    public void setSurfaceArea(@jakarta.annotation.Nullable final Double value) {
        this.surfaceArea = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link ThermostatWithRelationsTerrainGeoJsonMember1}, {@link ThermostatWithRelationsTerrainGeoJsonMember2}, {@link ThermostatWithRelationsTerrainGeoJsonMember3}, {@link ThermostatWithRelationsTerrainGeoJsonMember4}, {@link ThermostatWithRelationsTerrainGeoJsonMember5}, {@link ThermostatWithRelationsTerrainGeoJsonMember6}, {@link ThermostatWithRelationsTerrainGeoJsonMember7}, {@link ThermostatWithRelationsTerrainGeoJsonMember8}, {@link ThermostatWithRelationsTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ThermostatWithRelationsTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember1 thermostatWithRelationsTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember2}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember2 thermostatWithRelationsTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember3}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember3 thermostatWithRelationsTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember4}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember4 thermostatWithRelationsTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember5}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember5 thermostatWithRelationsTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember6}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember6 thermostatWithRelationsTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember7}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember7 thermostatWithRelationsTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember8}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember8 thermostatWithRelationsTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember9}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember9 thermostatWithRelationsTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ThermostatWithRelationsTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static ThermostatWithRelationsTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ThermostatWithRelationsTerrainGeoJson result = new ThermostatWithRelationsTerrainGeoJson();
            result.setThermostatWithRelationsTerrainGeoJsonMember1(new ThermostatWithRelationsTerrainGeoJsonMember1());
            result.setThermostatWithRelationsTerrainGeoJsonMember2(new ThermostatWithRelationsTerrainGeoJsonMember2());
            result.setThermostatWithRelationsTerrainGeoJsonMember3(new ThermostatWithRelationsTerrainGeoJsonMember3());
            result.setThermostatWithRelationsTerrainGeoJsonMember4(new ThermostatWithRelationsTerrainGeoJsonMember4());
            result.setThermostatWithRelationsTerrainGeoJsonMember5(new ThermostatWithRelationsTerrainGeoJsonMember5());
            result.setThermostatWithRelationsTerrainGeoJsonMember6(new ThermostatWithRelationsTerrainGeoJsonMember6());
            result.setThermostatWithRelationsTerrainGeoJsonMember7(new ThermostatWithRelationsTerrainGeoJsonMember7());
            result.setThermostatWithRelationsTerrainGeoJsonMember8(new ThermostatWithRelationsTerrainGeoJsonMember8());
            result.setThermostatWithRelationsTerrainGeoJsonMember9(new ThermostatWithRelationsTerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getThermostatWithRelationsTerrainGeoJsonMember1() != null || this.getThermostatWithRelationsTerrainGeoJsonMember2() != null || this.getThermostatWithRelationsTerrainGeoJsonMember3() != null || this.getThermostatWithRelationsTerrainGeoJsonMember4() != null || this.getThermostatWithRelationsTerrainGeoJsonMember5() != null || this.getThermostatWithRelationsTerrainGeoJsonMember6() != null || this.getThermostatWithRelationsTerrainGeoJsonMember7() != null || this.getThermostatWithRelationsTerrainGeoJsonMember8() != null || this.getThermostatWithRelationsTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getThermostatWithRelationsTerrainGeoJsonMember1(), this.getThermostatWithRelationsTerrainGeoJsonMember2(), this.getThermostatWithRelationsTerrainGeoJsonMember3(), this.getThermostatWithRelationsTerrainGeoJsonMember4(), this.getThermostatWithRelationsTerrainGeoJsonMember5(), this.getThermostatWithRelationsTerrainGeoJsonMember6(), this.getThermostatWithRelationsTerrainGeoJsonMember7(), this.getThermostatWithRelationsTerrainGeoJsonMember8(), this.getThermostatWithRelationsTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember1 getThermostatWithRelationsTerrainGeoJsonMember1() {
            return this.thermostatWithRelationsTerrainGeoJsonMember1;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember2}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember2 getThermostatWithRelationsTerrainGeoJsonMember2() {
            return this.thermostatWithRelationsTerrainGeoJsonMember2;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember3}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember3 getThermostatWithRelationsTerrainGeoJsonMember3() {
            return this.thermostatWithRelationsTerrainGeoJsonMember3;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember4}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember4 getThermostatWithRelationsTerrainGeoJsonMember4() {
            return this.thermostatWithRelationsTerrainGeoJsonMember4;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember5}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember5 getThermostatWithRelationsTerrainGeoJsonMember5() {
            return this.thermostatWithRelationsTerrainGeoJsonMember5;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember6}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember6 getThermostatWithRelationsTerrainGeoJsonMember6() {
            return this.thermostatWithRelationsTerrainGeoJsonMember6;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember7}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember7 getThermostatWithRelationsTerrainGeoJsonMember7() {
            return this.thermostatWithRelationsTerrainGeoJsonMember7;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember8}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember8 getThermostatWithRelationsTerrainGeoJsonMember8() {
            return this.thermostatWithRelationsTerrainGeoJsonMember8;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember9}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember9 getThermostatWithRelationsTerrainGeoJsonMember9() {
            return this.thermostatWithRelationsTerrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getThermostatWithRelationsTerrainGeoJsonMember1(), this.getThermostatWithRelationsTerrainGeoJsonMember2(), this.getThermostatWithRelationsTerrainGeoJsonMember3(), this.getThermostatWithRelationsTerrainGeoJsonMember4(), this.getThermostatWithRelationsTerrainGeoJsonMember5(), this.getThermostatWithRelationsTerrainGeoJsonMember6(), this.getThermostatWithRelationsTerrainGeoJsonMember7(), this.getThermostatWithRelationsTerrainGeoJsonMember8(), this.getThermostatWithRelationsTerrainGeoJsonMember9());
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember1 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember1(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember1 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember2}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember2 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember2(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember2 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember3}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember3 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember3(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember3 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember4}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember4 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember4(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember4 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember5}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember5 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember5(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember5 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember6}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember6 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember6(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember6 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember7}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember7 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember7(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember7 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember8}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember8 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember8(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember8 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember9}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember9 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember9(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember9 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember9 = value;
        }
    }
}
