package eu.tillor.sdk.generated.orgs.item.accesspoints;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Type("type"),
    ActuatorType("actuatorType"),
    IsActive("isActive"),
    Description("description"),
    PhysicalState("physicalState"),
    PhysicalStateChangedAt("physicalStateChangedAt"),
    LastLprHeartbeatAt("lastLprHeartbeatAt"),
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
            case "name": return Name;
            case "type": return Type;
            case "actuatorType": return ActuatorType;
            case "isActive": return IsActive;
            case "description": return Description;
            case "physicalState": return PhysicalState;
            case "physicalStateChangedAt": return PhysicalStateChangedAt;
            case "lastLprHeartbeatAt": return LastLprHeartbeatAt;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
