package eu.tillor.sdk.generated.orgs.item.pushnotificationdeliveries.item.resend;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ResendPostResponseOutcome implements ValuedEnum {
    Delivered("delivered"),
    No_subscriptions("no_subscriptions"),
    All_failed("all_failed");
    public final String value;
    ResendPostResponseOutcome(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ResendPostResponseOutcome forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "delivered": return Delivered;
            case "no_subscriptions": return No_subscriptions;
            case "all_failed": return All_failed;
            default: return null;
        }
    }
}
