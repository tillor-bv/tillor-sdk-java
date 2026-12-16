package eu.tillor.sdk.generated.orgs.item.meters.item;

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
public class WithMeterGetResponseTerrainGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<WithMeterGetResponseTerrainGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link WithMeterGetResponseTerrainGeoJsonMember1} and sets the default values.
     */
    public WithMeterGetResponseTerrainGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static WithMeterGetResponseTerrainGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithMeterGetResponseTerrainGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(WithMeterGetResponseTerrainGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<WithMeterGetResponseTerrainGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WithMeterGetResponseTerrainGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<WithMeterGetResponseTerrainGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1}, {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2}, {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3}, {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4}, {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5}, {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithMeterGetResponseTerrainGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1}
         */
        private WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1 withMeterGetResponseTerrainGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2}
         */
        private WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2 withMeterGetResponseTerrainGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3}
         */
        private WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3 withMeterGetResponseTerrainGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4}
         */
        private WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4 withMeterGetResponseTerrainGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5}
         */
        private WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5 withMeterGetResponseTerrainGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6}
         */
        private WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6 withMeterGetResponseTerrainGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static WithMeterGetResponseTerrainGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithMeterGetResponseTerrainGeoJsonMember1Geometries result = new WithMeterGetResponseTerrainGeoJsonMember1Geometries();
            result.setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1(new WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1());
            result.setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2(new WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2());
            result.setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3(new WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3());
            result.setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4(new WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4());
            result.setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5(new WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5());
            result.setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6(new WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1() != null || this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2() != null || this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3() != null || this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4() != null || this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5() != null || this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1 getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1() {
            return this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2 getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2() {
            return this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3 getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3() {
            return this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4 getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4() {
            return this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5 getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5() {
            return this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6}
         * @return a {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6 getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6() {
            return this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5(), this.getWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember1 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember1 value) {
            this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember2 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember2 value) {
            this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember3 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember3 value) {
            this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember4 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember4 value) {
            this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember5 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember5 value) {
            this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the WithMeterGetResponse_terrain_geoJsonMember1_geometriesMember6 property.
         */
        public void setWithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final WithMeterGetResponseTerrainGeoJsonMember1GeometriesMember6 value) {
            this.withMeterGetResponseTerrainGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
