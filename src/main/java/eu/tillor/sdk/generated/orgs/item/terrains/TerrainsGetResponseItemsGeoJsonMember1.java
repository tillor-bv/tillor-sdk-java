package eu.tillor.sdk.generated.orgs.item.terrains;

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
public class TerrainsGetResponseItemsGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainsGetResponseItemsGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsGetResponseItemsGeoJsonMember1} and sets the default values.
     */
    public TerrainsGetResponseItemsGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsGetResponseItemsGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsGetResponseItemsGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsGetResponseItemsGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainsGetResponseItemsGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainsGetResponseItemsGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsGetResponseItemsGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainsGetResponseItemsGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1}, {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2}, {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3}, {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4}, {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5}, {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsGetResponseItemsGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1}
         */
        private TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1 terrainsGetResponseItemsGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2}
         */
        private TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2 terrainsGetResponseItemsGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3}
         */
        private TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3 terrainsGetResponseItemsGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4}
         */
        private TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4 terrainsGetResponseItemsGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5}
         */
        private TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5 terrainsGetResponseItemsGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6}
         */
        private TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6 terrainsGetResponseItemsGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsGetResponseItemsGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsGetResponseItemsGeoJsonMember1Geometries result = new TerrainsGetResponseItemsGeoJsonMember1Geometries();
            result.setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember1(new TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1());
            result.setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember2(new TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2());
            result.setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember3(new TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3());
            result.setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember4(new TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4());
            result.setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember5(new TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5());
            result.setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember6(new TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember1() != null || this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember2() != null || this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember3() != null || this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember4() != null || this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember5() != null || this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember1(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember2(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember3(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember4(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember5(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1 getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember1() {
            return this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2 getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember2() {
            return this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3 getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember3() {
            return this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4 getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember4() {
            return this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5 getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember5() {
            return this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6 getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember6() {
            return this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember1(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember2(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember3(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember4(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember5(), this.getTerrainsGetResponseItemsGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember1_geometriesMember1 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember1GeometriesMember1 value) {
            this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember1_geometriesMember2 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember1GeometriesMember2 value) {
            this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember1_geometriesMember3 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember1GeometriesMember3 value) {
            this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember1_geometriesMember4 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember1GeometriesMember4 value) {
            this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember1_geometriesMember5 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember1GeometriesMember5 value) {
            this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember1_geometriesMember6 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember1GeometriesMember6 value) {
            this.terrainsGetResponseItemsGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
