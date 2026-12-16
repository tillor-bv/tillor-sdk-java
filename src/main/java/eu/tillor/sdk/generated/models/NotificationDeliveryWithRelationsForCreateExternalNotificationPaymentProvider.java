package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider implements ValuedEnum {
    ENABLE_BANKING("ENABLE_BANKING"),
    MANUAL("MANUAL"),
    MOLLIE("MOLLIE"),
    PONTO("PONTO");
    public final String value;
    NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NotificationDeliveryWithRelationsForCreateExternalNotificationPaymentProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ENABLE_BANKING": return ENABLE_BANKING;
            case "MANUAL": return MANUAL;
            case "MOLLIE": return MOLLIE;
            case "PONTO": return PONTO;
            default: return null;
        }
    }
}
