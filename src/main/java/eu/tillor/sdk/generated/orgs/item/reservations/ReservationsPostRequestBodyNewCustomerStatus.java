package eu.tillor.sdk.generated.orgs.item.reservations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ReservationsPostRequestBodyNewCustomerStatus implements ValuedEnum {
    DEFAULT("DEFAULT"),
    PREFERRED("PREFERRED"),
    WARNING("WARNING"),
    BLACKLISTED("BLACKLISTED"),
    VIP("VIP");
    public final String value;
    ReservationsPostRequestBodyNewCustomerStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ReservationsPostRequestBodyNewCustomerStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DEFAULT": return DEFAULT;
            case "PREFERRED": return PREFERRED;
            case "WARNING": return WARNING;
            case "BLACKLISTED": return BLACKLISTED;
            case "VIP": return VIP;
            default: return null;
        }
    }
}
