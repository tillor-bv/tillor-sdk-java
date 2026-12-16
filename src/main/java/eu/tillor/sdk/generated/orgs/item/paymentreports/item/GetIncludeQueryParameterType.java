package eu.tillor.sdk.generated.orgs.item.paymentreports.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Payments("payments"),
    BankAccountTransactions("bankAccountTransactions"),
    EventLogs("eventLogs"),
    Comments("comments"),
    PrintQueueJobs("printQueueJobs");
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
            case "payments": return Payments;
            case "bankAccountTransactions": return BankAccountTransactions;
            case "eventLogs": return EventLogs;
            case "comments": return Comments;
            case "printQueueJobs": return PrintQueueJobs;
            default: return null;
        }
    }
}
