package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember31EntriesPlan implements ValuedEnum {
    WAKE("WAKE"),
    AWAY("AWAY"),
    HOME("HOME"),
    SLEEP("SLEEP");
    public final String value;
    CommandsPostRequestBodyCommandMember31EntriesPlan(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember31EntriesPlan forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "WAKE": return WAKE;
            case "AWAY": return AWAY;
            case "HOME": return HOME;
            case "SLEEP": return SLEEP;
            default: return null;
        }
    }
}
