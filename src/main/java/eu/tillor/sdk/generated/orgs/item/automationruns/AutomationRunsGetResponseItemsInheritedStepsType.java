package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AutomationRunsGetResponseItemsInheritedStepsType implements ValuedEnum {
    AccessMethodCreate("accessMethodCreate"),
    AccessMethodSendQr("accessMethodSendQr"),
    AccessMethodUpdate("accessMethodUpdate"),
    AccessPointControl("accessPointControl"),
    Approval("approval"),
    BankAccountTransactionsSync("bankAccountTransactionsSync"),
    BookingPromoCodeCreate("bookingPromoCodeCreate"),
    CommentCreate("commentCreate"),
    Condition("condition"),
    ConsumptionInvoice("consumptionInvoice"),
    ControllerCommand("controllerCommand"),
    ControllerRelay("controllerRelay"),
    CustomFieldSet("customFieldSet"),
    CustomerMessageSend("customerMessageSend"),
    CustomerReminderExclude("customerReminderExclude"),
    CustomerUpdate("customerUpdate"),
    Delay("delay"),
    DeviceCommand("deviceCommand"),
    DeviceDisplay("deviceDisplay"),
    DeviceSlideshow("deviceSlideshow"),
    DocumentFind("documentFind"),
    DocumentPrint("documentPrint"),
    DocumentUpdate("documentUpdate"),
    ForEach("forEach"),
    HttpRequest("httpRequest"),
    InboxReply("inboxReply"),
    InboxTag("inboxTag"),
    InvoiceBook("invoiceBook"),
    InvoicePrint("invoicePrint"),
    InvoiceReminderExclude("invoiceReminderExclude"),
    InvoiceReminderSend("invoiceReminderSend"),
    InvoiceSend("invoiceSend"),
    ListFilter("listFilter"),
    MandateCollect("mandateCollect"),
    MandateRequest("mandateRequest"),
    MapVariables("mapVariables"),
    MeterSwitch("meterSwitch"),
    NfcTagUpdate("nfcTagUpdate"),
    OccupationExtendInvoice("occupationExtendInvoice"),
    OpeningHours("openingHours"),
    PaymentLinkCreate("paymentLinkCreate"),
    PdfUrlPrint("pdfUrlPrint"),
    RecordLookup("recordLookup"),
    RecordsFind("recordsFind"),
    ReservationSetStatus("reservationSetStatus"),
    RunCode("runCode"),
    StaffNotify("staffNotify"),
    Switch("switch"),
    TaskCreate("taskCreate"),
    TaskDelete("taskDelete"),
    TaskFind("taskFind"),
    TaskSetPriority("taskSetPriority"),
    TaskSetStatus("taskSetStatus"),
    TaskUpdate("taskUpdate"),
    Throttle("throttle"),
    Trigger("trigger"),
    WaitForEvent("waitForEvent"),
    WaitUntil("waitUntil"),
    WaitUntilClosed("waitUntilClosed"),
    WaitUntilOpen("waitUntilOpen"),
    WebhookSend("webhookSend");
    public final String value;
    AutomationRunsGetResponseItemsInheritedStepsType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AutomationRunsGetResponseItemsInheritedStepsType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "accessMethodCreate": return AccessMethodCreate;
            case "accessMethodSendQr": return AccessMethodSendQr;
            case "accessMethodUpdate": return AccessMethodUpdate;
            case "accessPointControl": return AccessPointControl;
            case "approval": return Approval;
            case "bankAccountTransactionsSync": return BankAccountTransactionsSync;
            case "bookingPromoCodeCreate": return BookingPromoCodeCreate;
            case "commentCreate": return CommentCreate;
            case "condition": return Condition;
            case "consumptionInvoice": return ConsumptionInvoice;
            case "controllerCommand": return ControllerCommand;
            case "controllerRelay": return ControllerRelay;
            case "customFieldSet": return CustomFieldSet;
            case "customerMessageSend": return CustomerMessageSend;
            case "customerReminderExclude": return CustomerReminderExclude;
            case "customerUpdate": return CustomerUpdate;
            case "delay": return Delay;
            case "deviceCommand": return DeviceCommand;
            case "deviceDisplay": return DeviceDisplay;
            case "deviceSlideshow": return DeviceSlideshow;
            case "documentFind": return DocumentFind;
            case "documentPrint": return DocumentPrint;
            case "documentUpdate": return DocumentUpdate;
            case "forEach": return ForEach;
            case "httpRequest": return HttpRequest;
            case "inboxReply": return InboxReply;
            case "inboxTag": return InboxTag;
            case "invoiceBook": return InvoiceBook;
            case "invoicePrint": return InvoicePrint;
            case "invoiceReminderExclude": return InvoiceReminderExclude;
            case "invoiceReminderSend": return InvoiceReminderSend;
            case "invoiceSend": return InvoiceSend;
            case "listFilter": return ListFilter;
            case "mandateCollect": return MandateCollect;
            case "mandateRequest": return MandateRequest;
            case "mapVariables": return MapVariables;
            case "meterSwitch": return MeterSwitch;
            case "nfcTagUpdate": return NfcTagUpdate;
            case "occupationExtendInvoice": return OccupationExtendInvoice;
            case "openingHours": return OpeningHours;
            case "paymentLinkCreate": return PaymentLinkCreate;
            case "pdfUrlPrint": return PdfUrlPrint;
            case "recordLookup": return RecordLookup;
            case "recordsFind": return RecordsFind;
            case "reservationSetStatus": return ReservationSetStatus;
            case "runCode": return RunCode;
            case "staffNotify": return StaffNotify;
            case "switch": return Switch;
            case "taskCreate": return TaskCreate;
            case "taskDelete": return TaskDelete;
            case "taskFind": return TaskFind;
            case "taskSetPriority": return TaskSetPriority;
            case "taskSetStatus": return TaskSetStatus;
            case "taskUpdate": return TaskUpdate;
            case "throttle": return Throttle;
            case "trigger": return Trigger;
            case "waitForEvent": return WaitForEvent;
            case "waitUntil": return WaitUntil;
            case "waitUntilClosed": return WaitUntilClosed;
            case "waitUntilOpen": return WaitUntilOpen;
            case "webhookSend": return WebhookSend;
            default: return null;
        }
    }
}
