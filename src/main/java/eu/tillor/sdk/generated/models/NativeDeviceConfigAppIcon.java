package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigAppIcon implements ValuedEnum {
    Aprilgrap("aprilgrap"),
    Auto("auto"),
    Carnaval("carnaval"),
    Dev("dev"),
    Earthhour("earthhour"),
    Goud("goud"),
    Halloween("halloween"),
    Herfst("herfst"),
    Kerst("kerst"),
    Lente("lente"),
    Moederdag("moederdag"),
    Nationalefeestdag("nationalefeestdag"),
    Nieuwjaar("nieuwjaar"),
    Pasen("pasen"),
    Preview("preview"),
    Pride("pride"),
    Sinterklaas("sinterklaas"),
    Sintmaarten("sintmaarten"),
    Staging("staging"),
    Standaard("standaard"),
    Vaderdag("vaderdag"),
    Valentijn("valentijn"),
    Verjaardag("verjaardag"),
    Zomer("zomer");
    public final String value;
    NativeDeviceConfigAppIcon(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigAppIcon forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aprilgrap": return Aprilgrap;
            case "auto": return Auto;
            case "carnaval": return Carnaval;
            case "dev": return Dev;
            case "earthhour": return Earthhour;
            case "goud": return Goud;
            case "halloween": return Halloween;
            case "herfst": return Herfst;
            case "kerst": return Kerst;
            case "lente": return Lente;
            case "moederdag": return Moederdag;
            case "nationalefeestdag": return Nationalefeestdag;
            case "nieuwjaar": return Nieuwjaar;
            case "pasen": return Pasen;
            case "preview": return Preview;
            case "pride": return Pride;
            case "sinterklaas": return Sinterklaas;
            case "sintmaarten": return Sintmaarten;
            case "staging": return Staging;
            case "standaard": return Standaard;
            case "vaderdag": return Vaderdag;
            case "valentijn": return Valentijn;
            case "verjaardag": return Verjaardag;
            case "zomer": return Zomer;
            default: return null;
        }
    }
}
