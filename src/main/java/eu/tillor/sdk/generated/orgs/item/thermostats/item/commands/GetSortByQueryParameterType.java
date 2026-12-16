package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    ThermostatId("thermostatId"),
    Kind("kind"),
    SettingKey("settingKey"),
    Type("type"),
    Parameters("parameters"),
    Payload("payload"),
    Status("status"),
    Attempts("attempts"),
    NextAttemptAt("nextAttemptAt"),
    FirstSentAt("firstSentAt"),
    LastSentAt("lastSentAt"),
    LastError("lastError"),
    Evidence("evidence"),
    CreatedById("createdById"),
    CreatedAt("createdAt"),
    FinishedAt("finishedAt");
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
            case "thermostatId": return ThermostatId;
            case "kind": return Kind;
            case "settingKey": return SettingKey;
            case "type": return Type;
            case "parameters": return Parameters;
            case "payload": return Payload;
            case "status": return Status;
            case "attempts": return Attempts;
            case "nextAttemptAt": return NextAttemptAt;
            case "firstSentAt": return FirstSentAt;
            case "lastSentAt": return LastSentAt;
            case "lastError": return LastError;
            case "evidence": return Evidence;
            case "createdById": return CreatedById;
            case "createdAt": return CreatedAt;
            case "finishedAt": return FinishedAt;
            default: return null;
        }
    }
}
