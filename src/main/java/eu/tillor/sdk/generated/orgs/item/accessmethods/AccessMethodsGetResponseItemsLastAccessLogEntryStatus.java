package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodsGetResponseItemsLastAccessLogEntryStatus implements ValuedEnum {
    ALLOWED_ENTRY("ALLOWED_ENTRY"),
    ALLOWED_ENTRY_OPEN_FAILED("ALLOWED_ENTRY_OPEN_FAILED"),
    BLOCKED_ENTRY("BLOCKED_ENTRY"),
    BLOCKED_ENTRY_DENIED("BLOCKED_ENTRY_DENIED"),
    BLOCKED_ENTRY_DEVICE_ERROR("BLOCKED_ENTRY_DEVICE_ERROR"),
    BLOCKED_ENTRY_DIRECTION_MISMATCH("BLOCKED_ENTRY_DIRECTION_MISMATCH"),
    BLOCKED_ENTRY_EXPIRED("BLOCKED_ENTRY_EXPIRED"),
    BLOCKED_ENTRY_INACTIVE("BLOCKED_ENTRY_INACTIVE"),
    BLOCKED_ENTRY_INVALID("BLOCKED_ENTRY_INVALID"),
    BLOCKED_ENTRY_NO_CAR("BLOCKED_ENTRY_NO_CAR"),
    SOFT_BLOCKED_ENTRY("SOFT_BLOCKED_ENTRY"),
    SYSTEM_MESSAGE("SYSTEM_MESSAGE"),
    UNKNOWN("UNKNOWN");
    public final String value;
    AccessMethodsGetResponseItemsLastAccessLogEntryStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodsGetResponseItemsLastAccessLogEntryStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ALLOWED_ENTRY": return ALLOWED_ENTRY;
            case "ALLOWED_ENTRY_OPEN_FAILED": return ALLOWED_ENTRY_OPEN_FAILED;
            case "BLOCKED_ENTRY": return BLOCKED_ENTRY;
            case "BLOCKED_ENTRY_DENIED": return BLOCKED_ENTRY_DENIED;
            case "BLOCKED_ENTRY_DEVICE_ERROR": return BLOCKED_ENTRY_DEVICE_ERROR;
            case "BLOCKED_ENTRY_DIRECTION_MISMATCH": return BLOCKED_ENTRY_DIRECTION_MISMATCH;
            case "BLOCKED_ENTRY_EXPIRED": return BLOCKED_ENTRY_EXPIRED;
            case "BLOCKED_ENTRY_INACTIVE": return BLOCKED_ENTRY_INACTIVE;
            case "BLOCKED_ENTRY_INVALID": return BLOCKED_ENTRY_INVALID;
            case "BLOCKED_ENTRY_NO_CAR": return BLOCKED_ENTRY_NO_CAR;
            case "SOFT_BLOCKED_ENTRY": return SOFT_BLOCKED_ENTRY;
            case "SYSTEM_MESSAGE": return SYSTEM_MESSAGE;
            case "UNKNOWN": return UNKNOWN;
            default: return null;
        }
    }
}
