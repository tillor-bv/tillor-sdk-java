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
public class CommentWithRelationsTerrain implements AdditionalDataHolder, Parsable {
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
    private CommentWithRelationsTerrainGeoJson geoJson;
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
     * Instantiates a new {@link CommentWithRelationsTerrain} and sets the default values.
     */
    public CommentWithRelationsTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommentWithRelationsTerrain}
     */
    @jakarta.annotation.Nonnull
    public static CommentWithRelationsTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommentWithRelationsTerrain();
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
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(CommentWithRelationsTerrainGeoJson::createFromDiscriminatorValue)); });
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
     * @return a {@link CommentWithRelationsTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public CommentWithRelationsTerrainGeoJson getGeoJson() {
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
    public void setGeoJson(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJson value) {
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
     * Composed type wrapper for classes {@link CommentWithRelationsTerrainGeoJsonMember1}, {@link CommentWithRelationsTerrainGeoJsonMember2}, {@link CommentWithRelationsTerrainGeoJsonMember3}, {@link CommentWithRelationsTerrainGeoJsonMember4}, {@link CommentWithRelationsTerrainGeoJsonMember5}, {@link CommentWithRelationsTerrainGeoJsonMember6}, {@link CommentWithRelationsTerrainGeoJsonMember7}, {@link CommentWithRelationsTerrainGeoJsonMember8}, {@link CommentWithRelationsTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommentWithRelationsTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1}
         */
        private CommentWithRelationsTerrainGeoJsonMember1 commentWithRelationsTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember2}
         */
        private CommentWithRelationsTerrainGeoJsonMember2 commentWithRelationsTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember3}
         */
        private CommentWithRelationsTerrainGeoJsonMember3 commentWithRelationsTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember4}
         */
        private CommentWithRelationsTerrainGeoJsonMember4 commentWithRelationsTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember5}
         */
        private CommentWithRelationsTerrainGeoJsonMember5 commentWithRelationsTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember6}
         */
        private CommentWithRelationsTerrainGeoJsonMember6 commentWithRelationsTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember7}
         */
        private CommentWithRelationsTerrainGeoJsonMember7 commentWithRelationsTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember8}
         */
        private CommentWithRelationsTerrainGeoJsonMember8 commentWithRelationsTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember9}
         */
        private CommentWithRelationsTerrainGeoJsonMember9 commentWithRelationsTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommentWithRelationsTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static CommentWithRelationsTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommentWithRelationsTerrainGeoJson result = new CommentWithRelationsTerrainGeoJson();
            result.setCommentWithRelationsTerrainGeoJsonMember1(new CommentWithRelationsTerrainGeoJsonMember1());
            result.setCommentWithRelationsTerrainGeoJsonMember2(new CommentWithRelationsTerrainGeoJsonMember2());
            result.setCommentWithRelationsTerrainGeoJsonMember3(new CommentWithRelationsTerrainGeoJsonMember3());
            result.setCommentWithRelationsTerrainGeoJsonMember4(new CommentWithRelationsTerrainGeoJsonMember4());
            result.setCommentWithRelationsTerrainGeoJsonMember5(new CommentWithRelationsTerrainGeoJsonMember5());
            result.setCommentWithRelationsTerrainGeoJsonMember6(new CommentWithRelationsTerrainGeoJsonMember6());
            result.setCommentWithRelationsTerrainGeoJsonMember7(new CommentWithRelationsTerrainGeoJsonMember7());
            result.setCommentWithRelationsTerrainGeoJsonMember8(new CommentWithRelationsTerrainGeoJsonMember8());
            result.setCommentWithRelationsTerrainGeoJsonMember9(new CommentWithRelationsTerrainGeoJsonMember9());
            return result;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember1 getCommentWithRelationsTerrainGeoJsonMember1() {
            return this.commentWithRelationsTerrainGeoJsonMember1;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember2}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember2 getCommentWithRelationsTerrainGeoJsonMember2() {
            return this.commentWithRelationsTerrainGeoJsonMember2;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember3}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember3 getCommentWithRelationsTerrainGeoJsonMember3() {
            return this.commentWithRelationsTerrainGeoJsonMember3;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember4}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember4 getCommentWithRelationsTerrainGeoJsonMember4() {
            return this.commentWithRelationsTerrainGeoJsonMember4;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember5}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember5 getCommentWithRelationsTerrainGeoJsonMember5() {
            return this.commentWithRelationsTerrainGeoJsonMember5;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember6}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember6 getCommentWithRelationsTerrainGeoJsonMember6() {
            return this.commentWithRelationsTerrainGeoJsonMember6;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember7}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember7 getCommentWithRelationsTerrainGeoJsonMember7() {
            return this.commentWithRelationsTerrainGeoJsonMember7;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember8}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember8 getCommentWithRelationsTerrainGeoJsonMember8() {
            return this.commentWithRelationsTerrainGeoJsonMember8;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember9}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember9 getCommentWithRelationsTerrainGeoJsonMember9() {
            return this.commentWithRelationsTerrainGeoJsonMember9;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommentWithRelationsTerrainGeoJsonMember1() != null || this.getCommentWithRelationsTerrainGeoJsonMember2() != null || this.getCommentWithRelationsTerrainGeoJsonMember3() != null || this.getCommentWithRelationsTerrainGeoJsonMember4() != null || this.getCommentWithRelationsTerrainGeoJsonMember5() != null || this.getCommentWithRelationsTerrainGeoJsonMember6() != null || this.getCommentWithRelationsTerrainGeoJsonMember7() != null || this.getCommentWithRelationsTerrainGeoJsonMember8() != null || this.getCommentWithRelationsTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommentWithRelationsTerrainGeoJsonMember1(), this.getCommentWithRelationsTerrainGeoJsonMember2(), this.getCommentWithRelationsTerrainGeoJsonMember3(), this.getCommentWithRelationsTerrainGeoJsonMember4(), this.getCommentWithRelationsTerrainGeoJsonMember5(), this.getCommentWithRelationsTerrainGeoJsonMember6(), this.getCommentWithRelationsTerrainGeoJsonMember7(), this.getCommentWithRelationsTerrainGeoJsonMember8(), this.getCommentWithRelationsTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCommentWithRelationsTerrainGeoJsonMember1(), this.getCommentWithRelationsTerrainGeoJsonMember2(), this.getCommentWithRelationsTerrainGeoJsonMember3(), this.getCommentWithRelationsTerrainGeoJsonMember4(), this.getCommentWithRelationsTerrainGeoJsonMember5(), this.getCommentWithRelationsTerrainGeoJsonMember6(), this.getCommentWithRelationsTerrainGeoJsonMember7(), this.getCommentWithRelationsTerrainGeoJsonMember8(), this.getCommentWithRelationsTerrainGeoJsonMember9());
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember1 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember1 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember1(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember1 value) {
            this.commentWithRelationsTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember2 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember2}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember2 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember2(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember2 value) {
            this.commentWithRelationsTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember3 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember3}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember3 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember3(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember3 value) {
            this.commentWithRelationsTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember4 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember4}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember4 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember4(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember4 value) {
            this.commentWithRelationsTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember5 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember5}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember5 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember5(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember5 value) {
            this.commentWithRelationsTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember6 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember6}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember6 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember6(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember6 value) {
            this.commentWithRelationsTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember7 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember7}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember7 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember7(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember7 value) {
            this.commentWithRelationsTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember8 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember8}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember8 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember8(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember8 value) {
            this.commentWithRelationsTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember9 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember9}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember9 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember9(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember9 value) {
            this.commentWithRelationsTerrainGeoJsonMember9 = value;
        }
    }
}
