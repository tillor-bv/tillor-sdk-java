package eu.tillor.sdk.generated.orgs.item.taskviews.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    SharedWith("sharedWith"),
    SharedWithGroups("sharedWithGroups"),
    Owner("owner"),
    Tasks("tasks"),
    UserStates("userStates"),
    Shares("shares"),
    Follows("follows"),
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
            case "sharedWith": return SharedWith;
            case "sharedWithGroups": return SharedWithGroups;
            case "owner": return Owner;
            case "tasks": return Tasks;
            case "userStates": return UserStates;
            case "shares": return Shares;
            case "follows": return Follows;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            default: return null;
        }
    }
}
