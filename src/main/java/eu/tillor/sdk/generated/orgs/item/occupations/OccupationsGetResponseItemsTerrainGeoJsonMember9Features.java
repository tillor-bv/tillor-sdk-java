package eu.tillor.sdk.generated.orgs.item.occupations;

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
public class OccupationsGetResponseItemsTerrainGeoJsonMember9Features implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometry property
     */
    private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry geometry;
    /**
     * The id property
     */
    private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId id;
    /**
     * The properties property
     */
    private Object properties;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link OccupationsGetResponseItemsTerrainGeoJsonMember9Features} and sets the default values.
     */
    public OccupationsGetResponseItemsTerrainGeoJsonMember9Features() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9Features}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsTerrainGeoJsonMember9Features createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsTerrainGeoJsonMember9Features();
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
        deserializerMap.put("geometry", (n) -> { this.setGeometry(n.getObjectValue(OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId::createFromDiscriminatorValue)); });
        deserializerMap.put("properties", (n) -> { this.setProperties(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometry property value. The geometry property
     * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry getGeometry() {
        return this.geometry;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId getId() {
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
    public void setGeometry(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry value) {
        this.geometry = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId value) {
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
     * Composed type wrapper for classes {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1 occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2 occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3 occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4 occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5 occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6 occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7 occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry result = new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometry();
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1(new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2(new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3(new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4(new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5(new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6(new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7(new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1 getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2 getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3 getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4 getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5 getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6 getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember7 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7 getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7());
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember1 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember1 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember2 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember2 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember3 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember3 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember4 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember4 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember5 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember5 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember6 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember6 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember7 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember9_features_geometryMember7 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember9FeaturesGeometryMember7 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId implements ComposedTypeWrapper, Parsable {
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
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId result = new OccupationsGetResponseItemsTerrainGeoJsonMember9FeaturesId();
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
