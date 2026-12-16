package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus implements ValuedEnum {
    AUTHORIZED("AUTHORIZED"),
    CANCELED("CANCELED"),
    CHARGED_BACK("CHARGED_BACK"),
    EXPIRED("EXPIRED"),
    FAILED("FAILED"),
    PAID("PAID"),
    PARTIALLY_REFUNDED("PARTIALLY_REFUNDED"),
    PARTIAL_REFUND_PENDING("PARTIAL_REFUND_PENDING"),
    PENDING("PENDING"),
    REFUNDED("REFUNDED"),
    REFUND_PENDING("REFUND_PENDING");
    public final String value;
    NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AUTHORIZED": return AUTHORIZED;
            case "CANCELED": return CANCELED;
            case "CHARGED_BACK": return CHARGED_BACK;
            case "EXPIRED": return EXPIRED;
            case "FAILED": return FAILED;
            case "PAID": return PAID;
            case "PARTIALLY_REFUNDED": return PARTIALLY_REFUNDED;
            case "PARTIAL_REFUND_PENDING": return PARTIAL_REFUND_PENDING;
            case "PENDING": return PENDING;
            case "REFUNDED": return REFUNDED;
            case "REFUND_PENDING": return REFUND_PENDING;
            default: return null;
        }
    }
}
