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
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Terrain implements AdditionalDataHolder, Parsable {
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
    private TerrainGeoJson geoJson;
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
     * Instantiates a new {@link Terrain} and sets the default values.
     */
    public Terrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Terrain}
     */
    @jakarta.annotation.Nonnull
    public static Terrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Terrain();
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
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(TerrainGeoJson::createFromDiscriminatorValue)); });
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
     * @return a {@link TerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public TerrainGeoJson getGeoJson() {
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
    public void setGeoJson(@jakarta.annotation.Nullable final TerrainGeoJson value) {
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
     * Composed type wrapper for classes {@link TerrainGeoJsonMember1}, {@link TerrainGeoJsonMember2}, {@link TerrainGeoJsonMember3}, {@link TerrainGeoJsonMember4}, {@link TerrainGeoJsonMember5}, {@link TerrainGeoJsonMember6}, {@link TerrainGeoJsonMember7}, {@link TerrainGeoJsonMember8}, {@link TerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember1}
         */
        private TerrainGeoJsonMember1 terrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember2}
         */
        private TerrainGeoJsonMember2 terrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember3}
         */
        private TerrainGeoJsonMember3 terrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember4}
         */
        private TerrainGeoJsonMember4 terrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember5}
         */
        private TerrainGeoJsonMember5 terrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember6}
         */
        private TerrainGeoJsonMember6 terrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember7}
         */
        private TerrainGeoJsonMember7 terrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember8}
         */
        private TerrainGeoJsonMember8 terrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9}
         */
        private TerrainGeoJsonMember9 terrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static TerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainGeoJson result = new TerrainGeoJson();
            result.setTerrainGeoJsonMember1(new TerrainGeoJsonMember1());
            result.setTerrainGeoJsonMember2(new TerrainGeoJsonMember2());
            result.setTerrainGeoJsonMember3(new TerrainGeoJsonMember3());
            result.setTerrainGeoJsonMember4(new TerrainGeoJsonMember4());
            result.setTerrainGeoJsonMember5(new TerrainGeoJsonMember5());
            result.setTerrainGeoJsonMember6(new TerrainGeoJsonMember6());
            result.setTerrainGeoJsonMember7(new TerrainGeoJsonMember7());
            result.setTerrainGeoJsonMember8(new TerrainGeoJsonMember8());
            result.setTerrainGeoJsonMember9(new TerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainGeoJsonMember1() != null || this.getTerrainGeoJsonMember2() != null || this.getTerrainGeoJsonMember3() != null || this.getTerrainGeoJsonMember4() != null || this.getTerrainGeoJsonMember5() != null || this.getTerrainGeoJsonMember6() != null || this.getTerrainGeoJsonMember7() != null || this.getTerrainGeoJsonMember8() != null || this.getTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainGeoJsonMember1(), this.getTerrainGeoJsonMember2(), this.getTerrainGeoJsonMember3(), this.getTerrainGeoJsonMember4(), this.getTerrainGeoJsonMember5(), this.getTerrainGeoJsonMember6(), this.getTerrainGeoJsonMember7(), this.getTerrainGeoJsonMember8(), this.getTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Terrain_geoJsonMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember1}
         * @return a {@link TerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember1 getTerrainGeoJsonMember1() {
            return this.terrainGeoJsonMember1;
        }
        /**
         * Gets the Terrain_geoJsonMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember2}
         * @return a {@link TerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember2 getTerrainGeoJsonMember2() {
            return this.terrainGeoJsonMember2;
        }
        /**
         * Gets the Terrain_geoJsonMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember3}
         * @return a {@link TerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember3 getTerrainGeoJsonMember3() {
            return this.terrainGeoJsonMember3;
        }
        /**
         * Gets the Terrain_geoJsonMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember4}
         * @return a {@link TerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember4 getTerrainGeoJsonMember4() {
            return this.terrainGeoJsonMember4;
        }
        /**
         * Gets the Terrain_geoJsonMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember5}
         * @return a {@link TerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember5 getTerrainGeoJsonMember5() {
            return this.terrainGeoJsonMember5;
        }
        /**
         * Gets the Terrain_geoJsonMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember6}
         * @return a {@link TerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember6 getTerrainGeoJsonMember6() {
            return this.terrainGeoJsonMember6;
        }
        /**
         * Gets the Terrain_geoJsonMember7 property value. Composed type representation for type {@link TerrainGeoJsonMember7}
         * @return a {@link TerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember7 getTerrainGeoJsonMember7() {
            return this.terrainGeoJsonMember7;
        }
        /**
         * Gets the Terrain_geoJsonMember8 property value. Composed type representation for type {@link TerrainGeoJsonMember8}
         * @return a {@link TerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember8 getTerrainGeoJsonMember8() {
            return this.terrainGeoJsonMember8;
        }
        /**
         * Gets the Terrain_geoJsonMember9 property value. Composed type representation for type {@link TerrainGeoJsonMember9}
         * @return a {@link TerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9 getTerrainGeoJsonMember9() {
            return this.terrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainGeoJsonMember1(), this.getTerrainGeoJsonMember2(), this.getTerrainGeoJsonMember3(), this.getTerrainGeoJsonMember4(), this.getTerrainGeoJsonMember5(), this.getTerrainGeoJsonMember6(), this.getTerrainGeoJsonMember7(), this.getTerrainGeoJsonMember8(), this.getTerrainGeoJsonMember9());
        }
        /**
         * Sets the Terrain_geoJsonMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember1}
         * @param value Value to set for the Terrain_geoJsonMember1 property.
         */
        public void setTerrainGeoJsonMember1(@jakarta.annotation.Nullable final TerrainGeoJsonMember1 value) {
            this.terrainGeoJsonMember1 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember2}
         * @param value Value to set for the Terrain_geoJsonMember2 property.
         */
        public void setTerrainGeoJsonMember2(@jakarta.annotation.Nullable final TerrainGeoJsonMember2 value) {
            this.terrainGeoJsonMember2 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember3}
         * @param value Value to set for the Terrain_geoJsonMember3 property.
         */
        public void setTerrainGeoJsonMember3(@jakarta.annotation.Nullable final TerrainGeoJsonMember3 value) {
            this.terrainGeoJsonMember3 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember4}
         * @param value Value to set for the Terrain_geoJsonMember4 property.
         */
        public void setTerrainGeoJsonMember4(@jakarta.annotation.Nullable final TerrainGeoJsonMember4 value) {
            this.terrainGeoJsonMember4 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember5}
         * @param value Value to set for the Terrain_geoJsonMember5 property.
         */
        public void setTerrainGeoJsonMember5(@jakarta.annotation.Nullable final TerrainGeoJsonMember5 value) {
            this.terrainGeoJsonMember5 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember6}
         * @param value Value to set for the Terrain_geoJsonMember6 property.
         */
        public void setTerrainGeoJsonMember6(@jakarta.annotation.Nullable final TerrainGeoJsonMember6 value) {
            this.terrainGeoJsonMember6 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember7 property value. Composed type representation for type {@link TerrainGeoJsonMember7}
         * @param value Value to set for the Terrain_geoJsonMember7 property.
         */
        public void setTerrainGeoJsonMember7(@jakarta.annotation.Nullable final TerrainGeoJsonMember7 value) {
            this.terrainGeoJsonMember7 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember8 property value. Composed type representation for type {@link TerrainGeoJsonMember8}
         * @param value Value to set for the Terrain_geoJsonMember8 property.
         */
        public void setTerrainGeoJsonMember8(@jakarta.annotation.Nullable final TerrainGeoJsonMember8 value) {
            this.terrainGeoJsonMember8 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember9 property value. Composed type representation for type {@link TerrainGeoJsonMember9}
         * @param value Value to set for the Terrain_geoJsonMember9 property.
         */
        public void setTerrainGeoJsonMember9(@jakarta.annotation.Nullable final TerrainGeoJsonMember9 value) {
            this.terrainGeoJsonMember9 = value;
        }
    }
}
