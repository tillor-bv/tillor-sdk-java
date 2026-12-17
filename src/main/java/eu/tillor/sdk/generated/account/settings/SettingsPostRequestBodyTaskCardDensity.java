package eu.tillor.sdk.generated.account.settings;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SettingsPostRequestBodyTaskCardDensity implements ValuedEnum {
    NORMAL("NORMAL"),
    COMPACT("COMPACT");
    public final String value;
    SettingsPostRequestBodyTaskCardDensity(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SettingsPostRequestBodyTaskCardDensity forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NORMAL": return NORMAL;
            case "COMPACT": return COMPACT;
            default: return null;
        }
    }
}
