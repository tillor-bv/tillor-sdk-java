package eu.tillor.sdk.generated.orgs.item.accesscontrollers.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    AccessPointLinks("accessPointLinks"),
    Operations("operations"),
    AuditLogs("auditLogs"),
    EventLogs("eventLogs");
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
            case "accessPointLinks": return AccessPointLinks;
            case "operations": return Operations;
            case "auditLogs": return AuditLogs;
            case "eventLogs": return EventLogs;
            default: return null;
        }
    }
}
