package eu.tillor.sdk.generated.orgs.item.controllers.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllersPutRequestBodySettingsUpdateFrequency implements ValuedEnum {
    DAILY("DAILY"),
    HOURLY("HOURLY"),
    WEEKLY("WEEKLY");
    public final String value;
    ControllersPutRequestBodySettingsUpdateFrequency(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllersPutRequestBodySettingsUpdateFrequency forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DAILY": return DAILY;
            case "HOURLY": return HOURLY;
            case "WEEKLY": return WEEKLY;
            default: return null;
        }
    }
}
