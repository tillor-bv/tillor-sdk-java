package eu.tillor.sdk.generated.orgs.item.tasklinks.item.item.customer;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomerGetResponseCustomerType implements ValuedEnum {
    STANDARD("STANDARD"),
    WORKER_RENTAL_CARAVAN("WORKER_RENTAL_CARAVAN"),
    WORKER_TOWING_CARAVAN("WORKER_TOWING_CARAVAN");
    public final String value;
    CustomerGetResponseCustomerType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomerGetResponseCustomerType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "STANDARD": return STANDARD;
            case "WORKER_RENTAL_CARAVAN": return WORKER_RENTAL_CARAVAN;
            case "WORKER_TOWING_CARAVAN": return WORKER_TOWING_CARAVAN;
            default: return null;
        }
    }
}
