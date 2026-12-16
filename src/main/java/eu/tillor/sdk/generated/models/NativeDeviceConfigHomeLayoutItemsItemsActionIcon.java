package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigHomeLayoutItemsItemsActionIcon implements ValuedEnum {
    Calendar("calendar"),
    Globe("globe"),
    Info("info"),
    Map("map"),
    Phone("phone"),
    Ticket("ticket"),
    Utensils("utensils"),
    Wifi("wifi");
    public final String value;
    NativeDeviceConfigHomeLayoutItemsItemsActionIcon(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigHomeLayoutItemsItemsActionIcon forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "calendar": return Calendar;
            case "globe": return Globe;
            case "info": return Info;
            case "map": return Map;
            case "phone": return Phone;
            case "ticket": return Ticket;
            case "utensils": return Utensils;
            case "wifi": return Wifi;
            default: return null;
        }
    }
}
