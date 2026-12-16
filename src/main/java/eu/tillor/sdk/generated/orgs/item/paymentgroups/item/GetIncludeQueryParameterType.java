package eu.tillor.sdk.generated.orgs.item.paymentgroups.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Invoice("invoice"),
    Payments("payments"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs");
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
            case "payments": return Payments;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            default: return null;
        }
    }
}
