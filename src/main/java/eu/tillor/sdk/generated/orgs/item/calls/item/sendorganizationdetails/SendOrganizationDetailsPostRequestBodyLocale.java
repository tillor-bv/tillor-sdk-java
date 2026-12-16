package eu.tillor.sdk.generated.orgs.item.calls.item.sendorganizationdetails;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SendOrganizationDetailsPostRequestBodyLocale implements ValuedEnum {
    Nl("nl"),
    Fr("fr"),
    En("en"),
    De("de"),
    Es("es"),
    It("it"),
    Pl("pl"),
    Pt("pt"),
    Ro("ro");
    public final String value;
    SendOrganizationDetailsPostRequestBodyLocale(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SendOrganizationDetailsPostRequestBodyLocale forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "nl": return Nl;
            case "fr": return Fr;
            case "en": return En;
            case "de": return De;
            case "es": return Es;
            case "it": return It;
            case "pl": return Pl;
            case "pt": return Pt;
            case "ro": return Ro;
            default: return null;
        }
    }
}
