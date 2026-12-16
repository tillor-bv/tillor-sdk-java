package eu.tillor.sdk.generated.models;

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
public class ThermostatWithRelationsTerrainGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<ThermostatWithRelationsTerrainGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link ThermostatWithRelationsTerrainGeoJsonMember1} and sets the default values.
     */
    public ThermostatWithRelationsTerrainGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static ThermostatWithRelationsTerrainGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ThermostatWithRelationsTerrainGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(ThermostatWithRelationsTerrainGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<ThermostatWithRelationsTerrainGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ThermostatWithRelationsTerrainGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<ThermostatWithRelationsTerrainGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1}, {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2}, {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3}, {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4}, {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5}, {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ThermostatWithRelationsTerrainGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1 thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2 thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3 thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4 thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5 thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         */
        private ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6 thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static ThermostatWithRelationsTerrainGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ThermostatWithRelationsTerrainGeoJsonMember1Geometries result = new ThermostatWithRelationsTerrainGeoJsonMember1Geometries();
            result.setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1(new ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1());
            result.setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2(new ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2());
            result.setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3(new ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3());
            result.setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4(new ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4());
            result.setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5(new ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5());
            result.setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6(new ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1() != null || this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2() != null || this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3() != null || this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4() != null || this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5() != null || this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1 getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1() {
            return this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2 getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2() {
            return this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3 getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3() {
            return this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4 getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4() {
            return this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5 getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5() {
            return this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         * @return a {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6 getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6() {
            return this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5(), this.getThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember1 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember2 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember3 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember4 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember5 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the ThermostatWithRelations_terrain_geoJsonMember1_geometriesMember6 property.
         */
        public void setThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final ThermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6 value) {
            this.thermostatWithRelationsTerrainGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
