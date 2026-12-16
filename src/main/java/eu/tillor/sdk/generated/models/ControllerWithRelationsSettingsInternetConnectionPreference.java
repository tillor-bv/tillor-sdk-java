package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllerWithRelationsSettingsInternetConnectionPreference implements ValuedEnum {
    ETHERNET("ETHERNET"),
    WIFI("WIFI");
    public final String value;
    ControllerWithRelationsSettingsInternetConnectionPreference(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllerWithRelationsSettingsInternetConnectionPreference forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ETHERNET": return ETHERNET;
            case "WIFI": return WIFI;
            default: return null;
        }
    }
}
