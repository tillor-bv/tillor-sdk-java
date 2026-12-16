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
public class MeterCabinetWithRelationsTerrain implements AdditionalDataHolder, Parsable {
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
    private MeterCabinetWithRelationsTerrainGeoJson geoJson;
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
     * Instantiates a new {@link MeterCabinetWithRelationsTerrain} and sets the default values.
     */
    public MeterCabinetWithRelationsTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeterCabinetWithRelationsTerrain}
     */
    @jakarta.annotation.Nonnull
    public static MeterCabinetWithRelationsTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeterCabinetWithRelationsTerrain();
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
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(MeterCabinetWithRelationsTerrainGeoJson::createFromDiscriminatorValue)); });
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
     * @return a {@link MeterCabinetWithRelationsTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public MeterCabinetWithRelationsTerrainGeoJson getGeoJson() {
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
    public void setGeoJson(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJson value) {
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
     * Composed type wrapper for classes {@link MeterCabinetWithRelationsTerrainGeoJsonMember1}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember2}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember3}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember4}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember5}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember6}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember7}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember8}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeterCabinetWithRelationsTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember1 meterCabinetWithRelationsTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember2}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember2 meterCabinetWithRelationsTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember3}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember3 meterCabinetWithRelationsTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember4}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember4 meterCabinetWithRelationsTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember5}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember5 meterCabinetWithRelationsTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember6}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember6 meterCabinetWithRelationsTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember7 meterCabinetWithRelationsTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember8}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember8 meterCabinetWithRelationsTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember9}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember9 meterCabinetWithRelationsTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static MeterCabinetWithRelationsTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeterCabinetWithRelationsTerrainGeoJson result = new MeterCabinetWithRelationsTerrainGeoJson();
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember1(new MeterCabinetWithRelationsTerrainGeoJsonMember1());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember2(new MeterCabinetWithRelationsTerrainGeoJsonMember2());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember3(new MeterCabinetWithRelationsTerrainGeoJsonMember3());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember4(new MeterCabinetWithRelationsTerrainGeoJsonMember4());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember5(new MeterCabinetWithRelationsTerrainGeoJsonMember5());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember6(new MeterCabinetWithRelationsTerrainGeoJsonMember6());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember7(new MeterCabinetWithRelationsTerrainGeoJsonMember7());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember8(new MeterCabinetWithRelationsTerrainGeoJsonMember8());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember9(new MeterCabinetWithRelationsTerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeterCabinetWithRelationsTerrainGeoJsonMember1() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember2() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember3() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember4() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember5() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember6() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember7() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember8() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeterCabinetWithRelationsTerrainGeoJsonMember1(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember2(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember3(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember4(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember5(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember6(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember8(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember1 getMeterCabinetWithRelationsTerrainGeoJsonMember1() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember1;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember2}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember2 getMeterCabinetWithRelationsTerrainGeoJsonMember2() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember2;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember3}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember3 getMeterCabinetWithRelationsTerrainGeoJsonMember3() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember3;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember4}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember4 getMeterCabinetWithRelationsTerrainGeoJsonMember4() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember4;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember5}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember5 getMeterCabinetWithRelationsTerrainGeoJsonMember5() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember5;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember6}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember6 getMeterCabinetWithRelationsTerrainGeoJsonMember6() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember6;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember7 getMeterCabinetWithRelationsTerrainGeoJsonMember7() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember7;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember8}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember8 getMeterCabinetWithRelationsTerrainGeoJsonMember8() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember8;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember9}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember9 getMeterCabinetWithRelationsTerrainGeoJsonMember9() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getMeterCabinetWithRelationsTerrainGeoJsonMember1(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember2(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember3(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember4(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember5(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember6(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember8(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember9());
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember1 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember1(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember1 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember2}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember2 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember2(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember2 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember3}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember3 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember3(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember3 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember4}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember4 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember4(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember4 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember5}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember5 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember5(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember5 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember6}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember6 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember6(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember6 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember7 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember7(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember7 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember8}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember8 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember8(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember8 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember9}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember9 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember9(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember9 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember9 = value;
        }
    }
}
