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
public class TerrainsPostRequestBodyGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<TerrainsPostRequestBodyGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link TerrainsPostRequestBodyGeoJsonMember1} and sets the default values.
     */
    public TerrainsPostRequestBodyGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsPostRequestBodyGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsPostRequestBodyGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsPostRequestBodyGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(TerrainsPostRequestBodyGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<TerrainsPostRequestBodyGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsPostRequestBodyGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<TerrainsPostRequestBodyGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1}, {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2}, {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3}, {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4}, {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5}, {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsPostRequestBodyGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1}
         */
        private TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1 terrainsPostRequestBodyGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2}
         */
        private TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2 terrainsPostRequestBodyGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3}
         */
        private TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3 terrainsPostRequestBodyGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4}
         */
        private TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4 terrainsPostRequestBodyGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5}
         */
        private TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5 terrainsPostRequestBodyGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6}
         */
        private TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6 terrainsPostRequestBodyGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsPostRequestBodyGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsPostRequestBodyGeoJsonMember1Geometries result = new TerrainsPostRequestBodyGeoJsonMember1Geometries();
            result.setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember1(new TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1());
            result.setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember2(new TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2());
            result.setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember3(new TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3());
            result.setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember4(new TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4());
            result.setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember5(new TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5());
            result.setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember6(new TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember1() != null || this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember2() != null || this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember3() != null || this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember4() != null || this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember5() != null || this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember1(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember2(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember3(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember4(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember5(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1 getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember1() {
            return this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2 getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember2() {
            return this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3 getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember3() {
            return this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4 getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember4() {
            return this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5 getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember5() {
            return this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the terrainsPostRequestBody_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6}
         * @return a {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6 getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember6() {
            return this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember1(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember2(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember3(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember4(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember5(), this.getTerrainsPostRequestBodyGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember1_geometriesMember1 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember1GeometriesMember1 value) {
            this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember1_geometriesMember2 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember1GeometriesMember2 value) {
            this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember1_geometriesMember3 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember1GeometriesMember3 value) {
            this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember1_geometriesMember4 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember1GeometriesMember4 value) {
            this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember1_geometriesMember5 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember1GeometriesMember5 value) {
            this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the terrainsPostRequestBody_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the terrainsPostRequestBody_geoJsonMember1_geometriesMember6 property.
         */
        public void setTerrainsPostRequestBodyGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final TerrainsPostRequestBodyGeoJsonMember1GeometriesMember6 value) {
            this.terrainsPostRequestBodyGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
