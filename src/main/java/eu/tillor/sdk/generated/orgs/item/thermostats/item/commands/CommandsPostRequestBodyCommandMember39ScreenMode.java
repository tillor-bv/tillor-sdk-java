package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandsPostRequestBodyCommandMember39ScreenMode implements ValuedEnum {
    ON("ON"),
    WITHOUT_PLAN("WITHOUT_PLAN"),
    ALL_DISABLED("ALL_DISABLED");
    public final String value;
    CommandsPostRequestBodyCommandMember39ScreenMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandsPostRequestBodyCommandMember39ScreenMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ON": return ON;
            case "WITHOUT_PLAN": return WITHOUT_PLAN;
            case "ALL_DISABLED": return ALL_DISABLED;
            default: return null;
        }
    }
}
