package eu.tillor.sdk.generated.orgs.item.terrains;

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
public class TerrainsPostRequestBodyGeoJsonMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometry property
     */
    private TerrainsPostRequestBodyGeoJsonMember2Geometry geometry;
    /**
     * The id property
     */
    private TerrainsPostRequestBodyGeoJsonMember2Id id;
    /**
     * The properties property
     */
    private Object properties;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsPostRequestBodyGeoJsonMember2} and sets the default values.
     */
    public TerrainsPostRequestBodyGeoJsonMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPostRequestBodyGeoJsonMember2}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPostRequestBodyGeoJsonMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPostRequestBodyGeoJsonMember2();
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
        deserializerMap.put("geometry", (n) -> { this.setGeometry(n.getObjectValue(TerrainsPostRequestBodyGeoJsonMember2Geometry::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(TerrainsPostRequestBodyGeoJsonMember2Id::createFromDiscriminatorValue)); });
        deserializerMap.put("properties", (n) -> { this.setProperties(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometry property value. The geometry property
     * @return a {@link TerrainsPostRequestBodyGeoJsonMember2Geometry}
     */
    @jakarta.annotation.Nullable
    public TerrainsPostRequestBodyGeoJsonMember2Geometry getGeometry() {
        return this.geometry;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link TerrainsPostRequestBodyGeoJsonMember2Id}
     */
    @jakarta.annotation.Nullable
    public TerrainsPostRequestBodyGeoJsonMember2Id getId() {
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
    public void setGeometry(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2Geometry value) {
        this.geometry = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2Id value) {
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
     * Composed type wrapper for classes {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember1}, {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember2}, {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember3}, {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember4}, {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember5}, {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember6}, {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember7}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPostRequestBodyGeoJsonMember2Geometry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember1}
         */
        private TerrainsPostRequestBodyGeoJsonMember2GeometryMember1 terrainsPostRequestBodyGeoJsonMember2GeometryMember1;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember2}
         */
        private TerrainsPostRequestBodyGeoJsonMember2GeometryMember2 terrainsPostRequestBodyGeoJsonMember2GeometryMember2;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember3}
         */
        private TerrainsPostRequestBodyGeoJsonMember2GeometryMember3 terrainsPostRequestBodyGeoJsonMember2GeometryMember3;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember4}
         */
        private TerrainsPostRequestBodyGeoJsonMember2GeometryMember4 terrainsPostRequestBodyGeoJsonMember2GeometryMember4;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember5}
         */
        private TerrainsPostRequestBodyGeoJsonMember2GeometryMember5 terrainsPostRequestBodyGeoJsonMember2GeometryMember5;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember6}
         */
        private TerrainsPostRequestBodyGeoJsonMember2GeometryMember6 terrainsPostRequestBodyGeoJsonMember2GeometryMember6;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember7}
         */
        private TerrainsPostRequestBodyGeoJsonMember2GeometryMember7 terrainsPostRequestBodyGeoJsonMember2GeometryMember7;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2Geometry}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPostRequestBodyGeoJsonMember2Geometry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPostRequestBodyGeoJsonMember2Geometry result = new TerrainsPostRequestBodyGeoJsonMember2Geometry();
            result.setTerrainsPostRequestBodyGeoJsonMember2GeometryMember1(new TerrainsPostRequestBodyGeoJsonMember2GeometryMember1());
            result.setTerrainsPostRequestBodyGeoJsonMember2GeometryMember2(new TerrainsPostRequestBodyGeoJsonMember2GeometryMember2());
            result.setTerrainsPostRequestBodyGeoJsonMember2GeometryMember3(new TerrainsPostRequestBodyGeoJsonMember2GeometryMember3());
            result.setTerrainsPostRequestBodyGeoJsonMember2GeometryMember4(new TerrainsPostRequestBodyGeoJsonMember2GeometryMember4());
            result.setTerrainsPostRequestBodyGeoJsonMember2GeometryMember5(new TerrainsPostRequestBodyGeoJsonMember2GeometryMember5());
            result.setTerrainsPostRequestBodyGeoJsonMember2GeometryMember6(new TerrainsPostRequestBodyGeoJsonMember2GeometryMember6());
            result.setTerrainsPostRequestBodyGeoJsonMember2GeometryMember7(new TerrainsPostRequestBodyGeoJsonMember2GeometryMember7());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember1() != null || this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember2() != null || this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember3() != null || this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember4() != null || this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember5() != null || this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember6() != null || this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember7() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember1(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember2(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember3(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember4(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember5(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember6(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember7());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2_geometryMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember1}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2GeometryMember1 getTerrainsPostRequestBodyGeoJsonMember2GeometryMember1() {
            return this.terrainsPostRequestBodyGeoJsonMember2GeometryMember1;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2_geometryMember2 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember2}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2GeometryMember2 getTerrainsPostRequestBodyGeoJsonMember2GeometryMember2() {
            return this.terrainsPostRequestBodyGeoJsonMember2GeometryMember2;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2_geometryMember3 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember3}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2GeometryMember3 getTerrainsPostRequestBodyGeoJsonMember2GeometryMember3() {
            return this.terrainsPostRequestBodyGeoJsonMember2GeometryMember3;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2_geometryMember4 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember4}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2GeometryMember4 getTerrainsPostRequestBodyGeoJsonMember2GeometryMember4() {
            return this.terrainsPostRequestBodyGeoJsonMember2GeometryMember4;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2_geometryMember5 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember5}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2GeometryMember5 getTerrainsPostRequestBodyGeoJsonMember2GeometryMember5() {
            return this.terrainsPostRequestBodyGeoJsonMember2GeometryMember5;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2_geometryMember6 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember6}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2GeometryMember6 getTerrainsPostRequestBodyGeoJsonMember2GeometryMember6() {
            return this.terrainsPostRequestBodyGeoJsonMember2GeometryMember6;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember2_geometryMember7 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember7}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember7}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember2GeometryMember7 getTerrainsPostRequestBodyGeoJsonMember2GeometryMember7() {
            return this.terrainsPostRequestBodyGeoJsonMember2GeometryMember7;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember1(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember2(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember3(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember4(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember5(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember6(), this.getTerrainsPostRequestBodyGeoJsonMember2GeometryMember7());
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2_geometryMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember1}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2_geometryMember1 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2GeometryMember1(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2GeometryMember1 value) {
            this.terrainsPostRequestBodyGeoJsonMember2GeometryMember1 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2_geometryMember2 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember2}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2_geometryMember2 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2GeometryMember2(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2GeometryMember2 value) {
            this.terrainsPostRequestBodyGeoJsonMember2GeometryMember2 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2_geometryMember3 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember3}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2_geometryMember3 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2GeometryMember3(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2GeometryMember3 value) {
            this.terrainsPostRequestBodyGeoJsonMember2GeometryMember3 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2_geometryMember4 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember4}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2_geometryMember4 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2GeometryMember4(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2GeometryMember4 value) {
            this.terrainsPostRequestBodyGeoJsonMember2GeometryMember4 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2_geometryMember5 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember5}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2_geometryMember5 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2GeometryMember5(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2GeometryMember5 value) {
            this.terrainsPostRequestBodyGeoJsonMember2GeometryMember5 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2_geometryMember6 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember6}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2_geometryMember6 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2GeometryMember6(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2GeometryMember6 value) {
            this.terrainsPostRequestBodyGeoJsonMember2GeometryMember6 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember2_geometryMember7 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember2GeometryMember7}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember2_geometryMember7 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember2GeometryMember7(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember2GeometryMember7 value) {
            this.terrainsPostRequestBodyGeoJsonMember2GeometryMember7 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPostRequestBodyGeoJsonMember2Id implements ComposedTypeWrapper, Parsable {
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
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember2Id}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPostRequestBodyGeoJsonMember2Id createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPostRequestBodyGeoJsonMember2Id result = new TerrainsPostRequestBodyGeoJsonMember2Id();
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
