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
public class OccupationsGetResponseItemsTerrainGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link OccupationsGetResponseItemsTerrainGeoJsonMember1} and sets the default values.
     */
    public OccupationsGetResponseItemsTerrainGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsTerrainGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsTerrainGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5}, {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1 occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2 occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3 occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4 occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5 occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6}
         */
        private OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6 occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries result = new OccupationsGetResponseItemsTerrainGeoJsonMember1Geometries();
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1(new OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2(new OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3(new OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4(new OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5(new OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5());
            result.setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6(new OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5() != null || this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1 getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2 getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3 getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4 getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5 getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6}
         * @return a {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6 getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6() {
            return this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5(), this.getOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember1 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember2 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember3 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember4 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember5 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the occupationsGetResponse_items_terrain_geoJsonMember1_geometriesMember6 property.
         */
        public void setOccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6 value) {
            this.occupationsGetResponseItemsTerrainGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
