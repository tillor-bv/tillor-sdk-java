package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigAppIcon implements ValuedEnum {
    Auto("auto"),
    Standaard("standaard"),
    Preview("preview"),
    Staging("staging"),
    Dev("dev"),
    Goud("goud"),
    Pride("pride"),
    Kerst("kerst"),
    Halloween("halloween"),
    Pasen("pasen"),
    Zomer("zomer"),
    Nieuwjaar("nieuwjaar"),
    Valentijn("valentijn"),
    Carnaval("carnaval"),
    Lente("lente"),
    Herfst("herfst"),
    Sinterklaas("sinterklaas"),
    Aprilgrap("aprilgrap"),
    Nationalefeestdag("nationalefeestdag"),
    Moederdag("moederdag"),
    Vaderdag("vaderdag"),
    Earthhour("earthhour"),
    Verjaardag("verjaardag"),
    Sintmaarten("sintmaarten");
    public final String value;
    NativeDevicesPatchRequestBodyConfigAppIcon(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigAppIcon forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "auto": return Auto;
            case "standaard": return Standaard;
            case "preview": return Preview;
            case "staging": return Staging;
            case "dev": return Dev;
            case "goud": return Goud;
            case "pride": return Pride;
            case "kerst": return Kerst;
            case "halloween": return Halloween;
            case "pasen": return Pasen;
            case "zomer": return Zomer;
            case "nieuwjaar": return Nieuwjaar;
            case "valentijn": return Valentijn;
            case "carnaval": return Carnaval;
            case "lente": return Lente;
            case "herfst": return Herfst;
            case "sinterklaas": return Sinterklaas;
            case "aprilgrap": return Aprilgrap;
            case "nationalefeestdag": return Nationalefeestdag;
            case "moederdag": return Moederdag;
            case "vaderdag": return Vaderdag;
            case "earthhour": return Earthhour;
            case "verjaardag": return Verjaardag;
            case "sintmaarten": return Sintmaarten;
            default: return null;
        }
    }
}
