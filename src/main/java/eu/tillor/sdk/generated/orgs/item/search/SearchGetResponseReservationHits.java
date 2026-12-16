package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseReservationHits implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The allowOnlinePayments property
     */
    private Boolean allowOnlinePayments;
    /**
     * The arrivalReminderSentAt property
     */
    private OffsetDateTime arrivalReminderSentAt;
    /**
     * The balanceReminderSentAt property
     */
    private OffsetDateTime balanceReminderSentAt;
    /**
     * The bookingReference property
     */
    private String bookingReference;
    /**
     * The bookingSnapshot property
     */
    private Object bookingSnapshot;
    /**
     * The canceledAt property
     */
    private OffsetDateTime canceledAt;
    /**
     * The checkedInAt property
     */
    private OffsetDateTime checkedInAt;
    /**
     * The checkedOutAt property
     */
    private OffsetDateTime checkedOutAt;
    /**
     * The checkIn property
     */
    private OffsetDateTime checkIn;
    /**
     * The checkOut property
     */
    private OffsetDateTime checkOut;
    /**
     * The checkoutFollowUpSentAt property
     */
    private OffsetDateTime checkoutFollowUpSentAt;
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
     * The displayId property
     */
    private String displayId;
    /**
     * The holdExpiresAt property
     */
    private OffsetDateTime holdExpiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * The licensePlates property
     */
    private java.util.List<String> licensePlates;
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
     * The paidUntil property
     */
    private OffsetDateTime paidUntil;
    /**
     * The pendingPaymentMailSentAt property
     */
    private OffsetDateTime pendingPaymentMailSentAt;
    /**
     * The preferredTerrainId property
     */
    private String preferredTerrainId;
    /**
     * The reservationGroupId property
     */
    private String reservationGroupId;
    /**
     * The score property
     */
    private Double score;
    /**
     * The sendConfirmationEmails property
     */
    private Boolean sendConfirmationEmails;
    /**
     * The source property
     */
    private SearchGetResponseReservationHitsSource source;
    /**
     * The status property
     */
    private SearchGetResponseReservationHitsStatus status;
    /**
     * The title property
     */
    private String title;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link SearchGetResponseReservationHits} and sets the default values.
     */
    public SearchGetResponseReservationHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseReservationHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseReservationHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseReservationHits();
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
     * Gets the arrivalReminderSentAt property value. The arrivalReminderSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getArrivalReminderSentAt() {
        return this.arrivalReminderSentAt;
    }
    /**
     * Gets the balanceReminderSentAt property value. The balanceReminderSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getBalanceReminderSentAt() {
        return this.balanceReminderSentAt;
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
     * Gets the bookingSnapshot property value. The bookingSnapshot property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getBookingSnapshot() {
        return this.bookingSnapshot;
    }
    /**
     * Gets the canceledAt property value. The canceledAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCanceledAt() {
        return this.canceledAt;
    }
    /**
     * Gets the checkedInAt property value. The checkedInAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckedInAt() {
        return this.checkedInAt;
    }
    /**
     * Gets the checkedOutAt property value. The checkedOutAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckedOutAt() {
        return this.checkedOutAt;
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
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckOut() {
        return this.checkOut;
    }
    /**
     * Gets the checkoutFollowUpSentAt property value. The checkoutFollowUpSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckoutFollowUpSentAt() {
        return this.checkoutFollowUpSentAt;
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
     * Gets the displayId property value. The displayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayId() {
        return this.displayId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(36);
        deserializerMap.put("allowOnlinePayments", (n) -> { this.setAllowOnlinePayments(n.getBooleanValue()); });
        deserializerMap.put("arrivalReminderSentAt", (n) -> { this.setArrivalReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("balanceReminderSentAt", (n) -> { this.setBalanceReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("bookingReference", (n) -> { this.setBookingReference(n.getStringValue()); });
        deserializerMap.put("bookingSnapshot", (n) -> { this.setBookingSnapshot(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("canceledAt", (n) -> { this.setCanceledAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkIn", (n) -> { this.setCheckIn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkOut", (n) -> { this.setCheckOut(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkedInAt", (n) -> { this.setCheckedInAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkedOutAt", (n) -> { this.setCheckedOutAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkoutFollowUpSentAt", (n) -> { this.setCheckoutFollowUpSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("holdExpiresAt", (n) -> { this.setHoldExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("licensePlates", (n) -> { this.setLicensePlates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("numberOfAdults", (n) -> { this.setNumberOfAdults(n.getDoubleValue()); });
        deserializerMap.put("numberOfAnimals", (n) -> { this.setNumberOfAnimals(n.getDoubleValue()); });
        deserializerMap.put("numberOfChildren", (n) -> { this.setNumberOfChildren(n.getDoubleValue()); });
        deserializerMap.put("numberOfToddlers", (n) -> { this.setNumberOfToddlers(n.getDoubleValue()); });
        deserializerMap.put("paidUntil", (n) -> { this.setPaidUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("pendingPaymentMailSentAt", (n) -> { this.setPendingPaymentMailSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("preferredTerrainId", (n) -> { this.setPreferredTerrainId(n.getStringValue()); });
        deserializerMap.put("reservationGroupId", (n) -> { this.setReservationGroupId(n.getStringValue()); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("sendConfirmationEmails", (n) -> { this.setSendConfirmationEmails(n.getBooleanValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getEnumValue(SearchGetResponseReservationHitsSource::forValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(SearchGetResponseReservationHitsStatus::forValue)); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the holdExpiresAt property value. The holdExpiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getHoldExpiresAt() {
        return this.holdExpiresAt;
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
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceId() {
        return this.invoiceId;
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
     * Gets the paidUntil property value. The paidUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPaidUntil() {
        return this.paidUntil;
    }
    /**
     * Gets the pendingPaymentMailSentAt property value. The pendingPaymentMailSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPendingPaymentMailSentAt() {
        return this.pendingPaymentMailSentAt;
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
     * Gets the reservationGroupId property value. The reservationGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationGroupId() {
        return this.reservationGroupId;
    }
    /**
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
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
     * Gets the source property value. The source property
     * @return a {@link SearchGetResponseReservationHitsSource}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseReservationHitsSource getSource() {
        return this.source;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link SearchGetResponseReservationHitsStatus}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseReservationHitsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("allowOnlinePayments", this.getAllowOnlinePayments());
        writer.writeOffsetDateTimeValue("arrivalReminderSentAt", this.getArrivalReminderSentAt());
        writer.writeOffsetDateTimeValue("balanceReminderSentAt", this.getBalanceReminderSentAt());
        writer.writeStringValue("bookingReference", this.getBookingReference());
        writer.writeObjectValue("bookingSnapshot", eu.tillor.sdk.internal.Json.toNode(this.getBookingSnapshot()));
        writer.writeOffsetDateTimeValue("canceledAt", this.getCanceledAt());
        writer.writeOffsetDateTimeValue("checkedInAt", this.getCheckedInAt());
        writer.writeOffsetDateTimeValue("checkedOutAt", this.getCheckedOutAt());
        writer.writeOffsetDateTimeValue("checkIn", this.getCheckIn());
        writer.writeOffsetDateTimeValue("checkOut", this.getCheckOut());
        writer.writeOffsetDateTimeValue("checkoutFollowUpSentAt", this.getCheckoutFollowUpSentAt());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeOffsetDateTimeValue("holdExpiresAt", this.getHoldExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeCollectionOfPrimitiveValues("licensePlates", this.getLicensePlates());
        writer.writeStringValue("note", this.getNote());
        writer.writeDoubleValue("numberOfAdults", this.getNumberOfAdults());
        writer.writeDoubleValue("numberOfAnimals", this.getNumberOfAnimals());
        writer.writeDoubleValue("numberOfChildren", this.getNumberOfChildren());
        writer.writeDoubleValue("numberOfToddlers", this.getNumberOfToddlers());
        writer.writeOffsetDateTimeValue("paidUntil", this.getPaidUntil());
        writer.writeOffsetDateTimeValue("pendingPaymentMailSentAt", this.getPendingPaymentMailSentAt());
        writer.writeStringValue("preferredTerrainId", this.getPreferredTerrainId());
        writer.writeStringValue("reservationGroupId", this.getReservationGroupId());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeBooleanValue("sendConfirmationEmails", this.getSendConfirmationEmails());
        writer.writeEnumValue("source", this.getSource());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("title", this.getTitle());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the arrivalReminderSentAt property value. The arrivalReminderSentAt property
     * @param value Value to set for the arrivalReminderSentAt property.
     */
    public void setArrivalReminderSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.arrivalReminderSentAt = value;
    }
    /**
     * Sets the balanceReminderSentAt property value. The balanceReminderSentAt property
     * @param value Value to set for the balanceReminderSentAt property.
     */
    public void setBalanceReminderSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.balanceReminderSentAt = value;
    }
    /**
     * Sets the bookingReference property value. The bookingReference property
     * @param value Value to set for the bookingReference property.
     */
    public void setBookingReference(@jakarta.annotation.Nullable final String value) {
        this.bookingReference = value;
    }
    /**
     * Sets the bookingSnapshot property value. The bookingSnapshot property
     * @param value Value to set for the bookingSnapshot property.
     */
    public void setBookingSnapshot(@jakarta.annotation.Nullable final Object value) {
        this.bookingSnapshot = value;
    }
    /**
     * Sets the canceledAt property value. The canceledAt property
     * @param value Value to set for the canceledAt property.
     */
    public void setCanceledAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.canceledAt = value;
    }
    /**
     * Sets the checkedInAt property value. The checkedInAt property
     * @param value Value to set for the checkedInAt property.
     */
    public void setCheckedInAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkedInAt = value;
    }
    /**
     * Sets the checkedOutAt property value. The checkedOutAt property
     * @param value Value to set for the checkedOutAt property.
     */
    public void setCheckedOutAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkedOutAt = value;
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
    public void setCheckOut(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkOut = value;
    }
    /**
     * Sets the checkoutFollowUpSentAt property value. The checkoutFollowUpSentAt property
     * @param value Value to set for the checkoutFollowUpSentAt property.
     */
    public void setCheckoutFollowUpSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkoutFollowUpSentAt = value;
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
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final String value) {
        this.displayId = value;
    }
    /**
     * Sets the holdExpiresAt property value. The holdExpiresAt property
     * @param value Value to set for the holdExpiresAt property.
     */
    public void setHoldExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.holdExpiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the licensePlates property value. The licensePlates property
     * @param value Value to set for the licensePlates property.
     */
    public void setLicensePlates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.licensePlates = value;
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
     * Sets the paidUntil property value. The paidUntil property
     * @param value Value to set for the paidUntil property.
     */
    public void setPaidUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.paidUntil = value;
    }
    /**
     * Sets the pendingPaymentMailSentAt property value. The pendingPaymentMailSentAt property
     * @param value Value to set for the pendingPaymentMailSentAt property.
     */
    public void setPendingPaymentMailSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.pendingPaymentMailSentAt = value;
    }
    /**
     * Sets the preferredTerrainId property value. The preferredTerrainId property
     * @param value Value to set for the preferredTerrainId property.
     */
    public void setPreferredTerrainId(@jakarta.annotation.Nullable final String value) {
        this.preferredTerrainId = value;
    }
    /**
     * Sets the reservationGroupId property value. The reservationGroupId property
     * @param value Value to set for the reservationGroupId property.
     */
    public void setReservationGroupId(@jakarta.annotation.Nullable final String value) {
        this.reservationGroupId = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the sendConfirmationEmails property value. The sendConfirmationEmails property
     * @param value Value to set for the sendConfirmationEmails property.
     */
    public void setSendConfirmationEmails(@jakarta.annotation.Nullable final Boolean value) {
        this.sendConfirmationEmails = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final SearchGetResponseReservationHitsSource value) {
        this.source = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final SearchGetResponseReservationHitsStatus value) {
        this.status = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
