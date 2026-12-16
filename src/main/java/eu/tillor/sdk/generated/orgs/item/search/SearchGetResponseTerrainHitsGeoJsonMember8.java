package eu.tillor.sdk.generated.orgs.item.search;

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
public class SearchGetResponseTerrainHitsGeoJsonMember8 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometry property
     */
    private SearchGetResponseTerrainHitsGeoJsonMember8Geometry geometry;
    /**
     * The id property
     */
    private SearchGetResponseTerrainHitsGeoJsonMember8Id id;
    /**
     * The properties property
     */
    private Object properties;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link SearchGetResponseTerrainHitsGeoJsonMember8} and sets the default values.
     */
    public SearchGetResponseTerrainHitsGeoJsonMember8() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseTerrainHitsGeoJsonMember8 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseTerrainHitsGeoJsonMember8();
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
        deserializerMap.put("geometry", (n) -> { this.setGeometry(n.getObjectValue(SearchGetResponseTerrainHitsGeoJsonMember8Geometry::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(SearchGetResponseTerrainHitsGeoJsonMember8Id::createFromDiscriminatorValue)); });
        deserializerMap.put("properties", (n) -> { this.setProperties(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometry property value. The geometry property
     * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8Geometry}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTerrainHitsGeoJsonMember8Geometry getGeometry() {
        return this.geometry;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8Id}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseTerrainHitsGeoJsonMember8Id getId() {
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
    public void setGeometry(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8Geometry value) {
        this.geometry = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8Id value) {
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
     * Composed type wrapper for classes {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1}, {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2}, {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3}, {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4}, {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5}, {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6}, {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SearchGetResponseTerrainHitsGeoJsonMember8Geometry implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1 searchGetResponseTerrainHitsGeoJsonMember8GeometryMember1;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2 searchGetResponseTerrainHitsGeoJsonMember8GeometryMember2;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3 searchGetResponseTerrainHitsGeoJsonMember8GeometryMember3;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4 searchGetResponseTerrainHitsGeoJsonMember8GeometryMember4;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5 searchGetResponseTerrainHitsGeoJsonMember8GeometryMember5;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6 searchGetResponseTerrainHitsGeoJsonMember8GeometryMember6;
        /**
         * Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7}
         */
        private SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7 searchGetResponseTerrainHitsGeoJsonMember8GeometryMember7;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8Geometry}
         */
        @jakarta.annotation.Nonnull
        public static SearchGetResponseTerrainHitsGeoJsonMember8Geometry createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SearchGetResponseTerrainHitsGeoJsonMember8Geometry result = new SearchGetResponseTerrainHitsGeoJsonMember8Geometry();
            result.setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1(new SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1());
            result.setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2(new SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2());
            result.setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3(new SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3());
            result.setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4(new SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4());
            result.setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5(new SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5());
            result.setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6(new SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6());
            result.setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7(new SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6() != null || this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember1 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1 getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember1;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember2 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2 getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember2;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember3 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3 getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember3;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember4 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4 getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember4;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember5 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5 getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember5;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember6 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6 getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember6;
        }
        /**
         * Gets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember7 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7}
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7}
         */
        @jakarta.annotation.Nullable
        public SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7 getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7() {
            return this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember7;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6(), this.getSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7());
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember1 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember1 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember1 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember1 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember2 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember2 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember2 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember2 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember3 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember3 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember3 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember3 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember4 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember4 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember4 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember4 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember5 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember5 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember5 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember5 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember6 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember6 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember6 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember6 = value;
        }
        /**
         * Sets the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember7 property value. Composed type representation for type {@link SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7}
         * @param value Value to set for the searchGetResponse_terrain_hits_geoJsonMember8_geometryMember7 property.
         */
        public void setSearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7(@jakarta.annotation.Nullable final SearchGetResponseTerrainHitsGeoJsonMember8GeometryMember7 value) {
            this.searchGetResponseTerrainHitsGeoJsonMember8GeometryMember7 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SearchGetResponseTerrainHitsGeoJsonMember8Id implements ComposedTypeWrapper, Parsable {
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
         * @return a {@link SearchGetResponseTerrainHitsGeoJsonMember8Id}
         */
        @jakarta.annotation.Nonnull
        public static SearchGetResponseTerrainHitsGeoJsonMember8Id createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SearchGetResponseTerrainHitsGeoJsonMember8Id result = new SearchGetResponseTerrainHitsGeoJsonMember8Id();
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
