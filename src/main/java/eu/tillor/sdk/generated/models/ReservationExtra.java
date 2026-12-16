package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationExtra implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bookingExtraId property
     */
    private String bookingExtraId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The endsOn property
     */
    private OffsetDateTime endsOn;
    /**
     * The id property
     */
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * The note property
     */
    private String note;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The startsOn property
     */
    private OffsetDateTime startsOn;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The unit property
     */
    private ReservationExtraUnit unit;
    /**
     * The unitPrice property
     */
    private Double unitPrice;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link ReservationExtra} and sets the default values.
     */
    public ReservationExtra() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationExtra}
     */
    @jakarta.annotation.Nonnull
    public static ReservationExtra createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationExtra();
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
     * Gets the bookingExtraId property value. The bookingExtraId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingExtraId() {
        return this.bookingExtraId;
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
     * Gets the endsOn property value. The endsOn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEndsOn() {
        return this.endsOn;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("bookingExtraId", (n) -> { this.setBookingExtraId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("endsOn", (n) -> { this.setEndsOn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("startsOn", (n) -> { this.setStartsOn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("unit", (n) -> { this.setUnit(n.getEnumValue(ReservationExtraUnit::forValue)); });
        deserializerMap.put("unitPrice", (n) -> { this.setUnitPrice(n.getDoubleValue()); });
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNote() {
        return this.note;
    }
    /**
     * Gets the quantity property value. The quantity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getQuantity() {
        return this.quantity;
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
     * Gets the startsOn property value. The startsOn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartsOn() {
        return this.startsOn;
    }
    /**
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the unit property value. The unit property
     * @return a {@link ReservationExtraUnit}
     */
    @jakarta.annotation.Nullable
    public ReservationExtraUnit getUnit() {
        return this.unit;
    }
    /**
     * Gets the unitPrice property value. The unitPrice property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUnitPrice() {
        return this.unitPrice;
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
        writer.writeStringValue("bookingExtraId", this.getBookingExtraId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("endsOn", this.getEndsOn());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("note", this.getNote());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeOffsetDateTimeValue("startsOn", this.getStartsOn());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("unit", this.getUnit());
        writer.writeDoubleValue("unitPrice", this.getUnitPrice());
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
     * Sets the bookingExtraId property value. The bookingExtraId property
     * @param value Value to set for the bookingExtraId property.
     */
    public void setBookingExtraId(@jakarta.annotation.Nullable final String value) {
        this.bookingExtraId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the endsOn property value. The endsOn property
     * @param value Value to set for the endsOn property.
     */
    public void setEndsOn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.endsOn = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Double value) {
        this.quantity = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the startsOn property value. The startsOn property
     * @param value Value to set for the startsOn property.
     */
    public void setStartsOn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startsOn = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the unit property value. The unit property
     * @param value Value to set for the unit property.
     */
    public void setUnit(@jakarta.annotation.Nullable final ReservationExtraUnit value) {
        this.unit = value;
    }
    /**
     * Sets the unitPrice property value. The unitPrice property
     * @param value Value to set for the unitPrice property.
     */
    public void setUnitPrice(@jakarta.annotation.Nullable final Double value) {
        this.unitPrice = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
