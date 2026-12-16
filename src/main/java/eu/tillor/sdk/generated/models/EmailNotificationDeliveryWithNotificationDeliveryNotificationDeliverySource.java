package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EmailNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource implements ValuedEnum {
    EXTERNAL("EXTERNAL"),
    INTERNAL("INTERNAL");
    public final String value;
    EmailNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EmailNotificationDeliveryWithNotificationDeliveryNotificationDeliverySource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "EXTERNAL": return EXTERNAL;
            case "INTERNAL": return INTERNAL;
            default: return null;
        }
    }
}
