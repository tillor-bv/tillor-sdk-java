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
public class MeterCabinetWithRelationsTerrainGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link MeterCabinetWithRelationsTerrainGeoJsonMember1} and sets the default values.
     */
    public MeterCabinetWithRelationsTerrainGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static MeterCabinetWithRelationsTerrainGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeterCabinetWithRelationsTerrainGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1 meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2 meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3 meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4 meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5 meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6 meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries result = new MeterCabinetWithRelationsTerrainGeoJsonMember1Geometries();
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1(new MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2(new MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3(new MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4(new MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5(new MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6(new MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1 getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2 getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3 getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4 getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5 getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6 getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember1 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember2 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember3 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember4 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember5 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember1_geometriesMember6 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
