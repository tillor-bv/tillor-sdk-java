package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5Icon implements ValuedEnum {
    Map("map"),
    Globe("globe"),
    Info("info"),
    Calendar("calendar"),
    Utensils("utensils"),
    Wifi("wifi"),
    Phone("phone"),
    Ticket("ticket");
    public final String value;
    NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5Icon(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember5Icon forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "map": return Map;
            case "globe": return Globe;
            case "info": return Info;
            case "calendar": return Calendar;
            case "utensils": return Utensils;
            case "wifi": return Wifi;
            case "phone": return Phone;
            case "ticket": return Ticket;
            default: return null;
        }
    }
}
