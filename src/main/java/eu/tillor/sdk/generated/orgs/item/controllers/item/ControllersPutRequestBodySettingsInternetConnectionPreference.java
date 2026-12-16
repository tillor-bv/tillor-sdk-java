package eu.tillor.sdk.generated.orgs.item.controllers.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllersPutRequestBodySettingsInternetConnectionPreference implements ValuedEnum {
    WIFI("WIFI"),
    ETHERNET("ETHERNET");
    public final String value;
    ControllersPutRequestBodySettingsInternetConnectionPreference(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllersPutRequestBodySettingsInternetConnectionPreference forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "WIFI": return WIFI;
            case "ETHERNET": return ETHERNET;
            default: return null;
        }
    }
}
