package eu.tillor.sdk.generated.orgs.item.terrains.item;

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
public class TerrainsGetResponseGeoJsonMember8GeometryMember7 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsGetResponseGeoJsonMember8GeometryMember7} and sets the default values.
     */
    public TerrainsGetResponseGeoJsonMember8GeometryMember7() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsGetResponseGeoJsonMember8GeometryMember7 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsGetResponseGeoJsonMember8GeometryMember7();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1}, {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2}, {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3}, {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4}, {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5}, {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1}
         */
        private TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1 terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2}
         */
        private TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2 terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3}
         */
        private TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3 terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4}
         */
        private TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4 terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5}
         */
        private TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5 terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6}
         */
        private TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6 terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries result = new TerrainsGetResponseGeoJsonMember8GeometryMember7Geometries();
            result.setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1(new TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1());
            result.setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2(new TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2());
            result.setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3(new TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3());
            result.setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4(new TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4());
            result.setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5(new TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5());
            result.setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6(new TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1() != null || this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2() != null || this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3() != null || this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4() != null || this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5() != null || this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember1 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1}
         * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1 getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1() {
            return this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember2 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2}
         * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2 getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2() {
            return this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember3 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3}
         * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3 getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3() {
            return this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember4 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4}
         * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4 getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4() {
            return this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember5 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5}
         * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5 getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5() {
            return this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember6 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6}
         * @return a {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6 getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6() {
            return this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5(), this.getTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6());
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember1 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember1 property.
         */
        public void setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1 value) {
            this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember1 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember2 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember2 property.
         */
        public void setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2 value) {
            this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember2 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember3 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember3 property.
         */
        public void setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3 value) {
            this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember3 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember4 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember4 property.
         */
        public void setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4 value) {
            this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember4 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember5 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember5 property.
         */
        public void setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5 value) {
            this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember5 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember6 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember8_geometryMember7_geometriesMember6 property.
         */
        public void setTerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6 value) {
            this.terrainsGetResponseGeoJsonMember8GeometryMember7GeometriesMember6 = value;
        }
    }
}
