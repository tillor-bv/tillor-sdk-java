package eu.tillor.sdk.generated.orgs.item.terrains.item;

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
public class TerrainsPutRequestBodyGeoJsonMember3Features implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometry property
     */
    private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry geometry;
    /**
     * The id property
     */
    private TerrainsPutRequestBodyGeoJsonMember3FeaturesId id;
    /**
     * The properties property
     */
    private Object properties;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsPutRequestBodyGeoJsonMember3Features} and sets the default values.
     */
    public TerrainsPutRequestBodyGeoJsonMember3Features() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPutRequestBodyGeoJsonMember3Features}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPutRequestBodyGeoJsonMember3Features createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPutRequestBodyGeoJsonMember3Features();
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
        deserializerMap.put("geometry", (n) -> { this.setGeometry(n.getObjectValue(TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(TerrainsPutRequestBodyGeoJsonMember3FeaturesId::createFromDiscriminatorValue)); });
        deserializerMap.put("properties", (n) -> { this.setProperties(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometry property value. The geometry property
     * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry}
     */
    @jakarta.annotation.Nullable
    public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry getGeometry() {
        return this.geometry;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesId}
     */
    @jakarta.annotation.Nullable
    public TerrainsPutRequestBodyGeoJsonMember3FeaturesId getId() {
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
    public void setGeometry(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry value) {
        this.geometry = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesId value) {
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
     * Composed type wrapper for classes {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1}, {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2}, {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3}, {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4}, {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5}, {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6}, {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1}
         */
        private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1 terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2}
         */
        private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2 terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3}
         */
        private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3 terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4}
         */
        private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4 terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5}
         */
        private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5 terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6}
         */
        private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6 terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7}
         */
        private TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7 terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry result = new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometry();
            result.setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1(new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1());
            result.setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2(new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2());
            result.setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3(new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3());
            result.setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4(new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4());
            result.setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5(new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5());
            result.setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6(new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6());
            result.setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7(new TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1() != null || this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2() != null || this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3() != null || this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4() != null || this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5() != null || this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6() != null || this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1 getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1() {
            return this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2 getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2() {
            return this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3 getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3() {
            return this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember4 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4 getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4() {
            return this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember5 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5 getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5() {
            return this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember6 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6 getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6() {
            return this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember7 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7 getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7() {
            return this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6(), this.getTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7());
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember1 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1 value) {
            this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember1 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember2 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2 value) {
            this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember2 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember3 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3 value) {
            this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember3 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember4 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember4 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4 value) {
            this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember4 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember5 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember5 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5 value) {
            this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember5 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember6 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember6 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6 value) {
            this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember6 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember7 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember3_features_geometryMember7 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7 value) {
            this.terrainsPutRequestBodyGeoJsonMember3FeaturesGeometryMember7 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPutRequestBodyGeoJsonMember3FeaturesId implements ComposedTypeWrapper, Parsable {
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
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember3FeaturesId}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPutRequestBodyGeoJsonMember3FeaturesId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPutRequestBodyGeoJsonMember3FeaturesId result = new TerrainsPutRequestBodyGeoJsonMember3FeaturesId();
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
