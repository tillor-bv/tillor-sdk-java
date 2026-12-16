package eu.tillor.sdk.generated.orgs.item.customers.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    InvoicingSettings("invoicingSettings"),
    CommunicationSettings("communicationSettings"),
    MeterConsumptionBatches("meterConsumptionBatches"),
    Invoices("invoices"),
    Reservations("reservations"),
    BookingPromoCodeRedemptions("bookingPromoCodeRedemptions"),
    ReservationGroups("reservationGroups"),
    VoipCalls("voipCalls"),
    Occupations("occupations"),
    Payments("payments"),
    Mandates("mandates"),
    MandateAgreements("mandateAgreements"),
    SignatureRequests("signatureRequests"),
    NfcTags("nfcTags"),
    MollieCustomer("mollieCustomer"),
    Tasks("tasks"),
    PeppolRecipients("peppolRecipients"),
    Documents("documents"),
    AccessMethods("accessMethods"),
    AccessMethodOperationTargets("accessMethodOperationTargets"),
    AccessLogEntries("accessLogEntries"),
    NotificationDeliveries("notificationDeliveries"),
    Comments("comments"),
    Contacts("contacts"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    IdentityDocumentScans("identityDocumentScans"),
    IdentityDocumentScanMatchSuggestions("identityDocumentScanMatchSuggestions"),
    InboxThreads("inboxThreads"),
    VehiclePresences("vehiclePresences"),
    LedgerOpeningBalances("ledgerOpeningBalances"),
    PortalSessions("portalSessions"),
    Terrains("terrains"),
    Meters("meters"),
    Consumption("consumption");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "invoicingSettings": return InvoicingSettings;
            case "communicationSettings": return CommunicationSettings;
            case "meterConsumptionBatches": return MeterConsumptionBatches;
            case "invoices": return Invoices;
            case "reservations": return Reservations;
            case "bookingPromoCodeRedemptions": return BookingPromoCodeRedemptions;
            case "reservationGroups": return ReservationGroups;
            case "voipCalls": return VoipCalls;
            case "occupations": return Occupations;
            case "payments": return Payments;
            case "mandates": return Mandates;
            case "mandateAgreements": return MandateAgreements;
            case "signatureRequests": return SignatureRequests;
            case "nfcTags": return NfcTags;
            case "mollieCustomer": return MollieCustomer;
            case "tasks": return Tasks;
            case "peppolRecipients": return PeppolRecipients;
            case "documents": return Documents;
            case "accessMethods": return AccessMethods;
            case "accessMethodOperationTargets": return AccessMethodOperationTargets;
            case "accessLogEntries": return AccessLogEntries;
            case "notificationDeliveries": return NotificationDeliveries;
            case "comments": return Comments;
            case "contacts": return Contacts;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "identityDocumentScans": return IdentityDocumentScans;
            case "identityDocumentScanMatchSuggestions": return IdentityDocumentScanMatchSuggestions;
            case "inboxThreads": return InboxThreads;
            case "vehiclePresences": return VehiclePresences;
            case "ledgerOpeningBalances": return LedgerOpeningBalances;
            case "portalSessions": return PortalSessions;
            case "terrains": return Terrains;
            case "meters": return Meters;
            case "consumption": return Consumption;
            default: return null;
        }
    }
}
