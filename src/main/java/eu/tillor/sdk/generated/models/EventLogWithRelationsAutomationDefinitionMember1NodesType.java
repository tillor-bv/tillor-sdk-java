package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsAutomationDefinitionMember1NodesType implements ValuedEnum {
    Trigger("trigger"),
    Condition("condition"),
    Switch("switch"),
    Delay("delay"),
    OpeningHours("openingHours"),
    WaitUntilOpen("waitUntilOpen"),
    WaitUntilClosed("waitUntilClosed"),
    Throttle("throttle"),
    RecordLookup("recordLookup"),
    RecordsFind("recordsFind"),
    MapVariables("mapVariables"),
    RunCode("runCode"),
    ListFilter("listFilter"),
    ForEach("forEach"),
    WaitUntil("waitUntil"),
    WaitForEvent("waitForEvent"),
    Approval("approval"),
    TaskCreate("taskCreate"),
    TaskSetStatus("taskSetStatus"),
    TaskFind("taskFind"),
    TaskSetPriority("taskSetPriority"),
    TaskUpdate("taskUpdate"),
    TaskDelete("taskDelete"),
    DocumentFind("documentFind"),
    DocumentUpdate("documentUpdate"),
    DocumentPrint("documentPrint"),
    PdfUrlPrint("pdfUrlPrint"),
    CustomerMessageSend("customerMessageSend"),
    StaffNotify("staffNotify"),
    CommentCreate("commentCreate"),
    InboxReply("inboxReply"),
    InboxTag("inboxTag"),
    CustomerUpdate("customerUpdate"),
    CustomFieldSet("customFieldSet"),
    ReservationSetStatus("reservationSetStatus"),
    BookingPromoCodeCreate("bookingPromoCodeCreate"),
    BankAccountTransactionsSync("bankAccountTransactionsSync"),
    InvoiceReminderSend("invoiceReminderSend"),
    InvoiceReminderExclude("invoiceReminderExclude"),
    CustomerReminderExclude("customerReminderExclude"),
    InvoiceSend("invoiceSend"),
    InvoiceBook("invoiceBook"),
    InvoicePrint("invoicePrint"),
    PaymentLinkCreate("paymentLinkCreate"),
    MandateRequest("mandateRequest"),
    MandateCollect("mandateCollect"),
    ConsumptionInvoice("consumptionInvoice"),
    OccupationExtendInvoice("occupationExtendInvoice"),
    AccessMethodCreate("accessMethodCreate"),
    AccessMethodUpdate("accessMethodUpdate"),
    AccessMethodSendQr("accessMethodSendQr"),
    AccessPointControl("accessPointControl"),
    MeterSwitch("meterSwitch"),
    NfcTagUpdate("nfcTagUpdate"),
    DeviceCommand("deviceCommand"),
    DeviceDisplay("deviceDisplay"),
    DeviceSlideshow("deviceSlideshow"),
    ControllerRelay("controllerRelay"),
    ControllerCommand("controllerCommand"),
    WebhookSend("webhookSend"),
    HttpRequest("httpRequest");
    public final String value;
    EventLogWithRelationsAutomationDefinitionMember1NodesType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsAutomationDefinitionMember1NodesType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "trigger": return Trigger;
            case "condition": return Condition;
            case "switch": return Switch;
            case "delay": return Delay;
            case "openingHours": return OpeningHours;
            case "waitUntilOpen": return WaitUntilOpen;
            case "waitUntilClosed": return WaitUntilClosed;
            case "throttle": return Throttle;
            case "recordLookup": return RecordLookup;
            case "recordsFind": return RecordsFind;
            case "mapVariables": return MapVariables;
            case "runCode": return RunCode;
            case "listFilter": return ListFilter;
            case "forEach": return ForEach;
            case "waitUntil": return WaitUntil;
            case "waitForEvent": return WaitForEvent;
            case "approval": return Approval;
            case "taskCreate": return TaskCreate;
            case "taskSetStatus": return TaskSetStatus;
            case "taskFind": return TaskFind;
            case "taskSetPriority": return TaskSetPriority;
            case "taskUpdate": return TaskUpdate;
            case "taskDelete": return TaskDelete;
            case "documentFind": return DocumentFind;
            case "documentUpdate": return DocumentUpdate;
            case "documentPrint": return DocumentPrint;
            case "pdfUrlPrint": return PdfUrlPrint;
            case "customerMessageSend": return CustomerMessageSend;
            case "staffNotify": return StaffNotify;
            case "commentCreate": return CommentCreate;
            case "inboxReply": return InboxReply;
            case "inboxTag": return InboxTag;
            case "customerUpdate": return CustomerUpdate;
            case "customFieldSet": return CustomFieldSet;
            case "reservationSetStatus": return ReservationSetStatus;
            case "bookingPromoCodeCreate": return BookingPromoCodeCreate;
            case "bankAccountTransactionsSync": return BankAccountTransactionsSync;
            case "invoiceReminderSend": return InvoiceReminderSend;
            case "invoiceReminderExclude": return InvoiceReminderExclude;
            case "customerReminderExclude": return CustomerReminderExclude;
            case "invoiceSend": return InvoiceSend;
            case "invoiceBook": return InvoiceBook;
            case "invoicePrint": return InvoicePrint;
            case "paymentLinkCreate": return PaymentLinkCreate;
            case "mandateRequest": return MandateRequest;
            case "mandateCollect": return MandateCollect;
            case "consumptionInvoice": return ConsumptionInvoice;
            case "occupationExtendInvoice": return OccupationExtendInvoice;
            case "accessMethodCreate": return AccessMethodCreate;
            case "accessMethodUpdate": return AccessMethodUpdate;
            case "accessMethodSendQr": return AccessMethodSendQr;
            case "accessPointControl": return AccessPointControl;
            case "meterSwitch": return MeterSwitch;
            case "nfcTagUpdate": return NfcTagUpdate;
            case "deviceCommand": return DeviceCommand;
            case "deviceDisplay": return DeviceDisplay;
            case "deviceSlideshow": return DeviceSlideshow;
            case "controllerRelay": return ControllerRelay;
            case "controllerCommand": return ControllerCommand;
            case "webhookSend": return WebhookSend;
            case "httpRequest": return HttpRequest;
            default: return null;
        }
    }
}
