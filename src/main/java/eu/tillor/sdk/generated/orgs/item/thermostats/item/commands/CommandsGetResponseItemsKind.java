package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsGetResponseItemsKind implements ValuedEnum {
    ACTION("ACTION"),
    SETTING("SETTING");
    public final String value;
    CommandsGetResponseItemsKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsGetResponseItemsKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACTION": return ACTION;
            case "SETTING": return SETTING;
            default: return null;
        }
    }
}
