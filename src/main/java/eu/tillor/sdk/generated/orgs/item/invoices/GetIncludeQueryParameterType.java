package eu.tillor.sdk.generated.orgs.item.invoices;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Customer("customer"),
    Items("items"),
    Payments("payments"),
    PaymentGroups("paymentGroups"),
    ReversedFromInvoice("reversedFromInvoice"),
    ReversalInvoices("reversalInvoices"),
    BookedBy("bookedBy"),
    Mandate("mandate"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    NotificationDeliveries("notificationDeliveries"),
    Comments("comments"),
    Tasks("tasks"),
    MeterConsumptionBatches("meterConsumptionBatches"),
    PrintQueueJobs("printQueueJobs"),
    Reservations("reservations"),
    ReservationGroups("reservationGroups"),
    PaymentInfo("paymentInfo");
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
            case "customer": return Customer;
            case "items": return Items;
            case "payments": return Payments;
            case "paymentGroups": return PaymentGroups;
            case "reversedFromInvoice": return ReversedFromInvoice;
            case "reversalInvoices": return ReversalInvoices;
            case "bookedBy": return BookedBy;
            case "mandate": return Mandate;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "notificationDeliveries": return NotificationDeliveries;
            case "comments": return Comments;
            case "tasks": return Tasks;
            case "meterConsumptionBatches": return MeterConsumptionBatches;
            case "printQueueJobs": return PrintQueueJobs;
            case "reservations": return Reservations;
            case "reservationGroups": return ReservationGroups;
            case "paymentInfo": return PaymentInfo;
            default: return null;
        }
    }
}
