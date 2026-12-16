package eu.tillor.sdk.generated.orgs.item.customers.item.events;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Invoice("invoice"),
    Payment("payment"),
    PaymentReport("paymentReport"),
    TriggeredBy("triggeredBy"),
    User("user"),
    Customer("customer"),
    Occupation("occupation"),
    Terrain("terrain"),
    Meter("meter"),
    MeterReading("meterReading"),
    Reservation("reservation"),
    Product("product"),
    Task("task"),
    Comment("comment"),
    AccessMethod("accessMethod"),
    Contact("contact"),
    CustomerInvoicingSettings("customerInvoicingSettings"),
    NfcTag("nfcTag"),
    IdentityDocumentScan("identityDocumentScan"),
    Document("document"),
    Mandate("mandate"),
    SignatureRequest("signatureRequest"),
    PaymentGroup("paymentGroup"),
    Controller("controller"),
    AccessPoint("accessPoint"),
    AccessController("accessController"),
    Webhook("webhook"),
    Automation("automation"),
    StaffGroup("staffGroup"),
    TerrainType("terrainType"),
    MeterCabinet("meterCabinet"),
    Thermostat("thermostat"),
    ControllerGroup("controllerGroup"),
    ControllerTariffPlan("controllerTariffPlan"),
    ControllerPaymentPoint("controllerPaymentPoint"),
    CustomFieldDefinition("customFieldDefinition"),
    CustomEnum("customEnum"),
    CustomerCommunicationSettings("customerCommunicationSettings"),
    TaskLabel("taskLabel"),
    InboxTag("inboxTag"),
    TaskView("taskView"),
    CustomerLedgerOpeningBalance("customerLedgerOpeningBalance"),
    BookingRate("bookingRate"),
    BookingExtra("bookingExtra"),
    BookingPromoCode("bookingPromoCode"),
    BookingClosure("bookingClosure"),
    TillieKnowledgeSource("tillieKnowledgeSource"),
    TillieInstruction("tillieInstruction"),
    TillieMcpServer("tillieMcpServer"),
    NfcTagDisplayName("nfcTagDisplayName"),
    Attachments("attachments"),
    AuditLog("auditLog");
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
            case "invoice": return Invoice;
            case "payment": return Payment;
            case "paymentReport": return PaymentReport;
            case "triggeredBy": return TriggeredBy;
            case "user": return User;
            case "customer": return Customer;
            case "occupation": return Occupation;
            case "terrain": return Terrain;
            case "meter": return Meter;
            case "meterReading": return MeterReading;
            case "reservation": return Reservation;
            case "product": return Product;
            case "task": return Task;
            case "comment": return Comment;
            case "accessMethod": return AccessMethod;
            case "contact": return Contact;
            case "customerInvoicingSettings": return CustomerInvoicingSettings;
            case "nfcTag": return NfcTag;
            case "identityDocumentScan": return IdentityDocumentScan;
            case "document": return Document;
            case "mandate": return Mandate;
            case "signatureRequest": return SignatureRequest;
            case "paymentGroup": return PaymentGroup;
            case "controller": return Controller;
            case "accessPoint": return AccessPoint;
            case "accessController": return AccessController;
            case "webhook": return Webhook;
            case "automation": return Automation;
            case "staffGroup": return StaffGroup;
            case "terrainType": return TerrainType;
            case "meterCabinet": return MeterCabinet;
            case "thermostat": return Thermostat;
            case "controllerGroup": return ControllerGroup;
            case "controllerTariffPlan": return ControllerTariffPlan;
            case "controllerPaymentPoint": return ControllerPaymentPoint;
            case "customFieldDefinition": return CustomFieldDefinition;
            case "customEnum": return CustomEnum;
            case "customerCommunicationSettings": return CustomerCommunicationSettings;
            case "taskLabel": return TaskLabel;
            case "inboxTag": return InboxTag;
            case "taskView": return TaskView;
            case "customerLedgerOpeningBalance": return CustomerLedgerOpeningBalance;
            case "bookingRate": return BookingRate;
            case "bookingExtra": return BookingExtra;
            case "bookingPromoCode": return BookingPromoCode;
            case "bookingClosure": return BookingClosure;
            case "tillieKnowledgeSource": return TillieKnowledgeSource;
            case "tillieInstruction": return TillieInstruction;
            case "tillieMcpServer": return TillieMcpServer;
            case "nfcTagDisplayName": return NfcTagDisplayName;
            case "attachments": return Attachments;
            case "auditLog": return AuditLog;
            default: return null;
        }
    }
}
