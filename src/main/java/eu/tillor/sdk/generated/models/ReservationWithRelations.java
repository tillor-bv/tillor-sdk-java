package eu.tillor.sdk.generated.models;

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
public class ReservationWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessMethods`.
     */
    private java.util.List<AccessMethod> accessMethods;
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
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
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
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<Comment> comments;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private ReservationWithRelationsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The displayId property
     */
    private String displayId;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * Only in the response when the request has `include=extras`.
     */
    private java.util.List<ReservationExtra> extras;
    /**
     * Only in the response when the request has `include=guestSegments`.
     */
    private java.util.List<ReservationGuestSegment> guestSegments;
    /**
     * The holdExpiresAt property
     */
    private OffsetDateTime holdExpiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=invoice`.
     */
    private ReservationWithRelationsInvoice invoice;
    /**
     * The invoiceId property
     */
    private String invoiceId;
    /**
     * Only in the response when the request has `include=invoiceItems`.
     */
    private java.util.List<InvoiceItem> invoiceItems;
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
     * Only in the response when the request has `include=occupations`.
     */
    private java.util.List<Occupation> occupations;
    /**
     * The paidUntil property
     */
    private OffsetDateTime paidUntil;
    /**
     * The pendingPaymentMailSentAt property
     */
    private OffsetDateTime pendingPaymentMailSentAt;
    /**
     * Only in the response when the request has `include=preferredTerrain`.
     */
    private ReservationWithRelationsPreferredTerrain preferredTerrain;
    /**
     * The preferredTerrainId property
     */
    private String preferredTerrainId;
    /**
     * Only in the response when the request has `include=promoCodeRedemption`.
     */
    private ReservationWithRelationsPromoCodeRedemption promoCodeRedemption;
    /**
     * Only in the response when the request has `include=reservationGroup`.
     */
    private ReservationWithRelationsReservationGroup reservationGroup;
    /**
     * The reservationGroupId property
     */
    private String reservationGroupId;
    /**
     * The sendConfirmationEmails property
     */
    private Boolean sendConfirmationEmails;
    /**
     * The source property
     */
    private ReservationWithRelationsSource source;
    /**
     * The status property
     */
    private ReservationWithRelationsStatus status;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link ReservationWithRelations} and sets the default values.
     */
    public ReservationWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static ReservationWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationWithRelations();
    }
    /**
     * Gets the accessMethods property value. Only in the response when the request has `include=accessMethods`.
     * @return a {@link java.util.List<AccessMethod>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessMethod> getAccessMethods() {
        return this.accessMethods;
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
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
     * Gets the comments property value. Only in the response when the request has `include=comments`.
     * @return a {@link java.util.List<Comment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Comment> getComments() {
        return this.comments;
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
     * @return a {@link ReservationWithRelationsCustomer}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsCustomer getCustomer() {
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
     * Gets the displayId property value. The displayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayId() {
        return this.displayId;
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
     * Gets the extras property value. Only in the response when the request has `include=extras`.
     * @return a {@link java.util.List<ReservationExtra>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ReservationExtra> getExtras() {
        return this.extras;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(46);
        deserializerMap.put("accessMethods", (n) -> { this.setAccessMethods(n.getCollectionOfObjectValues(AccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("allowOnlinePayments", (n) -> { this.setAllowOnlinePayments(n.getBooleanValue()); });
        deserializerMap.put("arrivalReminderSentAt", (n) -> { this.setArrivalReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("balanceReminderSentAt", (n) -> { this.setBalanceReminderSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("bookingReference", (n) -> { this.setBookingReference(n.getStringValue()); });
        deserializerMap.put("bookingSnapshot", (n) -> { this.setBookingSnapshot(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("canceledAt", (n) -> { this.setCanceledAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkIn", (n) -> { this.setCheckIn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkOut", (n) -> { this.setCheckOut(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkedInAt", (n) -> { this.setCheckedInAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkedOutAt", (n) -> { this.setCheckedOutAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkoutFollowUpSentAt", (n) -> { this.setCheckoutFollowUpSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(ReservationWithRelationsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("extras", (n) -> { this.setExtras(n.getCollectionOfObjectValues(ReservationExtra::createFromDiscriminatorValue)); });
        deserializerMap.put("guestSegments", (n) -> { this.setGuestSegments(n.getCollectionOfObjectValues(ReservationGuestSegment::createFromDiscriminatorValue)); });
        deserializerMap.put("holdExpiresAt", (n) -> { this.setHoldExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(ReservationWithRelationsInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getStringValue()); });
        deserializerMap.put("invoiceItems", (n) -> { this.setInvoiceItems(n.getCollectionOfObjectValues(InvoiceItem::createFromDiscriminatorValue)); });
        deserializerMap.put("licensePlates", (n) -> { this.setLicensePlates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("numberOfAdults", (n) -> { this.setNumberOfAdults(n.getDoubleValue()); });
        deserializerMap.put("numberOfAnimals", (n) -> { this.setNumberOfAnimals(n.getDoubleValue()); });
        deserializerMap.put("numberOfChildren", (n) -> { this.setNumberOfChildren(n.getDoubleValue()); });
        deserializerMap.put("numberOfToddlers", (n) -> { this.setNumberOfToddlers(n.getDoubleValue()); });
        deserializerMap.put("occupations", (n) -> { this.setOccupations(n.getCollectionOfObjectValues(Occupation::createFromDiscriminatorValue)); });
        deserializerMap.put("paidUntil", (n) -> { this.setPaidUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("pendingPaymentMailSentAt", (n) -> { this.setPendingPaymentMailSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("preferredTerrain", (n) -> { this.setPreferredTerrain(n.getObjectValue(ReservationWithRelationsPreferredTerrain::createFromDiscriminatorValue)); });
        deserializerMap.put("preferredTerrainId", (n) -> { this.setPreferredTerrainId(n.getStringValue()); });
        deserializerMap.put("promoCodeRedemption", (n) -> { this.setPromoCodeRedemption(n.getObjectValue(ReservationWithRelationsPromoCodeRedemption::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationGroup", (n) -> { this.setReservationGroup(n.getObjectValue(ReservationWithRelationsReservationGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationGroupId", (n) -> { this.setReservationGroupId(n.getStringValue()); });
        deserializerMap.put("sendConfirmationEmails", (n) -> { this.setSendConfirmationEmails(n.getBooleanValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getEnumValue(ReservationWithRelationsSource::forValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(ReservationWithRelationsStatus::forValue)); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the guestSegments property value. Only in the response when the request has `include=guestSegments`.
     * @return a {@link java.util.List<ReservationGuestSegment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ReservationGuestSegment> getGuestSegments() {
        return this.guestSegments;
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
     * Gets the invoice property value. Only in the response when the request has `include=invoice`.
     * @return a {@link ReservationWithRelationsInvoice}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsInvoice getInvoice() {
        return this.invoice;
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
     * Gets the invoiceItems property value. Only in the response when the request has `include=invoiceItems`.
     * @return a {@link java.util.List<InvoiceItem>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InvoiceItem> getInvoiceItems() {
        return this.invoiceItems;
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
     * Gets the occupations property value. Only in the response when the request has `include=occupations`.
     * @return a {@link java.util.List<Occupation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Occupation> getOccupations() {
        return this.occupations;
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
     * Gets the preferredTerrain property value. Only in the response when the request has `include=preferredTerrain`.
     * @return a {@link ReservationWithRelationsPreferredTerrain}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsPreferredTerrain getPreferredTerrain() {
        return this.preferredTerrain;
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
     * Gets the promoCodeRedemption property value. Only in the response when the request has `include=promoCodeRedemption`.
     * @return a {@link ReservationWithRelationsPromoCodeRedemption}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsPromoCodeRedemption getPromoCodeRedemption() {
        return this.promoCodeRedemption;
    }
    /**
     * Gets the reservationGroup property value. Only in the response when the request has `include=reservationGroup`.
     * @return a {@link ReservationWithRelationsReservationGroup}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsReservationGroup getReservationGroup() {
        return this.reservationGroup;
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
     * Gets the sendConfirmationEmails property value. The sendConfirmationEmails property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendConfirmationEmails() {
        return this.sendConfirmationEmails;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link ReservationWithRelationsSource}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsSource getSource() {
        return this.source;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link ReservationWithRelationsStatus}
     */
    @jakarta.annotation.Nullable
    public ReservationWithRelationsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the tasks property value. Only in the response when the request has `include=tasks`.
     * @return a {@link java.util.List<Task>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Task> getTasks() {
        return this.tasks;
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
        writer.writeCollectionOfObjectValues("accessMethods", this.getAccessMethods());
        writer.writeBooleanValue("allowOnlinePayments", this.getAllowOnlinePayments());
        writer.writeOffsetDateTimeValue("arrivalReminderSentAt", this.getArrivalReminderSentAt());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeOffsetDateTimeValue("balanceReminderSentAt", this.getBalanceReminderSentAt());
        writer.writeStringValue("bookingReference", this.getBookingReference());
        writer.writeObjectValue("bookingSnapshot", eu.tillor.sdk.internal.Json.toNode(this.getBookingSnapshot()));
        writer.writeOffsetDateTimeValue("canceledAt", this.getCanceledAt());
        writer.writeOffsetDateTimeValue("checkedInAt", this.getCheckedInAt());
        writer.writeOffsetDateTimeValue("checkedOutAt", this.getCheckedOutAt());
        writer.writeOffsetDateTimeValue("checkIn", this.getCheckIn());
        writer.writeOffsetDateTimeValue("checkOut", this.getCheckOut());
        writer.writeOffsetDateTimeValue("checkoutFollowUpSentAt", this.getCheckoutFollowUpSentAt());
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeCollectionOfObjectValues("extras", this.getExtras());
        writer.writeCollectionOfObjectValues("guestSegments", this.getGuestSegments());
        writer.writeOffsetDateTimeValue("holdExpiresAt", this.getHoldExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("invoiceId", this.getInvoiceId());
        writer.writeCollectionOfObjectValues("invoiceItems", this.getInvoiceItems());
        writer.writeCollectionOfPrimitiveValues("licensePlates", this.getLicensePlates());
        writer.writeStringValue("note", this.getNote());
        writer.writeDoubleValue("numberOfAdults", this.getNumberOfAdults());
        writer.writeDoubleValue("numberOfAnimals", this.getNumberOfAnimals());
        writer.writeDoubleValue("numberOfChildren", this.getNumberOfChildren());
        writer.writeDoubleValue("numberOfToddlers", this.getNumberOfToddlers());
        writer.writeCollectionOfObjectValues("occupations", this.getOccupations());
        writer.writeOffsetDateTimeValue("paidUntil", this.getPaidUntil());
        writer.writeOffsetDateTimeValue("pendingPaymentMailSentAt", this.getPendingPaymentMailSentAt());
        writer.writeObjectValue("preferredTerrain", this.getPreferredTerrain());
        writer.writeStringValue("preferredTerrainId", this.getPreferredTerrainId());
        writer.writeObjectValue("promoCodeRedemption", this.getPromoCodeRedemption());
        writer.writeObjectValue("reservationGroup", this.getReservationGroup());
        writer.writeStringValue("reservationGroupId", this.getReservationGroupId());
        writer.writeBooleanValue("sendConfirmationEmails", this.getSendConfirmationEmails());
        writer.writeEnumValue("source", this.getSource());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethods property value. Only in the response when the request has `include=accessMethods`.
     * @param value Value to set for the accessMethods property.
     */
    public void setAccessMethods(@jakarta.annotation.Nullable final java.util.List<AccessMethod> value) {
        this.accessMethods = value;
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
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
     * Sets the comments property value. Only in the response when the request has `include=comments`.
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.comments = value;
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
    public void setCustomer(@jakarta.annotation.Nullable final ReservationWithRelationsCustomer value) {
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
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final String value) {
        this.displayId = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the extras property value. Only in the response when the request has `include=extras`.
     * @param value Value to set for the extras property.
     */
    public void setExtras(@jakarta.annotation.Nullable final java.util.List<ReservationExtra> value) {
        this.extras = value;
    }
    /**
     * Sets the guestSegments property value. Only in the response when the request has `include=guestSegments`.
     * @param value Value to set for the guestSegments property.
     */
    public void setGuestSegments(@jakarta.annotation.Nullable final java.util.List<ReservationGuestSegment> value) {
        this.guestSegments = value;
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
     * Sets the invoice property value. Only in the response when the request has `include=invoice`.
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final ReservationWithRelationsInvoice value) {
        this.invoice = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.invoiceId = value;
    }
    /**
     * Sets the invoiceItems property value. Only in the response when the request has `include=invoiceItems`.
     * @param value Value to set for the invoiceItems property.
     */
    public void setInvoiceItems(@jakarta.annotation.Nullable final java.util.List<InvoiceItem> value) {
        this.invoiceItems = value;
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
     * Sets the occupations property value. Only in the response when the request has `include=occupations`.
     * @param value Value to set for the occupations property.
     */
    public void setOccupations(@jakarta.annotation.Nullable final java.util.List<Occupation> value) {
        this.occupations = value;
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
     * Sets the preferredTerrain property value. Only in the response when the request has `include=preferredTerrain`.
     * @param value Value to set for the preferredTerrain property.
     */
    public void setPreferredTerrain(@jakarta.annotation.Nullable final ReservationWithRelationsPreferredTerrain value) {
        this.preferredTerrain = value;
    }
    /**
     * Sets the preferredTerrainId property value. The preferredTerrainId property
     * @param value Value to set for the preferredTerrainId property.
     */
    public void setPreferredTerrainId(@jakarta.annotation.Nullable final String value) {
        this.preferredTerrainId = value;
    }
    /**
     * Sets the promoCodeRedemption property value. Only in the response when the request has `include=promoCodeRedemption`.
     * @param value Value to set for the promoCodeRedemption property.
     */
    public void setPromoCodeRedemption(@jakarta.annotation.Nullable final ReservationWithRelationsPromoCodeRedemption value) {
        this.promoCodeRedemption = value;
    }
    /**
     * Sets the reservationGroup property value. Only in the response when the request has `include=reservationGroup`.
     * @param value Value to set for the reservationGroup property.
     */
    public void setReservationGroup(@jakarta.annotation.Nullable final ReservationWithRelationsReservationGroup value) {
        this.reservationGroup = value;
    }
    /**
     * Sets the reservationGroupId property value. The reservationGroupId property
     * @param value Value to set for the reservationGroupId property.
     */
    public void setReservationGroupId(@jakarta.annotation.Nullable final String value) {
        this.reservationGroupId = value;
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
    public void setSource(@jakarta.annotation.Nullable final ReservationWithRelationsSource value) {
        this.source = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final ReservationWithRelationsStatus value) {
        this.status = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
