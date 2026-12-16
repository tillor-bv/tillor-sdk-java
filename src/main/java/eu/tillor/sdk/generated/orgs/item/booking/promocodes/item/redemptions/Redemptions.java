package eu.tillor.sdk.generated.orgs.item.booking.promocodes.item.redemptions;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Redemptions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bookingReference property
     */
    private String bookingReference;
    /**
     * The checkIn property
     */
    private String checkIn;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customerName property
     */
    private String customerName;
    /**
     * The discount property
     */
    private Double discount;
    /**
     * The id property
     */
    private String id;
    /**
     * The reservationDisplayId property
     */
    private String reservationDisplayId;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The reservationStatus property
     */
    private RedemptionsReservationStatus reservationStatus;
    /**
     * Instantiates a new {@link Redemptions} and sets the default values.
     */
    public Redemptions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Redemptions}
     */
    @jakarta.annotation.Nonnull
    public static Redemptions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Redemptions();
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
     * Gets the bookingReference property value. The bookingReference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookingReference() {
        return this.bookingReference;
    }
    /**
     * Gets the checkIn property value. The checkIn property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCheckIn() {
        return this.checkIn;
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
     * Gets the customerName property value. The customerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerName() {
        return this.customerName;
    }
    /**
     * Gets the discount property value. The discount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDiscount() {
        return this.discount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("bookingReference", (n) -> { this.setBookingReference(n.getStringValue()); });
        deserializerMap.put("checkIn", (n) -> { this.setCheckIn(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("customerName", (n) -> { this.setCustomerName(n.getStringValue()); });
        deserializerMap.put("discount", (n) -> { this.setDiscount(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("reservationDisplayId", (n) -> { this.setReservationDisplayId(n.getStringValue()); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("reservationStatus", (n) -> { this.setReservationStatus(n.getEnumValue(RedemptionsReservationStatus::forValue)); });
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
     * Gets the reservationDisplayId property value. The reservationDisplayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationDisplayId() {
        return this.reservationDisplayId;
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
     * Gets the reservationStatus property value. The reservationStatus property
     * @return a {@link RedemptionsReservationStatus}
     */
    @jakarta.annotation.Nullable
    public RedemptionsReservationStatus getReservationStatus() {
        return this.reservationStatus;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("bookingReference", this.getBookingReference());
        writer.writeStringValue("checkIn", this.getCheckIn());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("customerName", this.getCustomerName());
        writer.writeDoubleValue("discount", this.getDiscount());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("reservationDisplayId", this.getReservationDisplayId());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeEnumValue("reservationStatus", this.getReservationStatus());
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
     * Sets the bookingReference property value. The bookingReference property
     * @param value Value to set for the bookingReference property.
     */
    public void setBookingReference(@jakarta.annotation.Nullable final String value) {
        this.bookingReference = value;
    }
    /**
     * Sets the checkIn property value. The checkIn property
     * @param value Value to set for the checkIn property.
     */
    public void setCheckIn(@jakarta.annotation.Nullable final String value) {
        this.checkIn = value;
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
     * Sets the customerName property value. The customerName property
     * @param value Value to set for the customerName property.
     */
    public void setCustomerName(@jakarta.annotation.Nullable final String value) {
        this.customerName = value;
    }
    /**
     * Sets the discount property value. The discount property
     * @param value Value to set for the discount property.
     */
    public void setDiscount(@jakarta.annotation.Nullable final Double value) {
        this.discount = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the reservationDisplayId property value. The reservationDisplayId property
     * @param value Value to set for the reservationDisplayId property.
     */
    public void setReservationDisplayId(@jakarta.annotation.Nullable final String value) {
        this.reservationDisplayId = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the reservationStatus property value. The reservationStatus property
     * @param value Value to set for the reservationStatus property.
     */
    public void setReservationStatus(@jakarta.annotation.Nullable final RedemptionsReservationStatus value) {
        this.reservationStatus = value;
    }
}
