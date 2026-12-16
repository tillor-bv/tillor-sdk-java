package eu.tillor.sdk.generated.orgs.item.payments.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    CreatedBy("createdBy"),
    Invoice("invoice"),
    Customer("customer"),
    StatusChanges("statusChanges"),
    SetupMandate("setupMandate"),
    Mandate("mandate"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    NotificationDeliveries("notificationDeliveries"),
    Comments("comments"),
    PaymentReport("paymentReport"),
    PaymentGroup("paymentGroup"),
    BankAccountTransaction("bankAccountTransaction");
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
            case "createdBy": return CreatedBy;
            case "invoice": return Invoice;
            case "customer": return Customer;
            case "statusChanges": return StatusChanges;
            case "setupMandate": return SetupMandate;
            case "mandate": return Mandate;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "notificationDeliveries": return NotificationDeliveries;
            case "comments": return Comments;
            case "paymentReport": return PaymentReport;
            case "paymentGroup": return PaymentGroup;
            case "bankAccountTransaction": return BankAccountTransaction;
            default: return null;
        }
    }
}
