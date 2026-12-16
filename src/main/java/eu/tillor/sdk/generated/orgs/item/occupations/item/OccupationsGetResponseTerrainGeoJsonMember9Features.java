package eu.tillor.sdk.generated.orgs.item.occupations.item;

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
public class OccupationsGetResponseTerrainGeoJsonMember9Features implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometry property
     */
    private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry geometry;
    /**
     * The id property
     */
    private OccupationsGetResponseTerrainGeoJsonMember9FeaturesId id;
    /**
     * The properties property
     */
    private Object properties;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link OccupationsGetResponseTerrainGeoJsonMember9Features} and sets the default values.
     */
    public OccupationsGetResponseTerrainGeoJsonMember9Features() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9Features}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseTerrainGeoJsonMember9Features createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseTerrainGeoJsonMember9Features();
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
        deserializerMap.put("geometry", (n) -> { this.setGeometry(n.getObjectValue(OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(OccupationsGetResponseTerrainGeoJsonMember9FeaturesId::createFromDiscriminatorValue)); });
        deserializerMap.put("properties", (n) -> { this.setProperties(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometry property value. The geometry property
     * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry getGeometry() {
        return this.geometry;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesId}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseTerrainGeoJsonMember9FeaturesId getId() {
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
    public void setGeometry(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry value) {
        this.geometry = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesId value) {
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
     * Composed type wrapper for classes {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1}, {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2}, {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3}, {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4}, {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5}, {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6}, {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1 occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2 occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3 occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4 occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5 occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6 occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6;
        /**
         * Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7}
         */
        private OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7 occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry result = new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometry();
            result.setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1(new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1());
            result.setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2(new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2());
            result.setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3(new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3());
            result.setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4(new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4());
            result.setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5(new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5());
            result.setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6(new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6());
            result.setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7(new OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1() != null || this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2() != null || this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3() != null || this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4() != null || this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5() != null || this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6() != null || this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember1 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1 getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1() {
            return this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember2 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2 getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2() {
            return this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember3 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3 getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3() {
            return this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember4 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4 getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4() {
            return this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember5 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5 getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5() {
            return this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember6 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6 getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6() {
            return this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6;
        }
        /**
         * Gets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember7 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7}
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7 getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7() {
            return this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6(), this.getOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7());
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember1 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember1 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember1 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember2 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember2 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember2 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember3 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember3 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember3 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember4 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember4 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember4 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember5 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember5 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember5 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember6 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember6 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember6 = value;
        }
        /**
         * Sets the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember7 property value. Composed type representation for type {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7}
         * @param value Value to set for the OccupationsGetResponse_terrain_geoJsonMember9_features_geometryMember7 property.
         */
        public void setOccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7(@jakarta.annotation.Nullable final OccupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7 value) {
            this.occupationsGetResponseTerrainGeoJsonMember9FeaturesGeometryMember7 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseTerrainGeoJsonMember9FeaturesId implements ComposedTypeWrapper, Parsable {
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
         * @return a {@link OccupationsGetResponseTerrainGeoJsonMember9FeaturesId}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseTerrainGeoJsonMember9FeaturesId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseTerrainGeoJsonMember9FeaturesId result = new OccupationsGetResponseTerrainGeoJsonMember9FeaturesId();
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
