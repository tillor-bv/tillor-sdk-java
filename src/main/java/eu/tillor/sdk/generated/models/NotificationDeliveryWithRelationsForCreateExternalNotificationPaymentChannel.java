package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel implements ValuedEnum {
    BANK_TRANSFER("BANK_TRANSFER"),
    MANDATE("MANDATE"),
    MANUAL("MANUAL"),
    ONLINE("ONLINE"),
    TERMINAL("TERMINAL");
    public final String value;
    NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BANK_TRANSFER": return BANK_TRANSFER;
            case "MANDATE": return MANDATE;
            case "MANUAL": return MANUAL;
            case "ONLINE": return ONLINE;
            case "TERMINAL": return TERMINAL;
            default: return null;
        }
    }
}
