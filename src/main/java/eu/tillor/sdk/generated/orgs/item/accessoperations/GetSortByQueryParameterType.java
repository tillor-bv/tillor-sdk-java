package eu.tillor.sdk.generated.orgs.item.accessoperations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    AccessControllerId("accessControllerId"),
    AccessMethodId("accessMethodId"),
    Action("action"),
    Status("status"),
    TargetAccessMethodType("targetAccessMethodType"),
    TargetAccessMethodValue("targetAccessMethodValue"),
    TargetCustomerId("targetCustomerId"),
    TargetPeriodFrom("targetPeriodFrom"),
    TargetPeriodTo("targetPeriodTo"),
    Commands("commands"),
    Responses("responses"),
    ClaimedAt("claimedAt"),
    ExecutedAt("executedAt"),
    TriggeredById("triggeredById"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt");
    public final String value;
    GetSortByQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetSortByQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "id": return Id;
            case "accessControllerId": return AccessControllerId;
            case "accessMethodId": return AccessMethodId;
            case "action": return Action;
            case "status": return Status;
            case "targetAccessMethodType": return TargetAccessMethodType;
            case "targetAccessMethodValue": return TargetAccessMethodValue;
            case "targetCustomerId": return TargetCustomerId;
            case "targetPeriodFrom": return TargetPeriodFrom;
            case "targetPeriodTo": return TargetPeriodTo;
            case "commands": return Commands;
            case "responses": return Responses;
            case "claimedAt": return ClaimedAt;
            case "executedAt": return ExecutedAt;
            case "triggeredById": return TriggeredById;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
