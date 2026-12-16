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
public class TerrainGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainGeoJsonMember1} and sets the default values.
     */
    public TerrainGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static TerrainGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainGeoJsonMember1GeometriesMember1}, {@link TerrainGeoJsonMember1GeometriesMember2}, {@link TerrainGeoJsonMember1GeometriesMember3}, {@link TerrainGeoJsonMember1GeometriesMember4}, {@link TerrainGeoJsonMember1GeometriesMember5}, {@link TerrainGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember1}
         */
        private TerrainGeoJsonMember1GeometriesMember1 terrainGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember2}
         */
        private TerrainGeoJsonMember1GeometriesMember2 terrainGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember3}
         */
        private TerrainGeoJsonMember1GeometriesMember3 terrainGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember4}
         */
        private TerrainGeoJsonMember1GeometriesMember4 terrainGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember5}
         */
        private TerrainGeoJsonMember1GeometriesMember5 terrainGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember6}
         */
        private TerrainGeoJsonMember1GeometriesMember6 terrainGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainGeoJsonMember1Geometries result = new TerrainGeoJsonMember1Geometries();
            result.setTerrainGeoJsonMember1GeometriesMember1(new TerrainGeoJsonMember1GeometriesMember1());
            result.setTerrainGeoJsonMember1GeometriesMember2(new TerrainGeoJsonMember1GeometriesMember2());
            result.setTerrainGeoJsonMember1GeometriesMember3(new TerrainGeoJsonMember1GeometriesMember3());
            result.setTerrainGeoJsonMember1GeometriesMember4(new TerrainGeoJsonMember1GeometriesMember4());
            result.setTerrainGeoJsonMember1GeometriesMember5(new TerrainGeoJsonMember1GeometriesMember5());
            result.setTerrainGeoJsonMember1GeometriesMember6(new TerrainGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainGeoJsonMember1GeometriesMember1() != null || this.getTerrainGeoJsonMember1GeometriesMember2() != null || this.getTerrainGeoJsonMember1GeometriesMember3() != null || this.getTerrainGeoJsonMember1GeometriesMember4() != null || this.getTerrainGeoJsonMember1GeometriesMember5() != null || this.getTerrainGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainGeoJsonMember1GeometriesMember1(), this.getTerrainGeoJsonMember1GeometriesMember2(), this.getTerrainGeoJsonMember1GeometriesMember3(), this.getTerrainGeoJsonMember1GeometriesMember4(), this.getTerrainGeoJsonMember1GeometriesMember5(), this.getTerrainGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember1}
         * @return a {@link TerrainGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember1GeometriesMember1 getTerrainGeoJsonMember1GeometriesMember1() {
            return this.terrainGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the Terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember2}
         * @return a {@link TerrainGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember1GeometriesMember2 getTerrainGeoJsonMember1GeometriesMember2() {
            return this.terrainGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the Terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember3}
         * @return a {@link TerrainGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember1GeometriesMember3 getTerrainGeoJsonMember1GeometriesMember3() {
            return this.terrainGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the Terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember4}
         * @return a {@link TerrainGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember1GeometriesMember4 getTerrainGeoJsonMember1GeometriesMember4() {
            return this.terrainGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the Terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember5}
         * @return a {@link TerrainGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember1GeometriesMember5 getTerrainGeoJsonMember1GeometriesMember5() {
            return this.terrainGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the Terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember6}
         * @return a {@link TerrainGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember1GeometriesMember6 getTerrainGeoJsonMember1GeometriesMember6() {
            return this.terrainGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainGeoJsonMember1GeometriesMember1(), this.getTerrainGeoJsonMember1GeometriesMember2(), this.getTerrainGeoJsonMember1GeometriesMember3(), this.getTerrainGeoJsonMember1GeometriesMember4(), this.getTerrainGeoJsonMember1GeometriesMember5(), this.getTerrainGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the Terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the Terrain_geoJsonMember1_geometriesMember1 property.
         */
        public void setTerrainGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final TerrainGeoJsonMember1GeometriesMember1 value) {
            this.terrainGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the Terrain_geoJsonMember1_geometriesMember2 property.
         */
        public void setTerrainGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final TerrainGeoJsonMember1GeometriesMember2 value) {
            this.terrainGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the Terrain_geoJsonMember1_geometriesMember3 property.
         */
        public void setTerrainGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final TerrainGeoJsonMember1GeometriesMember3 value) {
            this.terrainGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the Terrain_geoJsonMember1_geometriesMember4 property.
         */
        public void setTerrainGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final TerrainGeoJsonMember1GeometriesMember4 value) {
            this.terrainGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the Terrain_geoJsonMember1_geometriesMember5 property.
         */
        public void setTerrainGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final TerrainGeoJsonMember1GeometriesMember5 value) {
            this.terrainGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the Terrain_geoJsonMember1_geometriesMember6 property.
         */
        public void setTerrainGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final TerrainGeoJsonMember1GeometriesMember6 value) {
            this.terrainGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
