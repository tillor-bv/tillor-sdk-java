package eu.tillor.sdk.generated.orgs.item.automations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Description("description"),
    Enabled("enabled"),
    TriggerEventKey("triggerEventKey"),
    TriggerEventKeys("triggerEventKeys"),
    CreatedById("createdById"),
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
            case "description": return Description;
            case "enabled": return Enabled;
            case "triggerEventKey": return TriggerEventKey;
            case "triggerEventKeys": return TriggerEventKeys;
            case "createdById": return CreatedById;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
