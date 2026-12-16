package eu.tillor.sdk.generated.orgs.item.webhooks.retrydeliveries;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum RetryDeliveriesPostRequestBodyMode implements ValuedEnum {
    Failed("failed"),
    Force("force");
    public final String value;
    RetryDeliveriesPostRequestBodyMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static RetryDeliveriesPostRequestBodyMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "failed": return Failed;
            case "force": return Force;
            default: return null;
        }
    }
}
