package eu.tillor.sdk.generated.orgs.item.reservations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The allowOnlinePayments property
     */
    private Boolean allowOnlinePayments;
    /**
     * The checkIn property
     */
    private OffsetDateTime checkIn;
    /**
     * The checkOut property
     */
    private ReservationsPostRequestBodyCheckOut checkOut;
    /**
     * The customer property
     */
    private ReservationsPostRequestBodyCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customFields property
     */
    private ReservationsPostRequestBodyCustomFields customFields;
    /**
     * The guestSegments property
     */
    private java.util.List<ReservationsPostRequestBodyGuestSegments> guestSegments;
    /**
     * The licensePlates property
     */
    private java.util.List<String> licensePlates;
    /**
     * The newCustomer property
     */
    private ReservationsPostRequestBodyNewCustomer newCustomer;
    /**
     * The note property
     */
    private String note;
    /**
     * The numberOfAdults property
     */
    private Double numberOfAdults;
    /**
     * The numberOfAnimals property
     */
    private Double numberOfAnimals;
    /**
     * The numberOfChildren property
     */
    private Double numberOfChildren;
    /**
     * The numberOfToddlers property
     */
    private Double numberOfToddlers;
    /**
     * The preferredTerrainId property
     */
    private String preferredTerrainId;
    /**
     * The sendConfirmationEmails property
     */
    private Boolean sendConfirmationEmails;
    /**
     * Instantiates a new {@link ReservationsPostRequestBody} and sets the default values.
     */
    public ReservationsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setAllowOnlinePayments(true);
        this.setSendConfirmationEmails(true);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ReservationsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationsPostRequestBody();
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
     * Gets the allowOnlinePayments property value. The allowOnlinePayments property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowOnlinePayments() {
        return this.allowOnlinePayments;
    }
    /**
     * Gets the checkIn property value. The checkIn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckIn() {
        return this.checkIn;
    }
    /**
     * Gets the checkOut property value. The checkOut property
     * @return a {@link ReservationsPostRequestBodyCheckOut}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyCheckOut getCheckOut() {
        return this.checkOut;
    }
    /**
     * Gets the customer property value. The customer property
     * @return a {@link ReservationsPostRequestBodyCustomer}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyCustomer getCustomer() {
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
     * @return a {@link ReservationsPostRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(16);
        deserializerMap.put("allowOnlinePayments", (n) -> { this.setAllowOnlinePayments(n.getBooleanValue()); });
        deserializerMap.put("checkIn", (n) -> { this.setCheckIn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkOut", (n) -> { this.setCheckOut(n.getObjectValue(ReservationsPostRequestBodyCheckOut::createFromDiscriminatorValue)); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(ReservationsPostRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(ReservationsPostRequestBodyCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("guestSegments", (n) -> { this.setGuestSegments(n.getCollectionOfObjectValues(ReservationsPostRequestBodyGuestSegments::createFromDiscriminatorValue)); });
        deserializerMap.put("licensePlates", (n) -> { this.setLicensePlates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("newCustomer", (n) -> { this.setNewCustomer(n.getObjectValue(ReservationsPostRequestBodyNewCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("numberOfAdults", (n) -> { this.setNumberOfAdults(n.getDoubleValue()); });
        deserializerMap.put("numberOfAnimals", (n) -> { this.setNumberOfAnimals(n.getDoubleValue()); });
        deserializerMap.put("numberOfChildren", (n) -> { this.setNumberOfChildren(n.getDoubleValue()); });
        deserializerMap.put("numberOfToddlers", (n) -> { this.setNumberOfToddlers(n.getDoubleValue()); });
        deserializerMap.put("preferredTerrainId", (n) -> { this.setPreferredTerrainId(n.getStringValue()); });
        deserializerMap.put("sendConfirmationEmails", (n) -> { this.setSendConfirmationEmails(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the guestSegments property value. The guestSegments property
     * @return a {@link java.util.List<ReservationsPostRequestBodyGuestSegments>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ReservationsPostRequestBodyGuestSegments> getGuestSegments() {
        return this.guestSegments;
    }
    /**
     * Gets the licensePlates property value. The licensePlates property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getLicensePlates() {
        return this.licensePlates;
    }
    /**
     * Gets the newCustomer property value. The newCustomer property
     * @return a {@link ReservationsPostRequestBodyNewCustomer}
     */
    @jakarta.annotation.Nullable
    public ReservationsPostRequestBodyNewCustomer getNewCustomer() {
        return this.newCustomer;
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
     * Gets the numberOfAdults property value. The numberOfAdults property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfAdults() {
        return this.numberOfAdults;
    }
    /**
     * Gets the numberOfAnimals property value. The numberOfAnimals property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfAnimals() {
        return this.numberOfAnimals;
    }
    /**
     * Gets the numberOfChildren property value. The numberOfChildren property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfChildren() {
        return this.numberOfChildren;
    }
    /**
     * Gets the numberOfToddlers property value. The numberOfToddlers property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfToddlers() {
        return this.numberOfToddlers;
    }
    /**
     * Gets the preferredTerrainId property value. The preferredTerrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreferredTerrainId() {
        return this.preferredTerrainId;
    }
    /**
     * Gets the sendConfirmationEmails property value. The sendConfirmationEmails property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendConfirmationEmails() {
        return this.sendConfirmationEmails;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("allowOnlinePayments", this.getAllowOnlinePayments());
        writer.writeOffsetDateTimeValue("checkIn", this.getCheckIn());
        writer.writeObjectValue("checkOut", this.getCheckOut());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeCollectionOfObjectValues("guestSegments", this.getGuestSegments());
        writer.writeCollectionOfPrimitiveValues("licensePlates", this.getLicensePlates());
        writer.writeObjectValue("newCustomer", this.getNewCustomer());
        writer.writeStringValue("note", this.getNote());
        writer.writeDoubleValue("numberOfAdults", this.getNumberOfAdults());
        writer.writeDoubleValue("numberOfAnimals", this.getNumberOfAnimals());
        writer.writeDoubleValue("numberOfChildren", this.getNumberOfChildren());
        writer.writeDoubleValue("numberOfToddlers", this.getNumberOfToddlers());
        writer.writeStringValue("preferredTerrainId", this.getPreferredTerrainId());
        writer.writeBooleanValue("sendConfirmationEmails", this.getSendConfirmationEmails());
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
     * Sets the allowOnlinePayments property value. The allowOnlinePayments property
     * @param value Value to set for the allowOnlinePayments property.
     */
    public void setAllowOnlinePayments(@jakarta.annotation.Nullable final Boolean value) {
        this.allowOnlinePayments = value;
    }
    /**
     * Sets the checkIn property value. The checkIn property
     * @param value Value to set for the checkIn property.
     */
    public void setCheckIn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkIn = value;
    }
    /**
     * Sets the checkOut property value. The checkOut property
     * @param value Value to set for the checkOut property.
     */
    public void setCheckOut(@jakarta.annotation.Nullable final ReservationsPostRequestBodyCheckOut value) {
        this.checkOut = value;
    }
    /**
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final ReservationsPostRequestBodyCustomer value) {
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
    public void setCustomFields(@jakarta.annotation.Nullable final ReservationsPostRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the guestSegments property value. The guestSegments property
     * @param value Value to set for the guestSegments property.
     */
    public void setGuestSegments(@jakarta.annotation.Nullable final java.util.List<ReservationsPostRequestBodyGuestSegments> value) {
        this.guestSegments = value;
    }
    /**
     * Sets the licensePlates property value. The licensePlates property
     * @param value Value to set for the licensePlates property.
     */
    public void setLicensePlates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.licensePlates = value;
    }
    /**
     * Sets the newCustomer property value. The newCustomer property
     * @param value Value to set for the newCustomer property.
     */
    public void setNewCustomer(@jakarta.annotation.Nullable final ReservationsPostRequestBodyNewCustomer value) {
        this.newCustomer = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the numberOfAdults property value. The numberOfAdults property
     * @param value Value to set for the numberOfAdults property.
     */
    public void setNumberOfAdults(@jakarta.annotation.Nullable final Double value) {
        this.numberOfAdults = value;
    }
    /**
     * Sets the numberOfAnimals property value. The numberOfAnimals property
     * @param value Value to set for the numberOfAnimals property.
     */
    public void setNumberOfAnimals(@jakarta.annotation.Nullable final Double value) {
        this.numberOfAnimals = value;
    }
    /**
     * Sets the numberOfChildren property value. The numberOfChildren property
     * @param value Value to set for the numberOfChildren property.
     */
    public void setNumberOfChildren(@jakarta.annotation.Nullable final Double value) {
        this.numberOfChildren = value;
    }
    /**
     * Sets the numberOfToddlers property value. The numberOfToddlers property
     * @param value Value to set for the numberOfToddlers property.
     */
    public void setNumberOfToddlers(@jakarta.annotation.Nullable final Double value) {
        this.numberOfToddlers = value;
    }
    /**
     * Sets the preferredTerrainId property value. The preferredTerrainId property
     * @param value Value to set for the preferredTerrainId property.
     */
    public void setPreferredTerrainId(@jakarta.annotation.Nullable final String value) {
        this.preferredTerrainId = value;
    }
    /**
     * Sets the sendConfirmationEmails property value. The sendConfirmationEmails property
     * @param value Value to set for the sendConfirmationEmails property.
     */
    public void setSendConfirmationEmails(@jakarta.annotation.Nullable final Boolean value) {
        this.sendConfirmationEmails = value;
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link ReservationsPostRequestBodyCheckOutMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ReservationsPostRequestBodyCheckOut implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link ReservationsPostRequestBodyCheckOutMember1}
         */
        private ReservationsPostRequestBodyCheckOutMember1 reservationsPostRequestBodyCheckOutMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ReservationsPostRequestBodyCheckOut}
         */
        @jakarta.annotation.Nonnull
        public static ReservationsPostRequestBodyCheckOut createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ReservationsPostRequestBodyCheckOut result = new ReservationsPostRequestBodyCheckOut();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setReservationsPostRequestBodyCheckOutMember1(new ReservationsPostRequestBodyCheckOutMember1());
            }
            return result;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getReservationsPostRequestBodyCheckOutMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getReservationsPostRequestBodyCheckOutMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the reservationsPostRequestBody_checkOutMember1 property value. Composed type representation for type {@link ReservationsPostRequestBodyCheckOutMember1}
         * @return a {@link ReservationsPostRequestBodyCheckOutMember1}
         */
        @jakarta.annotation.Nullable
        public ReservationsPostRequestBodyCheckOutMember1 getReservationsPostRequestBodyCheckOutMember1() {
            return this.reservationsPostRequestBodyCheckOutMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getReservationsPostRequestBodyCheckOutMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the reservationsPostRequestBody_checkOutMember1 property value. Composed type representation for type {@link ReservationsPostRequestBodyCheckOutMember1}
         * @param value Value to set for the reservationsPostRequestBody_checkOutMember1 property.
         */
        public void setReservationsPostRequestBodyCheckOutMember1(@jakarta.annotation.Nullable final ReservationsPostRequestBodyCheckOutMember1 value) {
            this.reservationsPostRequestBodyCheckOutMember1 = value;
        }
    }
}
