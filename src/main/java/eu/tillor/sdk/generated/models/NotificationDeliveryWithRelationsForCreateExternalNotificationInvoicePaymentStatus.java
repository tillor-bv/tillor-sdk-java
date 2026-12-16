package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NotificationDeliveryWithRelationsForCreateExternalNotificationInvoicePaymentStatus implements ValuedEnum {
    PAID("PAID"),
    PARTIALLY_PAID("PARTIALLY_PAID"),
    PENDING("PENDING"),
    UNPAID("UNPAID");
    public final String value;
    NotificationDeliveryWithRelationsForCreateExternalNotificationInvoicePaymentStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NotificationDeliveryWithRelationsForCreateExternalNotificationInvoicePaymentStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PAID": return PAID;
            case "PARTIALLY_PAID": return PARTIALLY_PAID;
            case "PENDING": return PENDING;
            case "UNPAID": return UNPAID;
            default: return null;
        }
    }
}
