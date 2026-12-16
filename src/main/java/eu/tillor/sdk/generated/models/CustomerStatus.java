package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomerStatus implements ValuedEnum {
    BLACKLISTED("BLACKLISTED"),
    DEFAULT("DEFAULT"),
    PREFERRED("PREFERRED"),
    VIP("VIP"),
    WARNING("WARNING");
    public final String value;
    CustomerStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomerStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BLACKLISTED": return BLACKLISTED;
            case "DEFAULT": return DEFAULT;
            case "PREFERRED": return PREFERRED;
            case "VIP": return VIP;
            case "WARNING": return WARNING;
            default: return null;
        }
    }
}
