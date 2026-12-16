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
public class TerrainGeoJsonMember8GeometryMember7 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainGeoJsonMember8GeometryMember7Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainGeoJsonMember8GeometryMember7} and sets the default values.
     */
    public TerrainGeoJsonMember8GeometryMember7() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainGeoJsonMember8GeometryMember7}
     */
    @jakarta.annotation.Nonnull
    public static TerrainGeoJsonMember8GeometryMember7 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainGeoJsonMember8GeometryMember7();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainGeoJsonMember8GeometryMember7Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainGeoJsonMember8GeometryMember7Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainGeoJsonMember8GeometryMember7Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainGeoJsonMember8GeometryMember7Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember1}, {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember2}, {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember3}, {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember4}, {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember5}, {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainGeoJsonMember8GeometryMember7Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         */
        private TerrainGeoJsonMember8GeometryMember7GeometriesMember1 terrainGeoJsonMember8GeometryMember7GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         */
        private TerrainGeoJsonMember8GeometryMember7GeometriesMember2 terrainGeoJsonMember8GeometryMember7GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         */
        private TerrainGeoJsonMember8GeometryMember7GeometriesMember3 terrainGeoJsonMember8GeometryMember7GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         */
        private TerrainGeoJsonMember8GeometryMember7GeometriesMember4 terrainGeoJsonMember8GeometryMember7GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         */
        private TerrainGeoJsonMember8GeometryMember7GeometriesMember5 terrainGeoJsonMember8GeometryMember7GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         */
        private TerrainGeoJsonMember8GeometryMember7GeometriesMember6 terrainGeoJsonMember8GeometryMember7GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainGeoJsonMember8GeometryMember7Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainGeoJsonMember8GeometryMember7Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainGeoJsonMember8GeometryMember7Geometries result = new TerrainGeoJsonMember8GeometryMember7Geometries();
            result.setTerrainGeoJsonMember8GeometryMember7GeometriesMember1(new TerrainGeoJsonMember8GeometryMember7GeometriesMember1());
            result.setTerrainGeoJsonMember8GeometryMember7GeometriesMember2(new TerrainGeoJsonMember8GeometryMember7GeometriesMember2());
            result.setTerrainGeoJsonMember8GeometryMember7GeometriesMember3(new TerrainGeoJsonMember8GeometryMember7GeometriesMember3());
            result.setTerrainGeoJsonMember8GeometryMember7GeometriesMember4(new TerrainGeoJsonMember8GeometryMember7GeometriesMember4());
            result.setTerrainGeoJsonMember8GeometryMember7GeometriesMember5(new TerrainGeoJsonMember8GeometryMember7GeometriesMember5());
            result.setTerrainGeoJsonMember8GeometryMember7GeometriesMember6(new TerrainGeoJsonMember8GeometryMember7GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember1() != null || this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember2() != null || this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember3() != null || this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember4() != null || this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember5() != null || this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember1(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember2(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember3(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember4(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember5(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Terrain_geoJsonMember8_geometryMember7_geometriesMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         * @return a {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember8GeometryMember7GeometriesMember1 getTerrainGeoJsonMember8GeometryMember7GeometriesMember1() {
            return this.terrainGeoJsonMember8GeometryMember7GeometriesMember1;
        }
        /**
         * Gets the Terrain_geoJsonMember8_geometryMember7_geometriesMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         * @return a {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember8GeometryMember7GeometriesMember2 getTerrainGeoJsonMember8GeometryMember7GeometriesMember2() {
            return this.terrainGeoJsonMember8GeometryMember7GeometriesMember2;
        }
        /**
         * Gets the Terrain_geoJsonMember8_geometryMember7_geometriesMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         * @return a {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember8GeometryMember7GeometriesMember3 getTerrainGeoJsonMember8GeometryMember7GeometriesMember3() {
            return this.terrainGeoJsonMember8GeometryMember7GeometriesMember3;
        }
        /**
         * Gets the Terrain_geoJsonMember8_geometryMember7_geometriesMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         * @return a {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember8GeometryMember7GeometriesMember4 getTerrainGeoJsonMember8GeometryMember7GeometriesMember4() {
            return this.terrainGeoJsonMember8GeometryMember7GeometriesMember4;
        }
        /**
         * Gets the Terrain_geoJsonMember8_geometryMember7_geometriesMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         * @return a {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember8GeometryMember7GeometriesMember5 getTerrainGeoJsonMember8GeometryMember7GeometriesMember5() {
            return this.terrainGeoJsonMember8GeometryMember7GeometriesMember5;
        }
        /**
         * Gets the Terrain_geoJsonMember8_geometryMember7_geometriesMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         * @return a {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember8GeometryMember7GeometriesMember6 getTerrainGeoJsonMember8GeometryMember7GeometriesMember6() {
            return this.terrainGeoJsonMember8GeometryMember7GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember1(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember2(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember3(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember4(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember5(), this.getTerrainGeoJsonMember8GeometryMember7GeometriesMember6());
        }
        /**
         * Sets the Terrain_geoJsonMember8_geometryMember7_geometriesMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         * @param value Value to set for the Terrain_geoJsonMember8_geometryMember7_geometriesMember1 property.
         */
        public void setTerrainGeoJsonMember8GeometryMember7GeometriesMember1(@jakarta.annotation.Nullable final TerrainGeoJsonMember8GeometryMember7GeometriesMember1 value) {
            this.terrainGeoJsonMember8GeometryMember7GeometriesMember1 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember8_geometryMember7_geometriesMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         * @param value Value to set for the Terrain_geoJsonMember8_geometryMember7_geometriesMember2 property.
         */
        public void setTerrainGeoJsonMember8GeometryMember7GeometriesMember2(@jakarta.annotation.Nullable final TerrainGeoJsonMember8GeometryMember7GeometriesMember2 value) {
            this.terrainGeoJsonMember8GeometryMember7GeometriesMember2 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember8_geometryMember7_geometriesMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         * @param value Value to set for the Terrain_geoJsonMember8_geometryMember7_geometriesMember3 property.
         */
        public void setTerrainGeoJsonMember8GeometryMember7GeometriesMember3(@jakarta.annotation.Nullable final TerrainGeoJsonMember8GeometryMember7GeometriesMember3 value) {
            this.terrainGeoJsonMember8GeometryMember7GeometriesMember3 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember8_geometryMember7_geometriesMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         * @param value Value to set for the Terrain_geoJsonMember8_geometryMember7_geometriesMember4 property.
         */
        public void setTerrainGeoJsonMember8GeometryMember7GeometriesMember4(@jakarta.annotation.Nullable final TerrainGeoJsonMember8GeometryMember7GeometriesMember4 value) {
            this.terrainGeoJsonMember8GeometryMember7GeometriesMember4 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember8_geometryMember7_geometriesMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         * @param value Value to set for the Terrain_geoJsonMember8_geometryMember7_geometriesMember5 property.
         */
        public void setTerrainGeoJsonMember8GeometryMember7GeometriesMember5(@jakarta.annotation.Nullable final TerrainGeoJsonMember8GeometryMember7GeometriesMember5 value) {
            this.terrainGeoJsonMember8GeometryMember7GeometriesMember5 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember8_geometryMember7_geometriesMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         * @param value Value to set for the Terrain_geoJsonMember8_geometryMember7_geometriesMember6 property.
         */
        public void setTerrainGeoJsonMember8GeometryMember7GeometriesMember6(@jakarta.annotation.Nullable final TerrainGeoJsonMember8GeometryMember7GeometriesMember6 value) {
            this.terrainGeoJsonMember8GeometryMember7GeometriesMember6 = value;
        }
    }
}
