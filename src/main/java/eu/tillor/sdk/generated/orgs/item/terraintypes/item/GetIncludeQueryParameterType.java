package eu.tillor.sdk.generated.orgs.item.terraintypes.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Terrains("terrains"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    BookingRates("bookingRates"),
    BookingClosures("bookingClosures"),
    BookingPromoCodes("bookingPromoCodes"),
    BookingExtras("bookingExtras");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "terrains": return Terrains;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "bookingRates": return BookingRates;
            case "bookingClosures": return BookingClosures;
            case "bookingPromoCodes": return BookingPromoCodes;
            case "bookingExtras": return BookingExtras;
            default: return null;
        }
    }
}
