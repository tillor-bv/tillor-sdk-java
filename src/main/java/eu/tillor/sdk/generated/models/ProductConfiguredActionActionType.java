package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ProductConfiguredActionActionType implements ValuedEnum {
    CREATE_ACCESS_METHOD("CREATE_ACCESS_METHOD"),
    EXTEND_ACCESS_METHOD("EXTEND_ACCESS_METHOD"),
    EXTEND_OCCUPATION_PERIOD("EXTEND_OCCUPATION_PERIOD"),
    METER_CONSUMPTION("METER_CONSUMPTION"),
    PERIOD("PERIOD"),
    PREVENT_BOOKING("PREVENT_BOOKING"),
    PRINT_A4("PRINT_A4"),
    PRINT_THERMAL("PRINT_THERMAL"),
    REQUEST_CONTACT_DETAILS("REQUEST_CONTACT_DETAILS"),
    SHOW_ALERT("SHOW_ALERT"),
    TOP_UP_NFC_TAG("TOP_UP_NFC_TAG");
    public final String value;
    ProductConfiguredActionActionType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ProductConfiguredActionActionType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CREATE_ACCESS_METHOD": return CREATE_ACCESS_METHOD;
            case "EXTEND_ACCESS_METHOD": return EXTEND_ACCESS_METHOD;
            case "EXTEND_OCCUPATION_PERIOD": return EXTEND_OCCUPATION_PERIOD;
            case "METER_CONSUMPTION": return METER_CONSUMPTION;
            case "PERIOD": return PERIOD;
            case "PREVENT_BOOKING": return PREVENT_BOOKING;
            case "PRINT_A4": return PRINT_A4;
            case "PRINT_THERMAL": return PRINT_THERMAL;
            case "REQUEST_CONTACT_DETAILS": return REQUEST_CONTACT_DETAILS;
            case "SHOW_ALERT": return SHOW_ALERT;
            case "TOP_UP_NFC_TAG": return TOP_UP_NFC_TAG;
            default: return null;
        }
    }
}
