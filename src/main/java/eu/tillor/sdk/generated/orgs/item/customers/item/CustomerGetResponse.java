package eu.tillor.sdk.generated.orgs.item.customers.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.AccessLogEntry;
import eu.tillor.sdk.generated.models.AccessMethod;
import eu.tillor.sdk.generated.models.AccessMethodOperation;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.Comment;
import eu.tillor.sdk.generated.models.Contact;
import eu.tillor.sdk.generated.models.CustomerLedgerOpeningBalance;
import eu.tillor.sdk.generated.models.CustomerPortalSession;
import eu.tillor.sdk.generated.models.Document;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.IdentityDocumentScan;
import eu.tillor.sdk.generated.models.InboxThread;
import eu.tillor.sdk.generated.models.Invoice;
import eu.tillor.sdk.generated.models.Mandate;
import eu.tillor.sdk.generated.models.MandateAgreement;
import eu.tillor.sdk.generated.models.MeterConsumptionBatch;
import eu.tillor.sdk.generated.models.MeterWithLastReading;
import eu.tillor.sdk.generated.models.NfcTag;
import eu.tillor.sdk.generated.models.NotificationDelivery;
import eu.tillor.sdk.generated.models.Occupation;
import eu.tillor.sdk.generated.models.Payment;
import eu.tillor.sdk.generated.models.PeppolRecipient;
import eu.tillor.sdk.generated.models.Reservation;
import eu.tillor.sdk.generated.models.ReservationGroup;
import eu.tillor.sdk.generated.models.SignatureRequest;
import eu.tillor.sdk.generated.models.Task;
import eu.tillor.sdk.generated.models.Terrain;
import eu.tillor.sdk.generated.models.VehiclePresence;
import eu.tillor.sdk.generated.models.VoipCall;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomerGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessLogEntries`.
     */
    private java.util.List<AccessLogEntry> accessLogEntries;
    /**
     * Only in the response when the request has `include=accessMethodOperationTargets`.
     */
    private java.util.List<AccessMethodOperation> accessMethodOperationTargets;
    /**
     * Only in the response when the request has `include=accessMethods`.
     */
    private java.util.List<AccessMethod> accessMethods;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private String address;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The birthday property
     */
    private OffsetDateTime birthday;
    /**
     * The birthplace property
     */
    private String birthplace;
    /**
     * Only in the response when the request has `include=bookingPromoCodeRedemptions`.
     */
    private java.util.List<CustomerGetResponseBookingPromoCodeRedemptions> bookingPromoCodeRedemptions;
    /**
     * The city property
     */
    private String city;
    /**
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<Comment> comments;
    /**
     * Only in the response when the request has `include=communicationSettings`.
     */
    private CustomerGetResponseCommunicationSettings communicationSettings;
    /**
     * The consentToCommunications property
     */
    private Boolean consentToCommunications;
    /**
     * The consentToMarketing property
     */
    private Boolean consentToMarketing;
    /**
     * Only in the response when the request has `include=consumption`.
     */
    private CustomerGetResponseConsumption consumption;
    /**
     * Only in the response when the request has `include=contacts`.
     */
    private java.util.List<Contact> contacts;
    /**
     * The country property
     */
    private String country;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerType property
     */
    private CustomerGetResponseCustomerType customerType;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The displayId property
     */
    private Double displayId;
    /**
     * Only in the response when the request has `include=documents`.
     */
    private java.util.List<Document> documents;
    /**
     * The email property
     */
    private String email;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The firstName property
     */
    private String firstName;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=identityDocumentScanMatchSuggestions`.
     */
    private java.util.List<IdentityDocumentScan> identityDocumentScanMatchSuggestions;
    /**
     * Only in the response when the request has `include=identityDocumentScans`.
     */
    private java.util.List<IdentityDocumentScan> identityDocumentScans;
    /**
     * Only in the response when the request has `include=inboxThreads`.
     */
    private java.util.List<InboxThread> inboxThreads;
    /**
     * Only in the response when the request has `include=invoices`.
     */
    private java.util.List<Invoice> invoices;
    /**
     * Only in the response when the request has `include=invoicingSettings`.
     */
    private CustomerGetResponseInvoicingSettings invoicingSettings;
    /**
     * The lastName property
     */
    private String lastName;
    /**
     * Only in the response when the request has `include=ledgerOpeningBalances`.
     */
    private java.util.List<CustomerLedgerOpeningBalance> ledgerOpeningBalances;
    /**
     * The locale property
     */
    private String locale;
    /**
     * Only in the response when the request has `include=mandateAgreements`.
     */
    private java.util.List<MandateAgreement> mandateAgreements;
    /**
     * Only in the response when the request has `include=mandates`.
     */
    private java.util.List<Mandate> mandates;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * Only in the response when the request has `include=meterConsumptionBatches`.
     */
    private java.util.List<MeterConsumptionBatch> meterConsumptionBatches;
    /**
     * Only in the response when the request has `include=meters`.
     */
    private java.util.List<MeterWithLastReading> meters;
    /**
     * Only in the response when the request has `include=mollieCustomer`.
     */
    private CustomerGetResponseMollieCustomer mollieCustomer;
    /**
     * Only in the response when the request has `include=nfcTags`.
     */
    private java.util.List<NfcTag> nfcTags;
    /**
     * The notes property
     */
    private String notes;
    /**
     * Only in the response when the request has `include=notificationDeliveries`.
     */
    private java.util.List<NotificationDelivery> notificationDeliveries;
    /**
     * Only in the response when the request has `include=occupations`.
     */
    private java.util.List<Occupation> occupations;
    /**
     * Only in the response when the request has `include=payments`.
     */
    private java.util.List<Payment> payments;
    /**
     * Only in the response when the request has `include=peppolRecipients`.
     */
    private java.util.List<PeppolRecipient> peppolRecipients;
    /**
     * The personalNumber property
     */
    private String personalNumber;
    /**
     * The phone property
     */
    private String phone;
    /**
     * Only in the response when the request has `include=portalSessions`.
     */
    private java.util.List<CustomerPortalSession> portalSessions;
    /**
     * The profession property
     */
    private String profession;
    /**
     * Only in the response when the request has `include=reservationGroups`.
     */
    private java.util.List<ReservationGroup> reservationGroups;
    /**
     * Only in the response when the request has `include=reservations`.
     */
    private java.util.List<Reservation> reservations;
    /**
     * Only in the response when the request has `include=signatureRequests`.
     */
    private java.util.List<SignatureRequest> signatureRequests;
    /**
     * The state property
     */
    private String state;
    /**
     * The status property
     */
    private CustomerGetResponseStatus status;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * Only in the response when the request has `include=terrains`.
     */
    private java.util.List<Terrain> terrains;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The vatNumber property
     */
    private String vatNumber;
    /**
     * Only in the response when the request has `include=vehiclePresences`.
     */
    private java.util.List<VehiclePresence> vehiclePresences;
    /**
     * Only in the response when the request has `include=voipCalls`.
     */
    private java.util.List<VoipCall> voipCalls;
    /**
     * The zipCode property
     */
    private String zipCode;
    /**
     * Instantiates a new {@link CustomerGetResponse} and sets the default values.
     */
    public CustomerGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomerGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CustomerGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomerGetResponse();
    }
    /**
     * Gets the accessLogEntries property value. Only in the response when the request has `include=accessLogEntries`.
     * @return a {@link java.util.List<AccessLogEntry>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessLogEntry> getAccessLogEntries() {
        return this.accessLogEntries;
    }
    /**
     * Gets the accessMethodOperationTargets property value. Only in the response when the request has `include=accessMethodOperationTargets`.
     * @return a {@link java.util.List<AccessMethodOperation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessMethodOperation> getAccessMethodOperationTargets() {
        return this.accessMethodOperationTargets;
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
     * Gets the address property value. The address property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAddress() {
        return this.address;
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
     * Gets the birthday property value. The birthday property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getBirthday() {
        return this.birthday;
    }
    /**
     * Gets the birthplace property value. The birthplace property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBirthplace() {
        return this.birthplace;
    }
    /**
     * Gets the bookingPromoCodeRedemptions property value. Only in the response when the request has `include=bookingPromoCodeRedemptions`.
     * @return a {@link java.util.List<CustomerGetResponseBookingPromoCodeRedemptions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomerGetResponseBookingPromoCodeRedemptions> getBookingPromoCodeRedemptions() {
        return this.bookingPromoCodeRedemptions;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCity() {
        return this.city;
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
     * Gets the communicationSettings property value. Only in the response when the request has `include=communicationSettings`.
     * @return a {@link CustomerGetResponseCommunicationSettings}
     */
    @jakarta.annotation.Nullable
    public CustomerGetResponseCommunicationSettings getCommunicationSettings() {
        return this.communicationSettings;
    }
    /**
     * Gets the consentToCommunications property value. The consentToCommunications property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsentToCommunications() {
        return this.consentToCommunications;
    }
    /**
     * Gets the consentToMarketing property value. The consentToMarketing property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsentToMarketing() {
        return this.consentToMarketing;
    }
    /**
     * Gets the consumption property value. Only in the response when the request has `include=consumption`.
     * @return a {@link CustomerGetResponseConsumption}
     */
    @jakarta.annotation.Nullable
    public CustomerGetResponseConsumption getConsumption() {
        return this.consumption;
    }
    /**
     * Gets the contacts property value. Only in the response when the request has `include=contacts`.
     * @return a {@link java.util.List<Contact>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Contact> getContacts() {
        return this.contacts;
    }
    /**
     * Gets the country property value. The country property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountry() {
        return this.country;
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
     * Gets the customerType property value. The customerType property
     * @return a {@link CustomerGetResponseCustomerType}
     */
    @jakarta.annotation.Nullable
    public CustomerGetResponseCustomerType getCustomerType() {
        return this.customerType;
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
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDisplayId() {
        return this.displayId;
    }
    /**
     * Gets the documents property value. Only in the response when the request has `include=documents`.
     * @return a {@link java.util.List<Document>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Document> getDocuments() {
        return this.documents;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(61);
        deserializerMap.put("accessLogEntries", (n) -> { this.setAccessLogEntries(n.getCollectionOfObjectValues(AccessLogEntry::createFromDiscriminatorValue)); });
        deserializerMap.put("accessMethodOperationTargets", (n) -> { this.setAccessMethodOperationTargets(n.getCollectionOfObjectValues(AccessMethodOperation::createFromDiscriminatorValue)); });
        deserializerMap.put("accessMethods", (n) -> { this.setAccessMethods(n.getCollectionOfObjectValues(AccessMethod::createFromDiscriminatorValue)); });
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getOffsetDateTimeValue()); });
        deserializerMap.put("birthplace", (n) -> { this.setBirthplace(n.getStringValue()); });
        deserializerMap.put("bookingPromoCodeRedemptions", (n) -> { this.setBookingPromoCodeRedemptions(n.getCollectionOfObjectValues(CustomerGetResponseBookingPromoCodeRedemptions::createFromDiscriminatorValue)); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getStringValue()); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("communicationSettings", (n) -> { this.setCommunicationSettings(n.getObjectValue(CustomerGetResponseCommunicationSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("consentToCommunications", (n) -> { this.setConsentToCommunications(n.getBooleanValue()); });
        deserializerMap.put("consentToMarketing", (n) -> { this.setConsentToMarketing(n.getBooleanValue()); });
        deserializerMap.put("consumption", (n) -> { this.setConsumption(n.getObjectValue(CustomerGetResponseConsumption::createFromDiscriminatorValue)); });
        deserializerMap.put("contacts", (n) -> { this.setContacts(n.getCollectionOfObjectValues(Contact::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customerType", (n) -> { this.setCustomerType(n.getEnumValue(CustomerGetResponseCustomerType::forValue)); });
        deserializerMap.put("displayId", (n) -> { this.setDisplayId(n.getDoubleValue()); });
        deserializerMap.put("documents", (n) -> { this.setDocuments(n.getCollectionOfObjectValues(Document::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("identityDocumentScanMatchSuggestions", (n) -> { this.setIdentityDocumentScanMatchSuggestions(n.getCollectionOfObjectValues(IdentityDocumentScan::createFromDiscriminatorValue)); });
        deserializerMap.put("identityDocumentScans", (n) -> { this.setIdentityDocumentScans(n.getCollectionOfObjectValues(IdentityDocumentScan::createFromDiscriminatorValue)); });
        deserializerMap.put("inboxThreads", (n) -> { this.setInboxThreads(n.getCollectionOfObjectValues(InboxThread::createFromDiscriminatorValue)); });
        deserializerMap.put("invoices", (n) -> { this.setInvoices(n.getCollectionOfObjectValues(Invoice::createFromDiscriminatorValue)); });
        deserializerMap.put("invoicingSettings", (n) -> { this.setInvoicingSettings(n.getObjectValue(CustomerGetResponseInvoicingSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getStringValue()); });
        deserializerMap.put("ledgerOpeningBalances", (n) -> { this.setLedgerOpeningBalances(n.getCollectionOfObjectValues(CustomerLedgerOpeningBalance::createFromDiscriminatorValue)); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("mandateAgreements", (n) -> { this.setMandateAgreements(n.getCollectionOfObjectValues(MandateAgreement::createFromDiscriminatorValue)); });
        deserializerMap.put("mandates", (n) -> { this.setMandates(n.getCollectionOfObjectValues(Mandate::createFromDiscriminatorValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterConsumptionBatches", (n) -> { this.setMeterConsumptionBatches(n.getCollectionOfObjectValues(MeterConsumptionBatch::createFromDiscriminatorValue)); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(MeterWithLastReading::createFromDiscriminatorValue)); });
        deserializerMap.put("mollieCustomer", (n) -> { this.setMollieCustomer(n.getObjectValue(CustomerGetResponseMollieCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("nfcTags", (n) -> { this.setNfcTags(n.getCollectionOfObjectValues(NfcTag::createFromDiscriminatorValue)); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getStringValue()); });
        deserializerMap.put("notificationDeliveries", (n) -> { this.setNotificationDeliveries(n.getCollectionOfObjectValues(NotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("occupations", (n) -> { this.setOccupations(n.getCollectionOfObjectValues(Occupation::createFromDiscriminatorValue)); });
        deserializerMap.put("payments", (n) -> { this.setPayments(n.getCollectionOfObjectValues(Payment::createFromDiscriminatorValue)); });
        deserializerMap.put("peppolRecipients", (n) -> { this.setPeppolRecipients(n.getCollectionOfObjectValues(PeppolRecipient::createFromDiscriminatorValue)); });
        deserializerMap.put("personalNumber", (n) -> { this.setPersonalNumber(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("portalSessions", (n) -> { this.setPortalSessions(n.getCollectionOfObjectValues(CustomerPortalSession::createFromDiscriminatorValue)); });
        deserializerMap.put("profession", (n) -> { this.setProfession(n.getStringValue()); });
        deserializerMap.put("reservationGroups", (n) -> { this.setReservationGroups(n.getCollectionOfObjectValues(ReservationGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("reservations", (n) -> { this.setReservations(n.getCollectionOfObjectValues(Reservation::createFromDiscriminatorValue)); });
        deserializerMap.put("signatureRequests", (n) -> { this.setSignatureRequests(n.getCollectionOfObjectValues(SignatureRequest::createFromDiscriminatorValue)); });
        deserializerMap.put("state", (n) -> { this.setState(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(CustomerGetResponseStatus::forValue)); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("terrains", (n) -> { this.setTerrains(n.getCollectionOfObjectValues(Terrain::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getStringValue()); });
        deserializerMap.put("vehiclePresences", (n) -> { this.setVehiclePresences(n.getCollectionOfObjectValues(VehiclePresence::createFromDiscriminatorValue)); });
        deserializerMap.put("voipCalls", (n) -> { this.setVoipCalls(n.getCollectionOfObjectValues(VoipCall::createFromDiscriminatorValue)); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstName property value. The firstName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFirstName() {
        return this.firstName;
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
     * Gets the identityDocumentScanMatchSuggestions property value. Only in the response when the request has `include=identityDocumentScanMatchSuggestions`.
     * @return a {@link java.util.List<IdentityDocumentScan>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<IdentityDocumentScan> getIdentityDocumentScanMatchSuggestions() {
        return this.identityDocumentScanMatchSuggestions;
    }
    /**
     * Gets the identityDocumentScans property value. Only in the response when the request has `include=identityDocumentScans`.
     * @return a {@link java.util.List<IdentityDocumentScan>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<IdentityDocumentScan> getIdentityDocumentScans() {
        return this.identityDocumentScans;
    }
    /**
     * Gets the inboxThreads property value. Only in the response when the request has `include=inboxThreads`.
     * @return a {@link java.util.List<InboxThread>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InboxThread> getInboxThreads() {
        return this.inboxThreads;
    }
    /**
     * Gets the invoices property value. Only in the response when the request has `include=invoices`.
     * @return a {@link java.util.List<Invoice>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Invoice> getInvoices() {
        return this.invoices;
    }
    /**
     * Gets the invoicingSettings property value. Only in the response when the request has `include=invoicingSettings`.
     * @return a {@link CustomerGetResponseInvoicingSettings}
     */
    @jakarta.annotation.Nullable
    public CustomerGetResponseInvoicingSettings getInvoicingSettings() {
        return this.invoicingSettings;
    }
    /**
     * Gets the lastName property value. The lastName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastName() {
        return this.lastName;
    }
    /**
     * Gets the ledgerOpeningBalances property value. Only in the response when the request has `include=ledgerOpeningBalances`.
     * @return a {@link java.util.List<CustomerLedgerOpeningBalance>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomerLedgerOpeningBalance> getLedgerOpeningBalances() {
        return this.ledgerOpeningBalances;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocale() {
        return this.locale;
    }
    /**
     * Gets the mandateAgreements property value. Only in the response when the request has `include=mandateAgreements`.
     * @return a {@link java.util.List<MandateAgreement>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MandateAgreement> getMandateAgreements() {
        return this.mandateAgreements;
    }
    /**
     * Gets the mandates property value. Only in the response when the request has `include=mandates`.
     * @return a {@link java.util.List<Mandate>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Mandate> getMandates() {
        return this.mandates;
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
     * Gets the meterConsumptionBatches property value. Only in the response when the request has `include=meterConsumptionBatches`.
     * @return a {@link java.util.List<MeterConsumptionBatch>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterConsumptionBatch> getMeterConsumptionBatches() {
        return this.meterConsumptionBatches;
    }
    /**
     * Gets the meters property value. Only in the response when the request has `include=meters`.
     * @return a {@link java.util.List<MeterWithLastReading>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterWithLastReading> getMeters() {
        return this.meters;
    }
    /**
     * Gets the mollieCustomer property value. Only in the response when the request has `include=mollieCustomer`.
     * @return a {@link CustomerGetResponseMollieCustomer}
     */
    @jakarta.annotation.Nullable
    public CustomerGetResponseMollieCustomer getMollieCustomer() {
        return this.mollieCustomer;
    }
    /**
     * Gets the nfcTags property value. Only in the response when the request has `include=nfcTags`.
     * @return a {@link java.util.List<NfcTag>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NfcTag> getNfcTags() {
        return this.nfcTags;
    }
    /**
     * Gets the notes property value. The notes property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNotes() {
        return this.notes;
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
     * Gets the occupations property value. Only in the response when the request has `include=occupations`.
     * @return a {@link java.util.List<Occupation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Occupation> getOccupations() {
        return this.occupations;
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
     * Gets the peppolRecipients property value. Only in the response when the request has `include=peppolRecipients`.
     * @return a {@link java.util.List<PeppolRecipient>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PeppolRecipient> getPeppolRecipients() {
        return this.peppolRecipients;
    }
    /**
     * Gets the personalNumber property value. The personalNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalNumber() {
        return this.personalNumber;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the portalSessions property value. Only in the response when the request has `include=portalSessions`.
     * @return a {@link java.util.List<CustomerPortalSession>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomerPortalSession> getPortalSessions() {
        return this.portalSessions;
    }
    /**
     * Gets the profession property value. The profession property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProfession() {
        return this.profession;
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
     * Gets the signatureRequests property value. Only in the response when the request has `include=signatureRequests`.
     * @return a {@link java.util.List<SignatureRequest>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SignatureRequest> getSignatureRequests() {
        return this.signatureRequests;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getState() {
        return this.state;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link CustomerGetResponseStatus}
     */
    @jakarta.annotation.Nullable
    public CustomerGetResponseStatus getStatus() {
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
     * Gets the terrains property value. Only in the response when the request has `include=terrains`.
     * @return a {@link java.util.List<Terrain>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Terrain> getTerrains() {
        return this.terrains;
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
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the vehiclePresences property value. Only in the response when the request has `include=vehiclePresences`.
     * @return a {@link java.util.List<VehiclePresence>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VehiclePresence> getVehiclePresences() {
        return this.vehiclePresences;
    }
    /**
     * Gets the voipCalls property value. Only in the response when the request has `include=voipCalls`.
     * @return a {@link java.util.List<VoipCall>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VoipCall> getVoipCalls() {
        return this.voipCalls;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getZipCode() {
        return this.zipCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("accessLogEntries", this.getAccessLogEntries());
        writer.writeCollectionOfObjectValues("accessMethodOperationTargets", this.getAccessMethodOperationTargets());
        writer.writeCollectionOfObjectValues("accessMethods", this.getAccessMethods());
        writer.writeStringValue("address", this.getAddress());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeOffsetDateTimeValue("birthday", this.getBirthday());
        writer.writeStringValue("birthplace", this.getBirthplace());
        writer.writeCollectionOfObjectValues("bookingPromoCodeRedemptions", this.getBookingPromoCodeRedemptions());
        writer.writeStringValue("city", this.getCity());
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeObjectValue("communicationSettings", this.getCommunicationSettings());
        writer.writeBooleanValue("consentToCommunications", this.getConsentToCommunications());
        writer.writeBooleanValue("consentToMarketing", this.getConsentToMarketing());
        writer.writeObjectValue("consumption", this.getConsumption());
        writer.writeCollectionOfObjectValues("contacts", this.getContacts());
        writer.writeStringValue("country", this.getCountry());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeEnumValue("customerType", this.getCustomerType());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeDoubleValue("displayId", this.getDisplayId());
        writer.writeCollectionOfObjectValues("documents", this.getDocuments());
        writer.writeStringValue("email", this.getEmail());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("identityDocumentScanMatchSuggestions", this.getIdentityDocumentScanMatchSuggestions());
        writer.writeCollectionOfObjectValues("identityDocumentScans", this.getIdentityDocumentScans());
        writer.writeCollectionOfObjectValues("inboxThreads", this.getInboxThreads());
        writer.writeCollectionOfObjectValues("invoices", this.getInvoices());
        writer.writeObjectValue("invoicingSettings", this.getInvoicingSettings());
        writer.writeStringValue("lastName", this.getLastName());
        writer.writeCollectionOfObjectValues("ledgerOpeningBalances", this.getLedgerOpeningBalances());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeCollectionOfObjectValues("mandateAgreements", this.getMandateAgreements());
        writer.writeCollectionOfObjectValues("mandates", this.getMandates());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeCollectionOfObjectValues("meterConsumptionBatches", this.getMeterConsumptionBatches());
        writer.writeCollectionOfObjectValues("meters", this.getMeters());
        writer.writeObjectValue("mollieCustomer", this.getMollieCustomer());
        writer.writeCollectionOfObjectValues("nfcTags", this.getNfcTags());
        writer.writeStringValue("notes", this.getNotes());
        writer.writeCollectionOfObjectValues("notificationDeliveries", this.getNotificationDeliveries());
        writer.writeCollectionOfObjectValues("occupations", this.getOccupations());
        writer.writeCollectionOfObjectValues("payments", this.getPayments());
        writer.writeCollectionOfObjectValues("peppolRecipients", this.getPeppolRecipients());
        writer.writeStringValue("personalNumber", this.getPersonalNumber());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeCollectionOfObjectValues("portalSessions", this.getPortalSessions());
        writer.writeStringValue("profession", this.getProfession());
        writer.writeCollectionOfObjectValues("reservationGroups", this.getReservationGroups());
        writer.writeCollectionOfObjectValues("reservations", this.getReservations());
        writer.writeCollectionOfObjectValues("signatureRequests", this.getSignatureRequests());
        writer.writeStringValue("state", this.getState());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeCollectionOfObjectValues("terrains", this.getTerrains());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("vatNumber", this.getVatNumber());
        writer.writeCollectionOfObjectValues("vehiclePresences", this.getVehiclePresences());
        writer.writeCollectionOfObjectValues("voipCalls", this.getVoipCalls());
        writer.writeStringValue("zipCode", this.getZipCode());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessLogEntries property value. Only in the response when the request has `include=accessLogEntries`.
     * @param value Value to set for the accessLogEntries property.
     */
    public void setAccessLogEntries(@jakarta.annotation.Nullable final java.util.List<AccessLogEntry> value) {
        this.accessLogEntries = value;
    }
    /**
     * Sets the accessMethodOperationTargets property value. Only in the response when the request has `include=accessMethodOperationTargets`.
     * @param value Value to set for the accessMethodOperationTargets property.
     */
    public void setAccessMethodOperationTargets(@jakarta.annotation.Nullable final java.util.List<AccessMethodOperation> value) {
        this.accessMethodOperationTargets = value;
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
     * Sets the address property value. The address property
     * @param value Value to set for the address property.
     */
    public void setAddress(@jakarta.annotation.Nullable final String value) {
        this.address = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the birthday property value. The birthday property
     * @param value Value to set for the birthday property.
     */
    public void setBirthday(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.birthday = value;
    }
    /**
     * Sets the birthplace property value. The birthplace property
     * @param value Value to set for the birthplace property.
     */
    public void setBirthplace(@jakarta.annotation.Nullable final String value) {
        this.birthplace = value;
    }
    /**
     * Sets the bookingPromoCodeRedemptions property value. Only in the response when the request has `include=bookingPromoCodeRedemptions`.
     * @param value Value to set for the bookingPromoCodeRedemptions property.
     */
    public void setBookingPromoCodeRedemptions(@jakarta.annotation.Nullable final java.util.List<CustomerGetResponseBookingPromoCodeRedemptions> value) {
        this.bookingPromoCodeRedemptions = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final String value) {
        this.city = value;
    }
    /**
     * Sets the comments property value. Only in the response when the request has `include=comments`.
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.comments = value;
    }
    /**
     * Sets the communicationSettings property value. Only in the response when the request has `include=communicationSettings`.
     * @param value Value to set for the communicationSettings property.
     */
    public void setCommunicationSettings(@jakarta.annotation.Nullable final CustomerGetResponseCommunicationSettings value) {
        this.communicationSettings = value;
    }
    /**
     * Sets the consentToCommunications property value. The consentToCommunications property
     * @param value Value to set for the consentToCommunications property.
     */
    public void setConsentToCommunications(@jakarta.annotation.Nullable final Boolean value) {
        this.consentToCommunications = value;
    }
    /**
     * Sets the consentToMarketing property value. The consentToMarketing property
     * @param value Value to set for the consentToMarketing property.
     */
    public void setConsentToMarketing(@jakarta.annotation.Nullable final Boolean value) {
        this.consentToMarketing = value;
    }
    /**
     * Sets the consumption property value. Only in the response when the request has `include=consumption`.
     * @param value Value to set for the consumption property.
     */
    public void setConsumption(@jakarta.annotation.Nullable final CustomerGetResponseConsumption value) {
        this.consumption = value;
    }
    /**
     * Sets the contacts property value. Only in the response when the request has `include=contacts`.
     * @param value Value to set for the contacts property.
     */
    public void setContacts(@jakarta.annotation.Nullable final java.util.List<Contact> value) {
        this.contacts = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
        this.country = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customerType property value. The customerType property
     * @param value Value to set for the customerType property.
     */
    public void setCustomerType(@jakarta.annotation.Nullable final CustomerGetResponseCustomerType value) {
        this.customerType = value;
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
    public void setDisplayId(@jakarta.annotation.Nullable final Double value) {
        this.displayId = value;
    }
    /**
     * Sets the documents property value. Only in the response when the request has `include=documents`.
     * @param value Value to set for the documents property.
     */
    public void setDocuments(@jakarta.annotation.Nullable final java.util.List<Document> value) {
        this.documents = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the firstName property value. The firstName property
     * @param value Value to set for the firstName property.
     */
    public void setFirstName(@jakarta.annotation.Nullable final String value) {
        this.firstName = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the identityDocumentScanMatchSuggestions property value. Only in the response when the request has `include=identityDocumentScanMatchSuggestions`.
     * @param value Value to set for the identityDocumentScanMatchSuggestions property.
     */
    public void setIdentityDocumentScanMatchSuggestions(@jakarta.annotation.Nullable final java.util.List<IdentityDocumentScan> value) {
        this.identityDocumentScanMatchSuggestions = value;
    }
    /**
     * Sets the identityDocumentScans property value. Only in the response when the request has `include=identityDocumentScans`.
     * @param value Value to set for the identityDocumentScans property.
     */
    public void setIdentityDocumentScans(@jakarta.annotation.Nullable final java.util.List<IdentityDocumentScan> value) {
        this.identityDocumentScans = value;
    }
    /**
     * Sets the inboxThreads property value. Only in the response when the request has `include=inboxThreads`.
     * @param value Value to set for the inboxThreads property.
     */
    public void setInboxThreads(@jakarta.annotation.Nullable final java.util.List<InboxThread> value) {
        this.inboxThreads = value;
    }
    /**
     * Sets the invoices property value. Only in the response when the request has `include=invoices`.
     * @param value Value to set for the invoices property.
     */
    public void setInvoices(@jakarta.annotation.Nullable final java.util.List<Invoice> value) {
        this.invoices = value;
    }
    /**
     * Sets the invoicingSettings property value. Only in the response when the request has `include=invoicingSettings`.
     * @param value Value to set for the invoicingSettings property.
     */
    public void setInvoicingSettings(@jakarta.annotation.Nullable final CustomerGetResponseInvoicingSettings value) {
        this.invoicingSettings = value;
    }
    /**
     * Sets the lastName property value. The lastName property
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final String value) {
        this.lastName = value;
    }
    /**
     * Sets the ledgerOpeningBalances property value. Only in the response when the request has `include=ledgerOpeningBalances`.
     * @param value Value to set for the ledgerOpeningBalances property.
     */
    public void setLedgerOpeningBalances(@jakarta.annotation.Nullable final java.util.List<CustomerLedgerOpeningBalance> value) {
        this.ledgerOpeningBalances = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the mandateAgreements property value. Only in the response when the request has `include=mandateAgreements`.
     * @param value Value to set for the mandateAgreements property.
     */
    public void setMandateAgreements(@jakarta.annotation.Nullable final java.util.List<MandateAgreement> value) {
        this.mandateAgreements = value;
    }
    /**
     * Sets the mandates property value. Only in the response when the request has `include=mandates`.
     * @param value Value to set for the mandates property.
     */
    public void setMandates(@jakarta.annotation.Nullable final java.util.List<Mandate> value) {
        this.mandates = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the meterConsumptionBatches property value. Only in the response when the request has `include=meterConsumptionBatches`.
     * @param value Value to set for the meterConsumptionBatches property.
     */
    public void setMeterConsumptionBatches(@jakarta.annotation.Nullable final java.util.List<MeterConsumptionBatch> value) {
        this.meterConsumptionBatches = value;
    }
    /**
     * Sets the meters property value. Only in the response when the request has `include=meters`.
     * @param value Value to set for the meters property.
     */
    public void setMeters(@jakarta.annotation.Nullable final java.util.List<MeterWithLastReading> value) {
        this.meters = value;
    }
    /**
     * Sets the mollieCustomer property value. Only in the response when the request has `include=mollieCustomer`.
     * @param value Value to set for the mollieCustomer property.
     */
    public void setMollieCustomer(@jakarta.annotation.Nullable final CustomerGetResponseMollieCustomer value) {
        this.mollieCustomer = value;
    }
    /**
     * Sets the nfcTags property value. Only in the response when the request has `include=nfcTags`.
     * @param value Value to set for the nfcTags property.
     */
    public void setNfcTags(@jakarta.annotation.Nullable final java.util.List<NfcTag> value) {
        this.nfcTags = value;
    }
    /**
     * Sets the notes property value. The notes property
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final String value) {
        this.notes = value;
    }
    /**
     * Sets the notificationDeliveries property value. Only in the response when the request has `include=notificationDeliveries`.
     * @param value Value to set for the notificationDeliveries property.
     */
    public void setNotificationDeliveries(@jakarta.annotation.Nullable final java.util.List<NotificationDelivery> value) {
        this.notificationDeliveries = value;
    }
    /**
     * Sets the occupations property value. Only in the response when the request has `include=occupations`.
     * @param value Value to set for the occupations property.
     */
    public void setOccupations(@jakarta.annotation.Nullable final java.util.List<Occupation> value) {
        this.occupations = value;
    }
    /**
     * Sets the payments property value. Only in the response when the request has `include=payments`.
     * @param value Value to set for the payments property.
     */
    public void setPayments(@jakarta.annotation.Nullable final java.util.List<Payment> value) {
        this.payments = value;
    }
    /**
     * Sets the peppolRecipients property value. Only in the response when the request has `include=peppolRecipients`.
     * @param value Value to set for the peppolRecipients property.
     */
    public void setPeppolRecipients(@jakarta.annotation.Nullable final java.util.List<PeppolRecipient> value) {
        this.peppolRecipients = value;
    }
    /**
     * Sets the personalNumber property value. The personalNumber property
     * @param value Value to set for the personalNumber property.
     */
    public void setPersonalNumber(@jakarta.annotation.Nullable final String value) {
        this.personalNumber = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the portalSessions property value. Only in the response when the request has `include=portalSessions`.
     * @param value Value to set for the portalSessions property.
     */
    public void setPortalSessions(@jakarta.annotation.Nullable final java.util.List<CustomerPortalSession> value) {
        this.portalSessions = value;
    }
    /**
     * Sets the profession property value. The profession property
     * @param value Value to set for the profession property.
     */
    public void setProfession(@jakarta.annotation.Nullable final String value) {
        this.profession = value;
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
     * Sets the signatureRequests property value. Only in the response when the request has `include=signatureRequests`.
     * @param value Value to set for the signatureRequests property.
     */
    public void setSignatureRequests(@jakarta.annotation.Nullable final java.util.List<SignatureRequest> value) {
        this.signatureRequests = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final String value) {
        this.state = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final CustomerGetResponseStatus value) {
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
     * Sets the terrains property value. Only in the response when the request has `include=terrains`.
     * @param value Value to set for the terrains property.
     */
    public void setTerrains(@jakarta.annotation.Nullable final java.util.List<Terrain> value) {
        this.terrains = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final String value) {
        this.vatNumber = value;
    }
    /**
     * Sets the vehiclePresences property value. Only in the response when the request has `include=vehiclePresences`.
     * @param value Value to set for the vehiclePresences property.
     */
    public void setVehiclePresences(@jakarta.annotation.Nullable final java.util.List<VehiclePresence> value) {
        this.vehiclePresences = value;
    }
    /**
     * Sets the voipCalls property value. Only in the response when the request has `include=voipCalls`.
     * @param value Value to set for the voipCalls property.
     */
    public void setVoipCalls(@jakarta.annotation.Nullable final java.util.List<VoipCall> value) {
        this.voipCalls = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final String value) {
        this.zipCode = value;
    }
}
