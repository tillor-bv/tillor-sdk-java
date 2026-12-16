package eu.tillor.sdk.generated.orgs.item.occupations;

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
public class OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7} and sets the default values.
     */
    public OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries> value) {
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
     * Composed type wrapper for classes {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1 occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2 occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3 occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4 occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5 occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6 occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries result = new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7Geometries();
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1(new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2(new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3(new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4(new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5(new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6(new OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1 getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2 getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3 getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4 getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5 getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6 getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6());
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember1 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember1 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember2 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember2 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember3 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember3 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember4 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember4 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember5 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember5 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember8_geometryMember7_geometriesMember6 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember8GeometryMember7GeometriesMember6 = value;
        }
    }
}
