package eu.tillor.sdk.generated.orgs.item.accessmethods.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Customer("customer"),
    Reservation("reservation"),
    LastAccessLogEntry("lastAccessLogEntry"),
    AccessLogEntries("accessLogEntries"),
    Operations("operations"),
    WalletPasses("walletPasses"),
    PrintQueueJobs("printQueueJobs"),
    VehiclePresences("vehiclePresences"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    CardLabel("cardLabel");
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
            case "reservation": return Reservation;
            case "lastAccessLogEntry": return LastAccessLogEntry;
            case "accessLogEntries": return AccessLogEntries;
            case "operations": return Operations;
            case "walletPasses": return WalletPasses;
            case "printQueueJobs": return PrintQueueJobs;
            case "vehiclePresences": return VehiclePresences;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "cardLabel": return CardLabel;
            default: return null;
        }
    }
}
