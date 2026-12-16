package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.Meter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private OccupationsGetResponseItemsCustomer customer;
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
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * Only in the response when the request has `include=extendProduct`.
     */
    private OccupationsGetResponseItemsExtendProduct extendProduct;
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
     * The meters property
     */
    private java.util.List<Meter> meters;
    /**
     * The occupationType property
     */
    private OccupationsGetResponseItemsOccupationType occupationType;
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
    private OccupationsGetResponseItemsRentPeriod rentPeriod;
    /**
     * Only in the response when the request has `include=reservation`.
     */
    private OccupationsGetResponseItemsReservation reservation;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * Only in the response when the request has `include=terrain`.
     */
    private OccupationsGetResponseItemsTerrain terrain;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link OccupationsGetResponseItems} and sets the default values.
     */
    public OccupationsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItems();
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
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
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link OccupationsGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsCustomer getCustomer() {
        return this.customer;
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
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * Gets the extendProduct property value. Only in the response when the request has `include=extendProduct`.
     * @return a {@link OccupationsGetResponseItemsExtendProduct}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsExtendProduct getExtendProduct() {
        return this.extendProduct;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(OccupationsGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("extendProduct", (n) -> { this.setExtendProduct(n.getObjectValue(OccupationsGetResponseItemsExtendProduct::createFromDiscriminatorValue)); });
        deserializerMap.put("extendProductId", (n) -> { this.setExtendProductId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoicedUntil", (n) -> { this.setInvoicedUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(Meter::createFromDiscriminatorValue)); });
        deserializerMap.put("occupationType", (n) -> { this.setOccupationType(n.getEnumValue(OccupationsGetResponseItemsOccupationType::forValue)); });
        deserializerMap.put("paidUntil", (n) -> { this.setPaidUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getDoubleValue()); });
        deserializerMap.put("rentPeriod", (n) -> { this.setRentPeriod(n.getObjectValue(OccupationsGetResponseItemsRentPeriod::createFromDiscriminatorValue)); });
        deserializerMap.put("reservation", (n) -> { this.setReservation(n.getObjectValue(OccupationsGetResponseItemsReservation::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("terrain", (n) -> { this.setTerrain(n.getObjectValue(OccupationsGetResponseItemsTerrain::createFromDiscriminatorValue)); });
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
     * Gets the meters property value. The meters property
     * @return a {@link java.util.List<Meter>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Meter> getMeters() {
        return this.meters;
    }
    /**
     * Gets the occupationType property value. The occupationType property
     * @return a {@link OccupationsGetResponseItemsOccupationType}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsOccupationType getOccupationType() {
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
     * @return a {@link OccupationsGetResponseItemsRentPeriod}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsRentPeriod getRentPeriod() {
        return this.rentPeriod;
    }
    /**
     * Gets the reservation property value. Only in the response when the request has `include=reservation`.
     * @return a {@link OccupationsGetResponseItemsReservation}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsReservation getReservation() {
        return this.reservation;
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
     * Gets the terrain property value. Only in the response when the request has `include=terrain`.
     * @return a {@link OccupationsGetResponseItemsTerrain}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsTerrain getTerrain() {
        return this.terrain;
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
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeObjectValue("extendProduct", this.getExtendProduct());
        writer.writeStringValue("extendProductId", this.getExtendProductId());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("invoicedUntil", this.getInvoicedUntil());
        writer.writeCollectionOfObjectValues("meters", this.getMeters());
        writer.writeEnumValue("occupationType", this.getOccupationType());
        writer.writeOffsetDateTimeValue("paidUntil", this.getPaidUntil());
        writer.writeDoubleValue("price", this.getPrice());
        writer.writeObjectValue("rentPeriod", this.getRentPeriod());
        writer.writeObjectValue("reservation", this.getReservation());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeObjectValue("terrain", this.getTerrain());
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final OccupationsGetResponseItemsCustomer value) {
        this.customer = value;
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
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the extendProduct property value. Only in the response when the request has `include=extendProduct`.
     * @param value Value to set for the extendProduct property.
     */
    public void setExtendProduct(@jakarta.annotation.Nullable final OccupationsGetResponseItemsExtendProduct value) {
        this.extendProduct = value;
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
     * Sets the meters property value. The meters property
     * @param value Value to set for the meters property.
     */
    public void setMeters(@jakarta.annotation.Nullable final java.util.List<Meter> value) {
        this.meters = value;
    }
    /**
     * Sets the occupationType property value. The occupationType property
     * @param value Value to set for the occupationType property.
     */
    public void setOccupationType(@jakarta.annotation.Nullable final OccupationsGetResponseItemsOccupationType value) {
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
    public void setRentPeriod(@jakarta.annotation.Nullable final OccupationsGetResponseItemsRentPeriod value) {
        this.rentPeriod = value;
    }
    /**
     * Sets the reservation property value. Only in the response when the request has `include=reservation`.
     * @param value Value to set for the reservation property.
     */
    public void setReservation(@jakarta.annotation.Nullable final OccupationsGetResponseItemsReservation value) {
        this.reservation = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the terrain property value. Only in the response when the request has `include=terrain`.
     * @param value Value to set for the terrain property.
     */
    public void setTerrain(@jakarta.annotation.Nullable final OccupationsGetResponseItemsTerrain value) {
        this.terrain = value;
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
     * Composed type wrapper for classes {@link OccupationsGetResponseItemsRentPeriodMember1}, {@link OccupationsGetResponseItemsRentPeriodMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseItemsRentPeriod implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsRentPeriodMember1}
         */
        private OccupationsGetResponseItemsRentPeriodMember1 occupationsGetResponseItemsRentPeriodMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseItemsRentPeriodMember2}
         */
        private OccupationsGetResponseItemsRentPeriodMember2 occupationsGetResponseItemsRentPeriodMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseItemsRentPeriod}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseItemsRentPeriod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseItemsRentPeriod result = new OccupationsGetResponseItemsRentPeriod();
            result.setOccupationsGetResponseItemsRentPeriodMember1(new OccupationsGetResponseItemsRentPeriodMember1());
            result.setOccupationsGetResponseItemsRentPeriodMember2(new OccupationsGetResponseItemsRentPeriodMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseItemsRentPeriodMember1() != null || this.getOccupationsGetResponseItemsRentPeriodMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseItemsRentPeriodMember1(), this.getOccupationsGetResponseItemsRentPeriodMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the occupationsGetResponse_items_rentPeriodMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsRentPeriodMember1}
         * @return a {@link OccupationsGetResponseItemsRentPeriodMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsRentPeriodMember1 getOccupationsGetResponseItemsRentPeriodMember1() {
            return this.occupationsGetResponseItemsRentPeriodMember1;
        }
        /**
         * Gets the occupationsGetResponse_items_rentPeriodMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsRentPeriodMember2}
         * @return a {@link OccupationsGetResponseItemsRentPeriodMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseItemsRentPeriodMember2 getOccupationsGetResponseItemsRentPeriodMember2() {
            return this.occupationsGetResponseItemsRentPeriodMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseItemsRentPeriodMember1(), this.getOccupationsGetResponseItemsRentPeriodMember2());
        }
        /**
         * Sets the occupationsGetResponse_items_rentPeriodMember1 property value. Composed type representation for type {@link OccupationsGetResponseItemsRentPeriodMember1}
         * @param value Value to set for the occupationsGetResponse_items_rentPeriodMember1 property.
         */
        public void setOccupationsGetResponseItemsRentPeriodMember1(@jakarta.annotation.Nullable final OccupationsGetResponseItemsRentPeriodMember1 value) {
            this.occupationsGetResponseItemsRentPeriodMember1 = value;
        }
        /**
         * Sets the occupationsGetResponse_items_rentPeriodMember2 property value. Composed type representation for type {@link OccupationsGetResponseItemsRentPeriodMember2}
         * @param value Value to set for the occupationsGetResponse_items_rentPeriodMember2 property.
         */
        public void setOccupationsGetResponseItemsRentPeriodMember2(@jakarta.annotation.Nullable final OccupationsGetResponseItemsRentPeriodMember2 value) {
            this.occupationsGetResponseItemsRentPeriodMember2 = value;
        }
    }
}
