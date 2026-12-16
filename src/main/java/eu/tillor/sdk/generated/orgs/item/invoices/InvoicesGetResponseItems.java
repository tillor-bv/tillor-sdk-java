package eu.tillor.sdk.generated.orgs.item.invoices;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.Comment;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.Invoice;
import eu.tillor.sdk.generated.models.InvoiceItem;
import eu.tillor.sdk.generated.models.MeterConsumptionBatch;
import eu.tillor.sdk.generated.models.NotificationDelivery;
import eu.tillor.sdk.generated.models.Payment;
import eu.tillor.sdk.generated.models.PaymentGroup;
import eu.tillor.sdk.generated.models.PrintQueueJob;
import eu.tillor.sdk.generated.models.Reservation;
import eu.tillor.sdk.generated.models.ReservationGroup;
import eu.tillor.sdk.generated.models.Task;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InvoicesGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountOutstanding property
     */
    private Double amountOutstanding;
    /**
     * The amountPaid property
     */
    private Double amountPaid;
    /**
     * The amountSubtotal property
     */
    private Double amountSubtotal;
    /**
     * The amountTax property
     */
    private Double amountTax;
    /**
     * The amountTotal property
     */
    private Double amountTotal;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * Only in the response when the request has `include=bookedBy`.
     */
    private InvoicesGetResponseItemsBookedBy bookedBy;
    /**
     * The bookedById property
     */
    private String bookedById;
    /**
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<Comment> comments;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currency property
     */
    private String currency;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private InvoicesGetResponseItemsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The displayId property
     */
    private String displayId;
    /**
     * The dueDate property
     */
    private OffsetDateTime dueDate;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The excludeFromAutomatedReminders property
     */
    private Boolean excludeFromAutomatedReminders;
    /**
     * The excludeFromAutomatedRemindersUntil property
     */
    private OffsetDateTime excludeFromAutomatedRemindersUntil;
    /**
     * The id property
     */
    private String id;
    /**
     * The internalNote property
     */
    private String internalNote;
    /**
     * The invoiceDate property
     */
    private OffsetDateTime invoiceDate;
    /**
     * Only in the response when the request has `include=items`.
     */
    private java.util.List<InvoiceItem> items;
    /**
     * Only in the response when the request has `include=mandate`.
     */
    private InvoicesGetResponseItemsMandate mandate;
    /**
     * The mandateCollectionScheduledAt property
     */
    private OffsetDateTime mandateCollectionScheduledAt;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * Only in the response when the request has `include=meterConsumptionBatches`.
     */
    private java.util.List<MeterConsumptionBatch> meterConsumptionBatches;
    /**
     * The note property
     */
    private String note;
    /**
     * Only in the response when the request has `include=notificationDeliveries`.
     */
    private java.util.List<NotificationDelivery> notificationDeliveries;
    /**
     * The originalDisplayId property
     */
    private String originalDisplayId;
    /**
     * The paidDate property
     */
    private OffsetDateTime paidDate;
    /**
     * Only in the response when the request has `include=paymentGroups`.
     */
    private java.util.List<PaymentGroup> paymentGroups;
    /**
     * Only in the response when the request has `include=paymentInfo`.
     */
    private InvoicesGetResponseItemsPaymentInfo paymentInfo;
    /**
     * Only in the response when the request has `include=payments`.
     */
    private java.util.List<Payment> payments;
    /**
     * The paymentStatus property
     */
    private InvoicesGetResponseItemsPaymentStatus paymentStatus;
    /**
     * The peppolDocumentId property
     */
    private String peppolDocumentId;
    /**
     * The peppolProvider property
     */
    private InvoicesGetResponseItemsPeppolProvider peppolProvider;
    /**
     * The peppolUblFolder property
     */
    private String peppolUblFolder;
    /**
     * The peppolUblKey property
     */
    private String peppolUblKey;
    /**
     * Only in the response when the request has `include=printQueueJobs`.
     */
    private java.util.List<PrintQueueJob> printQueueJobs;
    /**
     * Only in the response when the request has `include=reservationGroups`.
     */
    private java.util.List<ReservationGroup> reservationGroups;
    /**
     * Only in the response when the request has `include=reservations`.
     */
    private java.util.List<Reservation> reservations;
    /**
     * Only in the response when the request has `include=reversalInvoices`.
     */
    private java.util.List<Invoice> reversalInvoices;
    /**
     * Only in the response when the request has `include=reversedFromInvoice`.
     */
    private InvoicesGetResponseItemsReversedFromInvoice reversedFromInvoice;
    /**
     * The reversedFromInvoiceId property
     */
    private String reversedFromInvoiceId;
    /**
     * The status property
     */
    private InvoicesGetResponseItemsStatus status;
    /**
     * The structuredCommunication property
     */
    private String structuredCommunication;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * The type property
     */
    private InvoicesGetResponseItemsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link InvoicesGetResponseItems} and sets the default values.
     */
    public InvoicesGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoicesGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static InvoicesGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoicesGetResponseItems();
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
     * Gets the amountOutstanding property value. The amountOutstanding property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountOutstanding() {
        return this.amountOutstanding;
    }
    /**
     * Gets the amountPaid property value. The amountPaid property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPaid() {
        return this.amountPaid;
    }
    /**
     * Gets the amountSubtotal property value. The amountSubtotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountSubtotal() {
        return this.amountSubtotal;
    }
    /**
     * Gets the amountTax property value. The amountTax property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTax() {
        return this.amountTax;
    }
    /**
     * Gets the amountTotal property value. The amountTotal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountTotal() {
        return this.amountTotal;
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
     * Gets the bookedBy property value. Only in the response when the request has `include=bookedBy`.
     * @return a {@link InvoicesGetResponseItemsBookedBy}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsBookedBy getBookedBy() {
        return this.bookedBy;
    }
    /**
     * Gets the bookedById property value. The bookedById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBookedById() {
        return this.bookedById;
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
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link InvoicesGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsCustomer getCustomer() {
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
     * Gets the displayId property value. The displayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayId() {
        return this.displayId;
    }
    /**
     * Gets the dueDate property value. The dueDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDueDate() {
        return this.dueDate;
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
     * Gets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getExcludeFromAutomatedReminders() {
        return this.excludeFromAutomatedReminders;
    }
    /**
     * Gets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExcludeFromAutomatedRemindersUntil() {
        return this.excludeFromAutomatedRemindersUntil;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(49);
        deserializerMap.put("amountOutstanding", (n) -> { this.setAmountOutstanding(n.getDoubleValue()); });
        deserializerMap.put("amountPaid", (n) -> { this.setAmountPaid(n.getDoubleValue()); });
        deserializerMap.put("amountSubtotal", (n) -> { this.setAmountSubtotal(n.getDoubleValue()); });
        deserializerMap.put("amountTax", (n) -> { this.setAmountTax(n.getDoubleValue()); });
        deserializerMap.put("amountTotal", (n) -> { this.setAmountTotal(n.getDoubleValue()); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("bookedBy", (n) -> { this.setBookedBy(n.getObjectValue(InvoicesGetResponseItemsBookedBy::createFromDiscriminatorValue)); });
        deserializerMap.put("bookedById", (n) -> { this.setBookedById(n.getStringValue()); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(InvoicesGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getStringValue()); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("excludeFromAutomatedReminders", (n) -> { this.setExcludeFromAutomatedReminders(n.getBooleanValue()); });
        deserializerMap.put("excludeFromAutomatedRemindersUntil", (n) -> { this.setExcludeFromAutomatedRemindersUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("internalNote", (n) -> { this.setInternalNote(n.getStringValue()); });
        deserializerMap.put("invoiceDate", (n) -> { this.setInvoiceDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(InvoiceItem::createFromDiscriminatorValue)); });
        deserializerMap.put("mandate", (n) -> { this.setMandate(n.getObjectValue(InvoicesGetResponseItemsMandate::createFromDiscriminatorValue)); });
        deserializerMap.put("mandateCollectionScheduledAt", (n) -> { this.setMandateCollectionScheduledAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("meterConsumptionBatches", (n) -> { this.setMeterConsumptionBatches(n.getCollectionOfObjectValues(MeterConsumptionBatch::createFromDiscriminatorValue)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("notificationDeliveries", (n) -> { this.setNotificationDeliveries(n.getCollectionOfObjectValues(NotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("originalDisplayId", (n) -> { this.setOriginalDisplayId(n.getStringValue()); });
        deserializerMap.put("paidDate", (n) -> { this.setPaidDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("paymentGroups", (n) -> { this.setPaymentGroups(n.getCollectionOfObjectValues(PaymentGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentInfo", (n) -> { this.setPaymentInfo(n.getObjectValue(InvoicesGetResponseItemsPaymentInfo::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentStatus", (n) -> { this.setPaymentStatus(n.getEnumValue(InvoicesGetResponseItemsPaymentStatus::forValue)); });
        deserializerMap.put("payments", (n) -> { this.setPayments(n.getCollectionOfObjectValues(Payment::createFromDiscriminatorValue)); });
        deserializerMap.put("peppolDocumentId", (n) -> { this.setPeppolDocumentId(n.getStringValue()); });
        deserializerMap.put("peppolProvider", (n) -> { this.setPeppolProvider(n.getEnumValue(InvoicesGetResponseItemsPeppolProvider::forValue)); });
        deserializerMap.put("peppolUblFolder", (n) -> { this.setPeppolUblFolder(n.getStringValue()); });
        deserializerMap.put("peppolUblKey", (n) -> { this.setPeppolUblKey(n.getStringValue()); });
        deserializerMap.put("printQueueJobs", (n) -> { this.setPrintQueueJobs(n.getCollectionOfObjectValues(PrintQueueJob::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationGroups", (n) -> { this.setReservationGroups(n.getCollectionOfObjectValues(ReservationGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("reservations", (n) -> { this.setReservations(n.getCollectionOfObjectValues(Reservation::createFromDiscriminatorValue)); });
        deserializerMap.put("reversalInvoices", (n) -> { this.setReversalInvoices(n.getCollectionOfObjectValues(Invoice::createFromDiscriminatorValue)); });
        deserializerMap.put("reversedFromInvoice", (n) -> { this.setReversedFromInvoice(n.getObjectValue(InvoicesGetResponseItemsReversedFromInvoice::createFromDiscriminatorValue)); });
        deserializerMap.put("reversedFromInvoiceId", (n) -> { this.setReversedFromInvoiceId(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(InvoicesGetResponseItemsStatus::forValue)); });
        deserializerMap.put("structuredCommunication", (n) -> { this.setStructuredCommunication(n.getStringValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(InvoicesGetResponseItemsType::forValue)); });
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
     * Gets the internalNote property value. The internalNote property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInternalNote() {
        return this.internalNote;
    }
    /**
     * Gets the invoiceDate property value. The invoiceDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInvoiceDate() {
        return this.invoiceDate;
    }
    /**
     * Gets the items property value. Only in the response when the request has `include=items`.
     * @return a {@link java.util.List<InvoiceItem>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InvoiceItem> getItems() {
        return this.items;
    }
    /**
     * Gets the mandate property value. Only in the response when the request has `include=mandate`.
     * @return a {@link InvoicesGetResponseItemsMandate}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsMandate getMandate() {
        return this.mandate;
    }
    /**
     * Gets the mandateCollectionScheduledAt property value. The mandateCollectionScheduledAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getMandateCollectionScheduledAt() {
        return this.mandateCollectionScheduledAt;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMandateId() {
        return this.mandateId;
    }
    /**
     * Gets the meterConsumptionBatches property value. Only in the response when the request has `include=meterConsumptionBatches`.
     * @return a {@link java.util.List<MeterConsumptionBatch>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterConsumptionBatch> getMeterConsumptionBatches() {
        return this.meterConsumptionBatches;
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
     * Gets the notificationDeliveries property value. Only in the response when the request has `include=notificationDeliveries`.
     * @return a {@link java.util.List<NotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NotificationDelivery> getNotificationDeliveries() {
        return this.notificationDeliveries;
    }
    /**
     * Gets the originalDisplayId property value. The originalDisplayId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOriginalDisplayId() {
        return this.originalDisplayId;
    }
    /**
     * Gets the paidDate property value. The paidDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPaidDate() {
        return this.paidDate;
    }
    /**
     * Gets the paymentGroups property value. Only in the response when the request has `include=paymentGroups`.
     * @return a {@link java.util.List<PaymentGroup>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PaymentGroup> getPaymentGroups() {
        return this.paymentGroups;
    }
    /**
     * Gets the paymentInfo property value. Only in the response when the request has `include=paymentInfo`.
     * @return a {@link InvoicesGetResponseItemsPaymentInfo}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsPaymentInfo getPaymentInfo() {
        return this.paymentInfo;
    }
    /**
     * Gets the payments property value. Only in the response when the request has `include=payments`.
     * @return a {@link java.util.List<Payment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Payment> getPayments() {
        return this.payments;
    }
    /**
     * Gets the paymentStatus property value. The paymentStatus property
     * @return a {@link InvoicesGetResponseItemsPaymentStatus}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsPaymentStatus getPaymentStatus() {
        return this.paymentStatus;
    }
    /**
     * Gets the peppolDocumentId property value. The peppolDocumentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeppolDocumentId() {
        return this.peppolDocumentId;
    }
    /**
     * Gets the peppolProvider property value. The peppolProvider property
     * @return a {@link InvoicesGetResponseItemsPeppolProvider}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsPeppolProvider getPeppolProvider() {
        return this.peppolProvider;
    }
    /**
     * Gets the peppolUblFolder property value. The peppolUblFolder property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeppolUblFolder() {
        return this.peppolUblFolder;
    }
    /**
     * Gets the peppolUblKey property value. The peppolUblKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeppolUblKey() {
        return this.peppolUblKey;
    }
    /**
     * Gets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @return a {@link java.util.List<PrintQueueJob>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PrintQueueJob> getPrintQueueJobs() {
        return this.printQueueJobs;
    }
    /**
     * Gets the reservationGroups property value. Only in the response when the request has `include=reservationGroups`.
     * @return a {@link java.util.List<ReservationGroup>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ReservationGroup> getReservationGroups() {
        return this.reservationGroups;
    }
    /**
     * Gets the reservations property value. Only in the response when the request has `include=reservations`.
     * @return a {@link java.util.List<Reservation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Reservation> getReservations() {
        return this.reservations;
    }
    /**
     * Gets the reversalInvoices property value. Only in the response when the request has `include=reversalInvoices`.
     * @return a {@link java.util.List<Invoice>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Invoice> getReversalInvoices() {
        return this.reversalInvoices;
    }
    /**
     * Gets the reversedFromInvoice property value. Only in the response when the request has `include=reversedFromInvoice`.
     * @return a {@link InvoicesGetResponseItemsReversedFromInvoice}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsReversedFromInvoice getReversedFromInvoice() {
        return this.reversedFromInvoice;
    }
    /**
     * Gets the reversedFromInvoiceId property value. The reversedFromInvoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReversedFromInvoiceId() {
        return this.reversedFromInvoiceId;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link InvoicesGetResponseItemsStatus}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the structuredCommunication property value. The structuredCommunication property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStructuredCommunication() {
        return this.structuredCommunication;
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
     * Gets the type property value. The type property
     * @return a {@link InvoicesGetResponseItemsType}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseItemsType getType() {
        return this.type;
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
        writer.writeDoubleValue("amountOutstanding", this.getAmountOutstanding());
        writer.writeDoubleValue("amountPaid", this.getAmountPaid());
        writer.writeDoubleValue("amountSubtotal", this.getAmountSubtotal());
        writer.writeDoubleValue("amountTax", this.getAmountTax());
        writer.writeDoubleValue("amountTotal", this.getAmountTotal());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeObjectValue("bookedBy", this.getBookedBy());
        writer.writeStringValue("bookedById", this.getBookedById());
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("displayId", this.getDisplayId());
        writer.writeOffsetDateTimeValue("dueDate", this.getDueDate());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeBooleanValue("excludeFromAutomatedReminders", this.getExcludeFromAutomatedReminders());
        writer.writeOffsetDateTimeValue("excludeFromAutomatedRemindersUntil", this.getExcludeFromAutomatedRemindersUntil());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("internalNote", this.getInternalNote());
        writer.writeOffsetDateTimeValue("invoiceDate", this.getInvoiceDate());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeObjectValue("mandate", this.getMandate());
        writer.writeOffsetDateTimeValue("mandateCollectionScheduledAt", this.getMandateCollectionScheduledAt());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeCollectionOfObjectValues("meterConsumptionBatches", this.getMeterConsumptionBatches());
        writer.writeStringValue("note", this.getNote());
        writer.writeCollectionOfObjectValues("notificationDeliveries", this.getNotificationDeliveries());
        writer.writeStringValue("originalDisplayId", this.getOriginalDisplayId());
        writer.writeOffsetDateTimeValue("paidDate", this.getPaidDate());
        writer.writeCollectionOfObjectValues("paymentGroups", this.getPaymentGroups());
        writer.writeObjectValue("paymentInfo", this.getPaymentInfo());
        writer.writeCollectionOfObjectValues("payments", this.getPayments());
        writer.writeEnumValue("paymentStatus", this.getPaymentStatus());
        writer.writeStringValue("peppolDocumentId", this.getPeppolDocumentId());
        writer.writeEnumValue("peppolProvider", this.getPeppolProvider());
        writer.writeStringValue("peppolUblFolder", this.getPeppolUblFolder());
        writer.writeStringValue("peppolUblKey", this.getPeppolUblKey());
        writer.writeCollectionOfObjectValues("printQueueJobs", this.getPrintQueueJobs());
        writer.writeCollectionOfObjectValues("reservationGroups", this.getReservationGroups());
        writer.writeCollectionOfObjectValues("reservations", this.getReservations());
        writer.writeCollectionOfObjectValues("reversalInvoices", this.getReversalInvoices());
        writer.writeObjectValue("reversedFromInvoice", this.getReversedFromInvoice());
        writer.writeStringValue("reversedFromInvoiceId", this.getReversedFromInvoiceId());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("structuredCommunication", this.getStructuredCommunication());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the amountOutstanding property value. The amountOutstanding property
     * @param value Value to set for the amountOutstanding property.
     */
    public void setAmountOutstanding(@jakarta.annotation.Nullable final Double value) {
        this.amountOutstanding = value;
    }
    /**
     * Sets the amountPaid property value. The amountPaid property
     * @param value Value to set for the amountPaid property.
     */
    public void setAmountPaid(@jakarta.annotation.Nullable final Double value) {
        this.amountPaid = value;
    }
    /**
     * Sets the amountSubtotal property value. The amountSubtotal property
     * @param value Value to set for the amountSubtotal property.
     */
    public void setAmountSubtotal(@jakarta.annotation.Nullable final Double value) {
        this.amountSubtotal = value;
    }
    /**
     * Sets the amountTax property value. The amountTax property
     * @param value Value to set for the amountTax property.
     */
    public void setAmountTax(@jakarta.annotation.Nullable final Double value) {
        this.amountTax = value;
    }
    /**
     * Sets the amountTotal property value. The amountTotal property
     * @param value Value to set for the amountTotal property.
     */
    public void setAmountTotal(@jakarta.annotation.Nullable final Double value) {
        this.amountTotal = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the bookedBy property value. Only in the response when the request has `include=bookedBy`.
     * @param value Value to set for the bookedBy property.
     */
    public void setBookedBy(@jakarta.annotation.Nullable final InvoicesGetResponseItemsBookedBy value) {
        this.bookedBy = value;
    }
    /**
     * Sets the bookedById property value. The bookedById property
     * @param value Value to set for the bookedById property.
     */
    public void setBookedById(@jakarta.annotation.Nullable final String value) {
        this.bookedById = value;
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
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final InvoicesGetResponseItemsCustomer value) {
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
     * Sets the displayId property value. The displayId property
     * @param value Value to set for the displayId property.
     */
    public void setDisplayId(@jakarta.annotation.Nullable final String value) {
        this.displayId = value;
    }
    /**
     * Sets the dueDate property value. The dueDate property
     * @param value Value to set for the dueDate property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.dueDate = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @param value Value to set for the excludeFromAutomatedReminders property.
     */
    public void setExcludeFromAutomatedReminders(@jakarta.annotation.Nullable final Boolean value) {
        this.excludeFromAutomatedReminders = value;
    }
    /**
     * Sets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @param value Value to set for the excludeFromAutomatedRemindersUntil property.
     */
    public void setExcludeFromAutomatedRemindersUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.excludeFromAutomatedRemindersUntil = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the internalNote property value. The internalNote property
     * @param value Value to set for the internalNote property.
     */
    public void setInternalNote(@jakarta.annotation.Nullable final String value) {
        this.internalNote = value;
    }
    /**
     * Sets the invoiceDate property value. The invoiceDate property
     * @param value Value to set for the invoiceDate property.
     */
    public void setInvoiceDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.invoiceDate = value;
    }
    /**
     * Sets the items property value. Only in the response when the request has `include=items`.
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<InvoiceItem> value) {
        this.items = value;
    }
    /**
     * Sets the mandate property value. Only in the response when the request has `include=mandate`.
     * @param value Value to set for the mandate property.
     */
    public void setMandate(@jakarta.annotation.Nullable final InvoicesGetResponseItemsMandate value) {
        this.mandate = value;
    }
    /**
     * Sets the mandateCollectionScheduledAt property value. The mandateCollectionScheduledAt property
     * @param value Value to set for the mandateCollectionScheduledAt property.
     */
    public void setMandateCollectionScheduledAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.mandateCollectionScheduledAt = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the meterConsumptionBatches property value. Only in the response when the request has `include=meterConsumptionBatches`.
     * @param value Value to set for the meterConsumptionBatches property.
     */
    public void setMeterConsumptionBatches(@jakarta.annotation.Nullable final java.util.List<MeterConsumptionBatch> value) {
        this.meterConsumptionBatches = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the notificationDeliveries property value. Only in the response when the request has `include=notificationDeliveries`.
     * @param value Value to set for the notificationDeliveries property.
     */
    public void setNotificationDeliveries(@jakarta.annotation.Nullable final java.util.List<NotificationDelivery> value) {
        this.notificationDeliveries = value;
    }
    /**
     * Sets the originalDisplayId property value. The originalDisplayId property
     * @param value Value to set for the originalDisplayId property.
     */
    public void setOriginalDisplayId(@jakarta.annotation.Nullable final String value) {
        this.originalDisplayId = value;
    }
    /**
     * Sets the paidDate property value. The paidDate property
     * @param value Value to set for the paidDate property.
     */
    public void setPaidDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.paidDate = value;
    }
    /**
     * Sets the paymentGroups property value. Only in the response when the request has `include=paymentGroups`.
     * @param value Value to set for the paymentGroups property.
     */
    public void setPaymentGroups(@jakarta.annotation.Nullable final java.util.List<PaymentGroup> value) {
        this.paymentGroups = value;
    }
    /**
     * Sets the paymentInfo property value. Only in the response when the request has `include=paymentInfo`.
     * @param value Value to set for the paymentInfo property.
     */
    public void setPaymentInfo(@jakarta.annotation.Nullable final InvoicesGetResponseItemsPaymentInfo value) {
        this.paymentInfo = value;
    }
    /**
     * Sets the payments property value. Only in the response when the request has `include=payments`.
     * @param value Value to set for the payments property.
     */
    public void setPayments(@jakarta.annotation.Nullable final java.util.List<Payment> value) {
        this.payments = value;
    }
    /**
     * Sets the paymentStatus property value. The paymentStatus property
     * @param value Value to set for the paymentStatus property.
     */
    public void setPaymentStatus(@jakarta.annotation.Nullable final InvoicesGetResponseItemsPaymentStatus value) {
        this.paymentStatus = value;
    }
    /**
     * Sets the peppolDocumentId property value. The peppolDocumentId property
     * @param value Value to set for the peppolDocumentId property.
     */
    public void setPeppolDocumentId(@jakarta.annotation.Nullable final String value) {
        this.peppolDocumentId = value;
    }
    /**
     * Sets the peppolProvider property value. The peppolProvider property
     * @param value Value to set for the peppolProvider property.
     */
    public void setPeppolProvider(@jakarta.annotation.Nullable final InvoicesGetResponseItemsPeppolProvider value) {
        this.peppolProvider = value;
    }
    /**
     * Sets the peppolUblFolder property value. The peppolUblFolder property
     * @param value Value to set for the peppolUblFolder property.
     */
    public void setPeppolUblFolder(@jakarta.annotation.Nullable final String value) {
        this.peppolUblFolder = value;
    }
    /**
     * Sets the peppolUblKey property value. The peppolUblKey property
     * @param value Value to set for the peppolUblKey property.
     */
    public void setPeppolUblKey(@jakarta.annotation.Nullable final String value) {
        this.peppolUblKey = value;
    }
    /**
     * Sets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @param value Value to set for the printQueueJobs property.
     */
    public void setPrintQueueJobs(@jakarta.annotation.Nullable final java.util.List<PrintQueueJob> value) {
        this.printQueueJobs = value;
    }
    /**
     * Sets the reservationGroups property value. Only in the response when the request has `include=reservationGroups`.
     * @param value Value to set for the reservationGroups property.
     */
    public void setReservationGroups(@jakarta.annotation.Nullable final java.util.List<ReservationGroup> value) {
        this.reservationGroups = value;
    }
    /**
     * Sets the reservations property value. Only in the response when the request has `include=reservations`.
     * @param value Value to set for the reservations property.
     */
    public void setReservations(@jakarta.annotation.Nullable final java.util.List<Reservation> value) {
        this.reservations = value;
    }
    /**
     * Sets the reversalInvoices property value. Only in the response when the request has `include=reversalInvoices`.
     * @param value Value to set for the reversalInvoices property.
     */
    public void setReversalInvoices(@jakarta.annotation.Nullable final java.util.List<Invoice> value) {
        this.reversalInvoices = value;
    }
    /**
     * Sets the reversedFromInvoice property value. Only in the response when the request has `include=reversedFromInvoice`.
     * @param value Value to set for the reversedFromInvoice property.
     */
    public void setReversedFromInvoice(@jakarta.annotation.Nullable final InvoicesGetResponseItemsReversedFromInvoice value) {
        this.reversedFromInvoice = value;
    }
    /**
     * Sets the reversedFromInvoiceId property value. The reversedFromInvoiceId property
     * @param value Value to set for the reversedFromInvoiceId property.
     */
    public void setReversedFromInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.reversedFromInvoiceId = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final InvoicesGetResponseItemsStatus value) {
        this.status = value;
    }
    /**
     * Sets the structuredCommunication property value. The structuredCommunication property
     * @param value Value to set for the structuredCommunication property.
     */
    public void setStructuredCommunication(@jakarta.annotation.Nullable final String value) {
        this.structuredCommunication = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final InvoicesGetResponseItemsType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
