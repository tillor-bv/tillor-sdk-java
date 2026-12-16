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
public class MeterCabinetWithRelationsTerrainGeoJsonMember7 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link MeterCabinetWithRelationsTerrainGeoJsonMember7} and sets the default values.
     */
    public MeterCabinetWithRelationsTerrainGeoJsonMember7() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7}
     */
    @jakarta.annotation.Nonnull
    public static MeterCabinetWithRelationsTerrainGeoJsonMember7 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeterCabinetWithRelationsTerrainGeoJsonMember7();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries> value) {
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
     * Composed type wrapper for classes {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5}, {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1 meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2 meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3 meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4 meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5 meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5;
        /**
         * Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6}
         */
        private MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6 meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries}
         */
        @jakarta.annotation.Nonnull
        public static MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries result = new MeterCabinetWithRelationsTerrainGeoJsonMember7Geometries();
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1(new MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2(new MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3(new MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4(new MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5(new MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5());
            result.setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6(new MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5() != null || this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember1 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1 getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember2 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2 getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember3 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3 getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember4 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4 getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember5 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5 getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5;
        }
        /**
         * Gets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember6 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6}
         * @return a {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6 getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6() {
            return this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5(), this.getMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6());
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember1 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember1 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember1 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember2 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember2 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember2 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember3 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember3 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember3 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember4 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember4 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember4 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember5 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember5 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember5 = value;
        }
        /**
         * Sets the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember6 property value. Composed type representation for type {@link MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6}
         * @param value Value to set for the MeterCabinetWithRelations_terrain_geoJsonMember7_geometriesMember6 property.
         */
        public void setMeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6(@jakarta.annotation.Nullable final MeterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6 value) {
            this.meterCabinetWithRelationsTerrainGeoJsonMember7GeometriesMember6 = value;
        }
    }
}
