package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainGeoJsonMember9Features implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometry property
     */
    private TerrainGeoJsonMember9FeaturesGeometry geometry;
    /**
     * The id property
     */
    private TerrainGeoJsonMember9FeaturesId id;
    /**
     * The properties property
     */
    private Object properties;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainGeoJsonMember9Features} and sets the default values.
     */
    public TerrainGeoJsonMember9Features() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainGeoJsonMember9Features}
     */
    @jakarta.annotation.Nonnull
    public static TerrainGeoJsonMember9Features createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainGeoJsonMember9Features();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("geometry", (n) -> { this.setGeometry(n.getObjectValue(TerrainGeoJsonMember9FeaturesGeometry::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(TerrainGeoJsonMember9FeaturesId::createFromDiscriminatorValue)); });
        deserializerMap.put("properties", (n) -> { this.setProperties(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometry property value. The geometry property
     * @return a {@link TerrainGeoJsonMember9FeaturesGeometry}
     */
    @jakarta.annotation.Nullable
    public TerrainGeoJsonMember9FeaturesGeometry getGeometry() {
        return this.geometry;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link TerrainGeoJsonMember9FeaturesId}
     */
    @jakarta.annotation.Nullable
    public TerrainGeoJsonMember9FeaturesId getId() {
        return this.id;
    }
    /**
     * Gets the properties property value. The properties property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getProperties() {
        return this.properties;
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
        writer.writeObjectValue("geometry", this.getGeometry());
        writer.writeObjectValue("id", this.getId());
        writer.writeObjectValue("properties", eu.tillor.sdk.internal.Json.toNode(this.getProperties()));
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
     * Sets the geometry property value. The geometry property
     * @param value Value to set for the geometry property.
     */
    public void setGeometry(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometry value) {
        this.geometry = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesId value) {
        this.id = value;
    }
    /**
     * Sets the properties property value. The properties property
     * @param value Value to set for the properties property.
     */
    public void setProperties(@jakarta.annotation.Nullable final Object value) {
        this.properties = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link TerrainGeoJsonMember9FeaturesGeometryMember1}, {@link TerrainGeoJsonMember9FeaturesGeometryMember2}, {@link TerrainGeoJsonMember9FeaturesGeometryMember3}, {@link TerrainGeoJsonMember9FeaturesGeometryMember4}, {@link TerrainGeoJsonMember9FeaturesGeometryMember5}, {@link TerrainGeoJsonMember9FeaturesGeometryMember6}, {@link TerrainGeoJsonMember9FeaturesGeometryMember7}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainGeoJsonMember9FeaturesGeometry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember1}
         */
        private TerrainGeoJsonMember9FeaturesGeometryMember1 terrainGeoJsonMember9FeaturesGeometryMember1;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember2}
         */
        private TerrainGeoJsonMember9FeaturesGeometryMember2 terrainGeoJsonMember9FeaturesGeometryMember2;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember3}
         */
        private TerrainGeoJsonMember9FeaturesGeometryMember3 terrainGeoJsonMember9FeaturesGeometryMember3;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember4}
         */
        private TerrainGeoJsonMember9FeaturesGeometryMember4 terrainGeoJsonMember9FeaturesGeometryMember4;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember5}
         */
        private TerrainGeoJsonMember9FeaturesGeometryMember5 terrainGeoJsonMember9FeaturesGeometryMember5;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember6}
         */
        private TerrainGeoJsonMember9FeaturesGeometryMember6 terrainGeoJsonMember9FeaturesGeometryMember6;
        /**
         * Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember7}
         */
        private TerrainGeoJsonMember9FeaturesGeometryMember7 terrainGeoJsonMember9FeaturesGeometryMember7;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometry}
         */
        @jakarta.annotation.Nonnull
        public static TerrainGeoJsonMember9FeaturesGeometry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainGeoJsonMember9FeaturesGeometry result = new TerrainGeoJsonMember9FeaturesGeometry();
            result.setTerrainGeoJsonMember9FeaturesGeometryMember1(new TerrainGeoJsonMember9FeaturesGeometryMember1());
            result.setTerrainGeoJsonMember9FeaturesGeometryMember2(new TerrainGeoJsonMember9FeaturesGeometryMember2());
            result.setTerrainGeoJsonMember9FeaturesGeometryMember3(new TerrainGeoJsonMember9FeaturesGeometryMember3());
            result.setTerrainGeoJsonMember9FeaturesGeometryMember4(new TerrainGeoJsonMember9FeaturesGeometryMember4());
            result.setTerrainGeoJsonMember9FeaturesGeometryMember5(new TerrainGeoJsonMember9FeaturesGeometryMember5());
            result.setTerrainGeoJsonMember9FeaturesGeometryMember6(new TerrainGeoJsonMember9FeaturesGeometryMember6());
            result.setTerrainGeoJsonMember9FeaturesGeometryMember7(new TerrainGeoJsonMember9FeaturesGeometryMember7());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainGeoJsonMember9FeaturesGeometryMember1() != null || this.getTerrainGeoJsonMember9FeaturesGeometryMember2() != null || this.getTerrainGeoJsonMember9FeaturesGeometryMember3() != null || this.getTerrainGeoJsonMember9FeaturesGeometryMember4() != null || this.getTerrainGeoJsonMember9FeaturesGeometryMember5() != null || this.getTerrainGeoJsonMember9FeaturesGeometryMember6() != null || this.getTerrainGeoJsonMember9FeaturesGeometryMember7() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainGeoJsonMember9FeaturesGeometryMember1(), this.getTerrainGeoJsonMember9FeaturesGeometryMember2(), this.getTerrainGeoJsonMember9FeaturesGeometryMember3(), this.getTerrainGeoJsonMember9FeaturesGeometryMember4(), this.getTerrainGeoJsonMember9FeaturesGeometryMember5(), this.getTerrainGeoJsonMember9FeaturesGeometryMember6(), this.getTerrainGeoJsonMember9FeaturesGeometryMember7());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Terrain_geoJsonMember9_features_geometryMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember1}
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometryMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9FeaturesGeometryMember1 getTerrainGeoJsonMember9FeaturesGeometryMember1() {
            return this.terrainGeoJsonMember9FeaturesGeometryMember1;
        }
        /**
         * Gets the Terrain_geoJsonMember9_features_geometryMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember2}
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometryMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9FeaturesGeometryMember2 getTerrainGeoJsonMember9FeaturesGeometryMember2() {
            return this.terrainGeoJsonMember9FeaturesGeometryMember2;
        }
        /**
         * Gets the Terrain_geoJsonMember9_features_geometryMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember3}
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometryMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9FeaturesGeometryMember3 getTerrainGeoJsonMember9FeaturesGeometryMember3() {
            return this.terrainGeoJsonMember9FeaturesGeometryMember3;
        }
        /**
         * Gets the Terrain_geoJsonMember9_features_geometryMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember4}
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometryMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9FeaturesGeometryMember4 getTerrainGeoJsonMember9FeaturesGeometryMember4() {
            return this.terrainGeoJsonMember9FeaturesGeometryMember4;
        }
        /**
         * Gets the Terrain_geoJsonMember9_features_geometryMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember5}
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometryMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9FeaturesGeometryMember5 getTerrainGeoJsonMember9FeaturesGeometryMember5() {
            return this.terrainGeoJsonMember9FeaturesGeometryMember5;
        }
        /**
         * Gets the Terrain_geoJsonMember9_features_geometryMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember6}
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometryMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9FeaturesGeometryMember6 getTerrainGeoJsonMember9FeaturesGeometryMember6() {
            return this.terrainGeoJsonMember9FeaturesGeometryMember6;
        }
        /**
         * Gets the Terrain_geoJsonMember9_features_geometryMember7 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember7}
         * @return a {@link TerrainGeoJsonMember9FeaturesGeometryMember7}
         */
        @jakarta.annotation.Nullable
        public TerrainGeoJsonMember9FeaturesGeometryMember7 getTerrainGeoJsonMember9FeaturesGeometryMember7() {
            return this.terrainGeoJsonMember9FeaturesGeometryMember7;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainGeoJsonMember9FeaturesGeometryMember1(), this.getTerrainGeoJsonMember9FeaturesGeometryMember2(), this.getTerrainGeoJsonMember9FeaturesGeometryMember3(), this.getTerrainGeoJsonMember9FeaturesGeometryMember4(), this.getTerrainGeoJsonMember9FeaturesGeometryMember5(), this.getTerrainGeoJsonMember9FeaturesGeometryMember6(), this.getTerrainGeoJsonMember9FeaturesGeometryMember7());
        }
        /**
         * Sets the Terrain_geoJsonMember9_features_geometryMember1 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember1}
         * @param value Value to set for the Terrain_geoJsonMember9_features_geometryMember1 property.
         */
        public void setTerrainGeoJsonMember9FeaturesGeometryMember1(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometryMember1 value) {
            this.terrainGeoJsonMember9FeaturesGeometryMember1 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember9_features_geometryMember2 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember2}
         * @param value Value to set for the Terrain_geoJsonMember9_features_geometryMember2 property.
         */
        public void setTerrainGeoJsonMember9FeaturesGeometryMember2(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometryMember2 value) {
            this.terrainGeoJsonMember9FeaturesGeometryMember2 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember9_features_geometryMember3 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember3}
         * @param value Value to set for the Terrain_geoJsonMember9_features_geometryMember3 property.
         */
        public void setTerrainGeoJsonMember9FeaturesGeometryMember3(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometryMember3 value) {
            this.terrainGeoJsonMember9FeaturesGeometryMember3 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember9_features_geometryMember4 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember4}
         * @param value Value to set for the Terrain_geoJsonMember9_features_geometryMember4 property.
         */
        public void setTerrainGeoJsonMember9FeaturesGeometryMember4(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometryMember4 value) {
            this.terrainGeoJsonMember9FeaturesGeometryMember4 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember9_features_geometryMember5 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember5}
         * @param value Value to set for the Terrain_geoJsonMember9_features_geometryMember5 property.
         */
        public void setTerrainGeoJsonMember9FeaturesGeometryMember5(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometryMember5 value) {
            this.terrainGeoJsonMember9FeaturesGeometryMember5 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember9_features_geometryMember6 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember6}
         * @param value Value to set for the Terrain_geoJsonMember9_features_geometryMember6 property.
         */
        public void setTerrainGeoJsonMember9FeaturesGeometryMember6(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometryMember6 value) {
            this.terrainGeoJsonMember9FeaturesGeometryMember6 = value;
        }
        /**
         * Sets the Terrain_geoJsonMember9_features_geometryMember7 property value. Composed type representation for type {@link TerrainGeoJsonMember9FeaturesGeometryMember7}
         * @param value Value to set for the Terrain_geoJsonMember9_features_geometryMember7 property.
         */
        public void setTerrainGeoJsonMember9FeaturesGeometryMember7(@jakarta.annotation.Nullable final TerrainGeoJsonMember9FeaturesGeometryMember7 value) {
            this.terrainGeoJsonMember9FeaturesGeometryMember7 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainGeoJsonMember9FeaturesId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainGeoJsonMember9FeaturesId}
         */
        @jakarta.annotation.Nonnull
        public static TerrainGeoJsonMember9FeaturesId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainGeoJsonMember9FeaturesId result = new TerrainGeoJsonMember9FeaturesId();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            }
            return result;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            }
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
