package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WhatsAppNotificationDeliveryWithNotificationDeliveryStatus implements ValuedEnum {
    BOUNCED("BOUNCED"),
    COMPLAINED("COMPLAINED"),
    DELAYED("DELAYED"),
    FAILED("FAILED"),
    PENDING("PENDING"),
    SENT("SENT"),
    SKIPPED("SKIPPED");
    public final String value;
    WhatsAppNotificationDeliveryWithNotificationDeliveryStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WhatsAppNotificationDeliveryWithNotificationDeliveryStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BOUNCED": return BOUNCED;
            case "COMPLAINED": return COMPLAINED;
            case "DELAYED": return DELAYED;
            case "FAILED": return FAILED;
            case "PENDING": return PENDING;
            case "SENT": return SENT;
            case "SKIPPED": return SKIPPED;
            default: return null;
        }
    }
}
