package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=preferredTerrain`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationWithRelationsPreferredTerrain implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bookable property
     */
    private Boolean bookable;
    /**
     * The calculatedTariff property
     */
    private Object calculatedTariff;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The geoJson property
     */
    private ReservationWithRelationsPreferredTerrainGeoJson geoJson;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * The surfaceArea property
     */
    private Double surfaceArea;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link ReservationWithRelationsPreferredTerrain} and sets the default values.
     */
    public ReservationWithRelationsPreferredTerrain() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationWithRelationsPreferredTerrain}
     */
    @jakarta.annotation.Nonnull
    public static ReservationWithRelationsPreferredTerrain createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationWithRelationsPreferredTerrain();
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
     * Gets the bookable property value. The bookable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBookable() {
        return this.bookable;
    }
    /**
     * Gets the calculatedTariff property value. The calculatedTariff property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCalculatedTariff() {
        return this.calculatedTariff;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("bookable", (n) -> { this.setBookable(n.getBooleanValue()); });
        deserializerMap.put("calculatedTariff", (n) -> { this.setCalculatedTariff(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(ReservationWithRelationsPreferredTerrainGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link ReservationWithRelationsPreferredTerrainGeoJson}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsPreferredTerrainGeoJson getGeoJson() {
        return this.geoJson;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the surfaceArea property value. The surfaceArea property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSurfaceArea() {
        return this.surfaceArea;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("bookable", this.getBookable());
        writer.writeObjectValue("calculatedTariff", eu.tillor.sdk.internal.Json.toNode(this.getCalculatedTariff()));
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("geoJson", this.getGeoJson());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("surfaceArea", this.getSurfaceArea());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the bookable property value. The bookable property
     * @param value Value to set for the bookable property.
     */
    public void setBookable(@jakarta.annotation.Nullable final Boolean value) {
        this.bookable = value;
    }
    /**
     * Sets the calculatedTariff property value. The calculatedTariff property
     * @param value Value to set for the calculatedTariff property.
     */
    public void setCalculatedTariff(@jakarta.annotation.Nullable final Object value) {
        this.calculatedTariff = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the geoJson property value. The geoJson property
     * @param value Value to set for the geoJson property.
     */
    public void setGeoJson(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJson value) {
        this.geoJson = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the surfaceArea property value. The surfaceArea property
     * @param value Value to set for the surfaceArea property.
     */
    public void setSurfaceArea(@jakarta.annotation.Nullable final Double value) {
        this.surfaceArea = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember2}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember3}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember4}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember5}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember6}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember7}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember8}, {@link ReservationWithRelationsPreferredTerrainGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ReservationWithRelationsPreferredTerrainGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember1 reservationWithRelationsPreferredTerrainGeoJsonMember1;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember2}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember2 reservationWithRelationsPreferredTerrainGeoJsonMember2;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember3}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember3 reservationWithRelationsPreferredTerrainGeoJsonMember3;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember4}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember4 reservationWithRelationsPreferredTerrainGeoJsonMember4;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember5}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember5 reservationWithRelationsPreferredTerrainGeoJsonMember5;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember6}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember6 reservationWithRelationsPreferredTerrainGeoJsonMember6;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember7}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember7 reservationWithRelationsPreferredTerrainGeoJsonMember7;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember8}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember8 reservationWithRelationsPreferredTerrainGeoJsonMember8;
        /**
         * Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember9}
         */
        private ReservationWithRelationsPreferredTerrainGeoJsonMember9 reservationWithRelationsPreferredTerrainGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static ReservationWithRelationsPreferredTerrainGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ReservationWithRelationsPreferredTerrainGeoJson result = new ReservationWithRelationsPreferredTerrainGeoJson();
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember1(new ReservationWithRelationsPreferredTerrainGeoJsonMember1());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember2(new ReservationWithRelationsPreferredTerrainGeoJsonMember2());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember3(new ReservationWithRelationsPreferredTerrainGeoJsonMember3());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember4(new ReservationWithRelationsPreferredTerrainGeoJsonMember4());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember5(new ReservationWithRelationsPreferredTerrainGeoJsonMember5());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember6(new ReservationWithRelationsPreferredTerrainGeoJsonMember6());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember7(new ReservationWithRelationsPreferredTerrainGeoJsonMember7());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember8(new ReservationWithRelationsPreferredTerrainGeoJsonMember8());
            result.setReservationWithRelationsPreferredTerrainGeoJsonMember9(new ReservationWithRelationsPreferredTerrainGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getReservationWithRelationsPreferredTerrainGeoJsonMember1() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember2() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember3() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember4() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember5() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember6() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember7() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember8() != null || this.getReservationWithRelationsPreferredTerrainGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getReservationWithRelationsPreferredTerrainGeoJsonMember1(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember2(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember3(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember4(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember5(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember6(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember7(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember8(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember1 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember1 getReservationWithRelationsPreferredTerrainGeoJsonMember1() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember1;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember2 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember2}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember2 getReservationWithRelationsPreferredTerrainGeoJsonMember2() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember2;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember3 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember3}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember3 getReservationWithRelationsPreferredTerrainGeoJsonMember3() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember3;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember4 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember4}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember4 getReservationWithRelationsPreferredTerrainGeoJsonMember4() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember4;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember5 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember5}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember5 getReservationWithRelationsPreferredTerrainGeoJsonMember5() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember5;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember6 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember6}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember6 getReservationWithRelationsPreferredTerrainGeoJsonMember6() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember6;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember7 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember7}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember7 getReservationWithRelationsPreferredTerrainGeoJsonMember7() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember7;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember8 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember8}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember8 getReservationWithRelationsPreferredTerrainGeoJsonMember8() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember8;
        }
        /**
         * Gets the ReservationWithRelations_preferredTerrain_geoJsonMember9 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember9}
         * @return a {@link ReservationWithRelationsPreferredTerrainGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public ReservationWithRelationsPreferredTerrainGeoJsonMember9 getReservationWithRelationsPreferredTerrainGeoJsonMember9() {
            return this.reservationWithRelationsPreferredTerrainGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getReservationWithRelationsPreferredTerrainGeoJsonMember1(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember2(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember3(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember4(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember5(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember6(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember7(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember8(), this.getReservationWithRelationsPreferredTerrainGeoJsonMember9());
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember1 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember1}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember1 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember1(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember1 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember1 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember2 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember2}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember2 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember2(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember2 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember2 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember3 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember3}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember3 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember3(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember3 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember3 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember4 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember4}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember4 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember4(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember4 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember4 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember5 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember5}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember5 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember5(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember5 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember5 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember6 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember6}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember6 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember6(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember6 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember6 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember7 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember7}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember7 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember7(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember7 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember7 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember8 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember8}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember8 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember8(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember8 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember8 = value;
        }
        /**
         * Sets the ReservationWithRelations_preferredTerrain_geoJsonMember9 property value. Composed type representation for type {@link ReservationWithRelationsPreferredTerrainGeoJsonMember9}
         * @param value Value to set for the ReservationWithRelations_preferredTerrain_geoJsonMember9 property.
         */
        public void setReservationWithRelationsPreferredTerrainGeoJsonMember9(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrainGeoJsonMember9 value) {
            this.reservationWithRelationsPreferredTerrainGeoJsonMember9 = value;
        }
    }
}
