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
public class ReservationWithRelationsPreferredTerrainGeoJsonMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The geometries property
     */
    private java.util.List<ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries> geometries;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1} and sets the default values.
     */
    public ReservationWithRelationsPreferredTerrainGeoJsonMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1}
     */
    @jakarta.annotation.Nonnull
    public static ReservationWithRelationsPreferredTerrainGeoJsonMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationWithRelationsPreferredTerrainGeoJsonMember1();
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
        deserializerMap.put("geometries", (n) -> { this.setGeometries(n.getCollectionOfObjectValues(ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geometries property value. The geometries property
     * @return a {@link java.util.List<ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries> getGeometries() {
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
    public void setGeometries(@jakarta.annotation.Nullable final java.util.List<ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries> value) {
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
     * Composed type wrapper for classes {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1 reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2 reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3 reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4 reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5 reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6 reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries}
         */
        @jakarta.annotation.Nonnull
        public static ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries result = new ReservationWithRelationsPreferredTerrainGeoJsonMember1Geometries();
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1(new ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2(new ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3(new ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4(new ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5(new ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6(new ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1 getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2 getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3 getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4 getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5 getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6 getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6());
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember1 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember1 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember1 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember2 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember2 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember2 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember3 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember3 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember3 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember4 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember4 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember4 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember5 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember5 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember5 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember6 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember1_geometriesMember6 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember1GeometriesMember6 = value;
        }
    }
}
