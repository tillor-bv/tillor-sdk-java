package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigLocale implements ValuedEnum {
    De("de"),
    En("en"),
    Es("es"),
    Fr("fr"),
    It("it"),
    Nl("nl"),
    Pl("pl"),
    Pt("pt"),
    Ro("ro");
    public final String value;
    NativeDeviceConfigLocale(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigLocale forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "de": return De;
            case "en": return En;
            case "es": return Es;
            case "fr": return Fr;
            case "it": return It;
            case "nl": return Nl;
            case "pl": return Pl;
            case "pt": return Pt;
            case "ro": return Ro;
            default: return null;
        }
    }
}
