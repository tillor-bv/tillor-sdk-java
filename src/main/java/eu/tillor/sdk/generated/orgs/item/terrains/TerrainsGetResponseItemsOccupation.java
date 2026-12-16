package eu.tillor.sdk.generated.orgs.item.terrains;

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
 * Only in the response when the request has `include=occupation`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainsGetResponseItemsOccupation implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The extendProductId property
     */
    private String extendProductId;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoicedUntil property
     */
    private OffsetDateTime invoicedUntil;
    /**
     * The occupationType property
     */
    private TerrainsGetResponseItemsOccupationOccupationType occupationType;
    /**
     * The paidUntil property
     */
    private OffsetDateTime paidUntil;
    /**
     * The price property
     */
    private Double price;
    /**
     * The rentPeriod property
     */
    private TerrainsGetResponseItemsOccupationRentPeriod rentPeriod;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link TerrainsGetResponseItemsOccupation} and sets the default values.
     */
    public TerrainsGetResponseItemsOccupation() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsGetResponseItemsOccupation}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsGetResponseItemsOccupation createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsGetResponseItemsOccupation();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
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
     * Gets the extendProductId property value. The extendProductId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExtendProductId() {
        return this.extendProductId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("extendProductId", (n) -> { this.setExtendProductId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoicedUntil", (n) -> { this.setInvoicedUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("occupationType", (n) -> { this.setOccupationType(n.getEnumValue(TerrainsGetResponseItemsOccupationOccupationType::forValue)); });
        deserializerMap.put("paidUntil", (n) -> { this.setPaidUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getDoubleValue()); });
        deserializerMap.put("rentPeriod", (n) -> { this.setRentPeriod(n.getObjectValue(TerrainsGetResponseItemsOccupationRentPeriod::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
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
     * Gets the invoicedUntil property value. The invoicedUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInvoicedUntil() {
        return this.invoicedUntil;
    }
    /**
     * Gets the occupationType property value. The occupationType property
     * @return a {@link TerrainsGetResponseItemsOccupationOccupationType}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseItemsOccupationOccupationType getOccupationType() {
        return this.occupationType;
    }
    /**
     * Gets the paidUntil property value. The paidUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPaidUntil() {
        return this.paidUntil;
    }
    /**
     * Gets the price property value. The price property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrice() {
        return this.price;
    }
    /**
     * Gets the rentPeriod property value. The rentPeriod property
     * @return a {@link TerrainsGetResponseItemsOccupationRentPeriod}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseItemsOccupationRentPeriod getRentPeriod() {
        return this.rentPeriod;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the terrainId property value. The terrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainId() {
        return this.terrainId;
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("extendProductId", this.getExtendProductId());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("invoicedUntil", this.getInvoicedUntil());
        writer.writeEnumValue("occupationType", this.getOccupationType());
        writer.writeOffsetDateTimeValue("paidUntil", this.getPaidUntil());
        writer.writeDoubleValue("price", this.getPrice());
        writer.writeObjectValue("rentPeriod", this.getRentPeriod());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeStringValue("terrainId", this.getTerrainId());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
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
     * Sets the extendProductId property value. The extendProductId property
     * @param value Value to set for the extendProductId property.
     */
    public void setExtendProductId(@jakarta.annotation.Nullable final String value) {
        this.extendProductId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoicedUntil property value. The invoicedUntil property
     * @param value Value to set for the invoicedUntil property.
     */
    public void setInvoicedUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.invoicedUntil = value;
    }
    /**
     * Sets the occupationType property value. The occupationType property
     * @param value Value to set for the occupationType property.
     */
    public void setOccupationType(@jakarta.annotation.Nullable final TerrainsGetResponseItemsOccupationOccupationType value) {
        this.occupationType = value;
    }
    /**
     * Sets the paidUntil property value. The paidUntil property
     * @param value Value to set for the paidUntil property.
     */
    public void setPaidUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.paidUntil = value;
    }
    /**
     * Sets the price property value. The price property
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final Double value) {
        this.price = value;
    }
    /**
     * Sets the rentPeriod property value. The rentPeriod property
     * @param value Value to set for the rentPeriod property.
     */
    public void setRentPeriod(@jakarta.annotation.Nullable final TerrainsGetResponseItemsOccupationRentPeriod value) {
        this.rentPeriod = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link TerrainsGetResponseItemsOccupationRentPeriodMember1}, {@link TerrainsGetResponseItemsOccupationRentPeriodMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsGetResponseItemsOccupationRentPeriod implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsOccupationRentPeriodMember1}
         */
        private TerrainsGetResponseItemsOccupationRentPeriodMember1 terrainsGetResponseItemsOccupationRentPeriodMember1;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsOccupationRentPeriodMember2}
         */
        private TerrainsGetResponseItemsOccupationRentPeriodMember2 terrainsGetResponseItemsOccupationRentPeriodMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsGetResponseItemsOccupationRentPeriod}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsGetResponseItemsOccupationRentPeriod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsGetResponseItemsOccupationRentPeriod result = new TerrainsGetResponseItemsOccupationRentPeriod();
            result.setTerrainsGetResponseItemsOccupationRentPeriodMember1(new TerrainsGetResponseItemsOccupationRentPeriodMember1());
            result.setTerrainsGetResponseItemsOccupationRentPeriodMember2(new TerrainsGetResponseItemsOccupationRentPeriodMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsGetResponseItemsOccupationRentPeriodMember1() != null || this.getTerrainsGetResponseItemsOccupationRentPeriodMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsGetResponseItemsOccupationRentPeriodMember1(), this.getTerrainsGetResponseItemsOccupationRentPeriodMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the terrainsGetResponse_items_occupation_rentPeriodMember1 property value. Composed type representation for type {@link TerrainsGetResponseItemsOccupationRentPeriodMember1}
         * @return a {@link TerrainsGetResponseItemsOccupationRentPeriodMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsOccupationRentPeriodMember1 getTerrainsGetResponseItemsOccupationRentPeriodMember1() {
            return this.terrainsGetResponseItemsOccupationRentPeriodMember1;
        }
        /**
         * Gets the terrainsGetResponse_items_occupation_rentPeriodMember2 property value. Composed type representation for type {@link TerrainsGetResponseItemsOccupationRentPeriodMember2}
         * @return a {@link TerrainsGetResponseItemsOccupationRentPeriodMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsOccupationRentPeriodMember2 getTerrainsGetResponseItemsOccupationRentPeriodMember2() {
            return this.terrainsGetResponseItemsOccupationRentPeriodMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsGetResponseItemsOccupationRentPeriodMember1(), this.getTerrainsGetResponseItemsOccupationRentPeriodMember2());
        }
        /**
         * Sets the terrainsGetResponse_items_occupation_rentPeriodMember1 property value. Composed type representation for type {@link TerrainsGetResponseItemsOccupationRentPeriodMember1}
         * @param value Value to set for the terrainsGetResponse_items_occupation_rentPeriodMember1 property.
         */
        public void setTerrainsGetResponseItemsOccupationRentPeriodMember1(@jakarta.annotation.Nullable final TerrainsGetResponseItemsOccupationRentPeriodMember1 value) {
            this.terrainsGetResponseItemsOccupationRentPeriodMember1 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_occupation_rentPeriodMember2 property value. Composed type representation for type {@link TerrainsGetResponseItemsOccupationRentPeriodMember2}
         * @param value Value to set for the terrainsGetResponse_items_occupation_rentPeriodMember2 property.
         */
        public void setTerrainsGetResponseItemsOccupationRentPeriodMember2(@jakarta.annotation.Nullable final TerrainsGetResponseItemsOccupationRentPeriodMember2 value) {
            this.terrainsGetResponseItemsOccupationRentPeriodMember2 = value;
        }
    }
}
