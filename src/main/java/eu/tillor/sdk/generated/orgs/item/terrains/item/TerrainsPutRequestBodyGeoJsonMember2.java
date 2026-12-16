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
public class TerrainsPutRequestBodyGeoJsonMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometry property
     */
    private TerrainsPutRequestBodyGeoJsonMember2Geometry geometry;
    /**
     * The id property
     */
    private TerrainsPutRequestBodyGeoJsonMember2Id id;
    /**
     * The properties property
     */
    private Object properties;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsPutRequestBodyGeoJsonMember2} and sets the default values.
     */
    public TerrainsPutRequestBodyGeoJsonMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPutRequestBodyGeoJsonMember2}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPutRequestBodyGeoJsonMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPutRequestBodyGeoJsonMember2();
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
        deserializerMap.put("geometry", (n) -> { this.setGeometry(n.getObjectValue(TerrainsPutRequestBodyGeoJsonMember2Geometry::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(TerrainsPutRequestBodyGeoJsonMember2Id::createFromDiscriminatorValue)); });
        deserializerMap.put("properties", (n) -> { this.setProperties(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometry property value. The geometry property
     * @return a {@link TerrainsPutRequestBodyGeoJsonMember2Geometry}
     */
    @jakarta.annotation.Nullable
    public TerrainsPutRequestBodyGeoJsonMember2Geometry getGeometry() {
        return this.geometry;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link TerrainsPutRequestBodyGeoJsonMember2Id}
     */
    @jakarta.annotation.Nullable
    public TerrainsPutRequestBodyGeoJsonMember2Id getId() {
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
    public void setGeometry(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2Geometry value) {
        this.geometry = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2Id value) {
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
     * Composed type wrapper for classes {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember1}, {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember2}, {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember3}, {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember4}, {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember5}, {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember6}, {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember7}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPutRequestBodyGeoJsonMember2Geometry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember1}
         */
        private TerrainsPutRequestBodyGeoJsonMember2GeometryMember1 terrainsPutRequestBodyGeoJsonMember2GeometryMember1;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember2}
         */
        private TerrainsPutRequestBodyGeoJsonMember2GeometryMember2 terrainsPutRequestBodyGeoJsonMember2GeometryMember2;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember3}
         */
        private TerrainsPutRequestBodyGeoJsonMember2GeometryMember3 terrainsPutRequestBodyGeoJsonMember2GeometryMember3;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember4}
         */
        private TerrainsPutRequestBodyGeoJsonMember2GeometryMember4 terrainsPutRequestBodyGeoJsonMember2GeometryMember4;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember5}
         */
        private TerrainsPutRequestBodyGeoJsonMember2GeometryMember5 terrainsPutRequestBodyGeoJsonMember2GeometryMember5;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember6}
         */
        private TerrainsPutRequestBodyGeoJsonMember2GeometryMember6 terrainsPutRequestBodyGeoJsonMember2GeometryMember6;
        /**
         * Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember7}
         */
        private TerrainsPutRequestBodyGeoJsonMember2GeometryMember7 terrainsPutRequestBodyGeoJsonMember2GeometryMember7;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2Geometry}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPutRequestBodyGeoJsonMember2Geometry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPutRequestBodyGeoJsonMember2Geometry result = new TerrainsPutRequestBodyGeoJsonMember2Geometry();
            result.setTerrainsPutRequestBodyGeoJsonMember2GeometryMember1(new TerrainsPutRequestBodyGeoJsonMember2GeometryMember1());
            result.setTerrainsPutRequestBodyGeoJsonMember2GeometryMember2(new TerrainsPutRequestBodyGeoJsonMember2GeometryMember2());
            result.setTerrainsPutRequestBodyGeoJsonMember2GeometryMember3(new TerrainsPutRequestBodyGeoJsonMember2GeometryMember3());
            result.setTerrainsPutRequestBodyGeoJsonMember2GeometryMember4(new TerrainsPutRequestBodyGeoJsonMember2GeometryMember4());
            result.setTerrainsPutRequestBodyGeoJsonMember2GeometryMember5(new TerrainsPutRequestBodyGeoJsonMember2GeometryMember5());
            result.setTerrainsPutRequestBodyGeoJsonMember2GeometryMember6(new TerrainsPutRequestBodyGeoJsonMember2GeometryMember6());
            result.setTerrainsPutRequestBodyGeoJsonMember2GeometryMember7(new TerrainsPutRequestBodyGeoJsonMember2GeometryMember7());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember1() != null || this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember2() != null || this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember3() != null || this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember4() != null || this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember5() != null || this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember6() != null || this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember7() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember1(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember2(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember3(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember4(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember5(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember6(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember7());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2_geometryMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember1}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2GeometryMember1 getTerrainsPutRequestBodyGeoJsonMember2GeometryMember1() {
            return this.terrainsPutRequestBodyGeoJsonMember2GeometryMember1;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2_geometryMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember2}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2GeometryMember2 getTerrainsPutRequestBodyGeoJsonMember2GeometryMember2() {
            return this.terrainsPutRequestBodyGeoJsonMember2GeometryMember2;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2_geometryMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember3}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2GeometryMember3 getTerrainsPutRequestBodyGeoJsonMember2GeometryMember3() {
            return this.terrainsPutRequestBodyGeoJsonMember2GeometryMember3;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2_geometryMember4 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember4}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2GeometryMember4 getTerrainsPutRequestBodyGeoJsonMember2GeometryMember4() {
            return this.terrainsPutRequestBodyGeoJsonMember2GeometryMember4;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2_geometryMember5 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember5}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2GeometryMember5 getTerrainsPutRequestBodyGeoJsonMember2GeometryMember5() {
            return this.terrainsPutRequestBodyGeoJsonMember2GeometryMember5;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2_geometryMember6 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember6}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2GeometryMember6 getTerrainsPutRequestBodyGeoJsonMember2GeometryMember6() {
            return this.terrainsPutRequestBodyGeoJsonMember2GeometryMember6;
        }
        /**
         * Gets the TerrainsPutRequestBody_geoJsonMember2_geometryMember7 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember7}
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember7}
         */
        @jakarta.annotation.Nullable
        public TerrainsPutRequestBodyGeoJsonMember2GeometryMember7 getTerrainsPutRequestBodyGeoJsonMember2GeometryMember7() {
            return this.terrainsPutRequestBodyGeoJsonMember2GeometryMember7;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember1(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember2(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember3(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember4(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember5(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember6(), this.getTerrainsPutRequestBodyGeoJsonMember2GeometryMember7());
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2_geometryMember1 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember1}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2_geometryMember1 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2GeometryMember1(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2GeometryMember1 value) {
            this.terrainsPutRequestBodyGeoJsonMember2GeometryMember1 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2_geometryMember2 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember2}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2_geometryMember2 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2GeometryMember2(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2GeometryMember2 value) {
            this.terrainsPutRequestBodyGeoJsonMember2GeometryMember2 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2_geometryMember3 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember3}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2_geometryMember3 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2GeometryMember3(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2GeometryMember3 value) {
            this.terrainsPutRequestBodyGeoJsonMember2GeometryMember3 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2_geometryMember4 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember4}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2_geometryMember4 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2GeometryMember4(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2GeometryMember4 value) {
            this.terrainsPutRequestBodyGeoJsonMember2GeometryMember4 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2_geometryMember5 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember5}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2_geometryMember5 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2GeometryMember5(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2GeometryMember5 value) {
            this.terrainsPutRequestBodyGeoJsonMember2GeometryMember5 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2_geometryMember6 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember6}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2_geometryMember6 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2GeometryMember6(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2GeometryMember6 value) {
            this.terrainsPutRequestBodyGeoJsonMember2GeometryMember6 = value;
        }
        /**
         * Sets the TerrainsPutRequestBody_geoJsonMember2_geometryMember7 property value. Composed type representation for type {@link TerrainsPutRequestBodyGeoJsonMember2GeometryMember7}
         * @param value Value to set for the TerrainsPutRequestBody_geoJsonMember2_geometryMember7 property.
         */
        public void setTerrainsPutRequestBodyGeoJsonMember2GeometryMember7(@jakarta.annotation.Nullable final TerrainsPutRequestBodyGeoJsonMember2GeometryMember7 value) {
            this.terrainsPutRequestBodyGeoJsonMember2GeometryMember7 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPutRequestBodyGeoJsonMember2Id implements ComposedTypeWrapper, Parsable {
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
         * @return a {@link TerrainsPutRequestBodyGeoJsonMember2Id}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPutRequestBodyGeoJsonMember2Id createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPutRequestBodyGeoJsonMember2Id result = new TerrainsPutRequestBodyGeoJsonMember2Id();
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
