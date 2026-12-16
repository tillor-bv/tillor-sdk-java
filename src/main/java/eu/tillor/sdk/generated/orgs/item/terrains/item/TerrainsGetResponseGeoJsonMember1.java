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
public class TerrainsGetResponseGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainsGetResponseGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsGetResponseGeoJsonMember1} and sets the default values.
     */
    public TerrainsGetResponseGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsGetResponseGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsGetResponseGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsGetResponseGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainsGetResponseGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainsGetResponseGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsGetResponseGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainsGetResponseGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainsGetResponseGeoJsonMember1GeometriesMember1}, {@link TerrainsGetResponseGeoJsonMember1GeometriesMember2}, {@link TerrainsGetResponseGeoJsonMember1GeometriesMember3}, {@link TerrainsGetResponseGeoJsonMember1GeometriesMember4}, {@link TerrainsGetResponseGeoJsonMember1GeometriesMember5}, {@link TerrainsGetResponseGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsGetResponseGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember1}
         */
        private TerrainsGetResponseGeoJsonMember1GeometriesMember1 terrainsGetResponseGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember2}
         */
        private TerrainsGetResponseGeoJsonMember1GeometriesMember2 terrainsGetResponseGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember3}
         */
        private TerrainsGetResponseGeoJsonMember1GeometriesMember3 terrainsGetResponseGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember4}
         */
        private TerrainsGetResponseGeoJsonMember1GeometriesMember4 terrainsGetResponseGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember5}
         */
        private TerrainsGetResponseGeoJsonMember1GeometriesMember5 terrainsGetResponseGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember6}
         */
        private TerrainsGetResponseGeoJsonMember1GeometriesMember6 terrainsGetResponseGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsGetResponseGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsGetResponseGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsGetResponseGeoJsonMember1Geometries result = new TerrainsGetResponseGeoJsonMember1Geometries();
            result.setTerrainsGetResponseGeoJsonMember1GeometriesMember1(new TerrainsGetResponseGeoJsonMember1GeometriesMember1());
            result.setTerrainsGetResponseGeoJsonMember1GeometriesMember2(new TerrainsGetResponseGeoJsonMember1GeometriesMember2());
            result.setTerrainsGetResponseGeoJsonMember1GeometriesMember3(new TerrainsGetResponseGeoJsonMember1GeometriesMember3());
            result.setTerrainsGetResponseGeoJsonMember1GeometriesMember4(new TerrainsGetResponseGeoJsonMember1GeometriesMember4());
            result.setTerrainsGetResponseGeoJsonMember1GeometriesMember5(new TerrainsGetResponseGeoJsonMember1GeometriesMember5());
            result.setTerrainsGetResponseGeoJsonMember1GeometriesMember6(new TerrainsGetResponseGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsGetResponseGeoJsonMember1GeometriesMember1() != null || this.getTerrainsGetResponseGeoJsonMember1GeometriesMember2() != null || this.getTerrainsGetResponseGeoJsonMember1GeometriesMember3() != null || this.getTerrainsGetResponseGeoJsonMember1GeometriesMember4() != null || this.getTerrainsGetResponseGeoJsonMember1GeometriesMember5() != null || this.getTerrainsGetResponseGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsGetResponseGeoJsonMember1GeometriesMember1(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember2(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember3(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember4(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember5(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember1}
         * @return a {@link TerrainsGetResponseGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember1GeometriesMember1 getTerrainsGetResponseGeoJsonMember1GeometriesMember1() {
            return this.terrainsGetResponseGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember2}
         * @return a {@link TerrainsGetResponseGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember1GeometriesMember2 getTerrainsGetResponseGeoJsonMember1GeometriesMember2() {
            return this.terrainsGetResponseGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember3}
         * @return a {@link TerrainsGetResponseGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember1GeometriesMember3 getTerrainsGetResponseGeoJsonMember1GeometriesMember3() {
            return this.terrainsGetResponseGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember4}
         * @return a {@link TerrainsGetResponseGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember1GeometriesMember4 getTerrainsGetResponseGeoJsonMember1GeometriesMember4() {
            return this.terrainsGetResponseGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember5}
         * @return a {@link TerrainsGetResponseGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember1GeometriesMember5 getTerrainsGetResponseGeoJsonMember1GeometriesMember5() {
            return this.terrainsGetResponseGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember6}
         * @return a {@link TerrainsGetResponseGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember1GeometriesMember6 getTerrainsGetResponseGeoJsonMember1GeometriesMember6() {
            return this.terrainsGetResponseGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsGetResponseGeoJsonMember1GeometriesMember1(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember2(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember3(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember4(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember5(), this.getTerrainsGetResponseGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember1_geometriesMember1 property.
         */
        public void setTerrainsGetResponseGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember1GeometriesMember1 value) {
            this.terrainsGetResponseGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember1_geometriesMember2 property.
         */
        public void setTerrainsGetResponseGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember1GeometriesMember2 value) {
            this.terrainsGetResponseGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember1_geometriesMember3 property.
         */
        public void setTerrainsGetResponseGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember1GeometriesMember3 value) {
            this.terrainsGetResponseGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember1_geometriesMember4 property.
         */
        public void setTerrainsGetResponseGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember1GeometriesMember4 value) {
            this.terrainsGetResponseGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember1_geometriesMember5 property.
         */
        public void setTerrainsGetResponseGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember1GeometriesMember5 value) {
            this.terrainsGetResponseGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember1_geometriesMember6 property.
         */
        public void setTerrainsGetResponseGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember1GeometriesMember6 value) {
            this.terrainsGetResponseGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
