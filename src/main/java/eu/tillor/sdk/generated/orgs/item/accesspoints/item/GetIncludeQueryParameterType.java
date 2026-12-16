package eu.tillor.sdk.generated.orgs.item.accesspoints.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    AccessLogEntries("accessLogEntries"),
    AccessControllerLinks("accessControllerLinks"),
    VehiclePresences("vehiclePresences"),
    StateEvents("stateEvents"),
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
            case "accessLogEntries": return AccessLogEntries;
            case "accessControllerLinks": return AccessControllerLinks;
            case "vehiclePresences": return VehiclePresences;
            case "stateEvents": return StateEvents;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            default: return null;
        }
    }
}
