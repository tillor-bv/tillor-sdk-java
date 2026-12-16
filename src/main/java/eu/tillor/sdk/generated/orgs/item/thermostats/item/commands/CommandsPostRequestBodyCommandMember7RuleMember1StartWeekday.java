package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday implements ValuedEnum {
    MONDAY("MONDAY"),
    TUESDAY("TUESDAY"),
    WEDNESDAY("WEDNESDAY"),
    THURSDAY("THURSDAY"),
    FRIDAY("FRIDAY"),
    SATURDAY("SATURDAY"),
    SUNDAY("SUNDAY");
    public final String value;
    CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember7RuleMember1StartWeekday forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "MONDAY": return MONDAY;
            case "TUESDAY": return TUESDAY;
            case "WEDNESDAY": return WEDNESDAY;
            case "THURSDAY": return THURSDAY;
            case "FRIDAY": return FRIDAY;
            case "SATURDAY": return SATURDAY;
            case "SUNDAY": return SUNDAY;
            default: return null;
        }
    }
}
