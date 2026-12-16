package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommentWithRelationsTerrainGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<CommentWithRelationsTerrainGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link CommentWithRelationsTerrainGeoJsonMember1} and sets the default values.
     */
    public CommentWithRelationsTerrainGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommentWithRelationsTerrainGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static CommentWithRelationsTerrainGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommentWithRelationsTerrainGeoJsonMember1();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(CommentWithRelationsTerrainGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<CommentWithRelationsTerrainGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CommentWithRelationsTerrainGeoJsonMember1Geometries> getGeometries() {
        return this.geometries;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("geometries", this.getGeometries());
        writer.writeStringValue("type", this.getType());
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
     * Sets the geometries property value. The geometries property
     * @param value Value to set for the geometries property.
     */
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<CommentWithRelationsTerrainGeoJsonMember1Geometries> value) {
        this.geometries = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1}, {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2}, {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3}, {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4}, {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5}, {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommentWithRelationsTerrainGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         */
        private CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1 commentWithRelationsTerrainGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         */
        private CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2 commentWithRelationsTerrainGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         */
        private CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3 commentWithRelationsTerrainGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         */
        private CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4 commentWithRelationsTerrainGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         */
        private CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5 commentWithRelationsTerrainGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         */
        private CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6 commentWithRelationsTerrainGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static CommentWithRelationsTerrainGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommentWithRelationsTerrainGeoJsonMember1Geometries result = new CommentWithRelationsTerrainGeoJsonMember1Geometries();
            result.setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember1(new CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1());
            result.setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember2(new CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2());
            result.setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember3(new CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3());
            result.setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember4(new CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4());
            result.setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember5(new CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5());
            result.setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember6(new CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1 getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember1() {
            return this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2 getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember2() {
            return this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3 getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember3() {
            return this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4 getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember4() {
            return this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5 getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember5() {
            return this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         * @return a {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6 getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember6() {
            return this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember6;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember1() != null || this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember2() != null || this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember3() != null || this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember4() != null || this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember5() != null || this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember1(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember2(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember3(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember4(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember5(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember1(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember2(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember3(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember4(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember5(), this.getCommentWithRelationsTerrainGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember1_geometriesMember1 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember1GeometriesMember1 value) {
            this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember1_geometriesMember2 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember1GeometriesMember2 value) {
            this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember1_geometriesMember3 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember1GeometriesMember3 value) {
            this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember1_geometriesMember4 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember1GeometriesMember4 value) {
            this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember1_geometriesMember5 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember1GeometriesMember5 value) {
            this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the CommentWithRelations_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the CommentWithRelations_terrain_geoJsonMember1_geometriesMember6 property.
         */
        public void setCommentWithRelationsTerrainGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final CommentWithRelationsTerrainGeoJsonMember1GeometriesMember6 value) {
            this.commentWithRelationsTerrainGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
