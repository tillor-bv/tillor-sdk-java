package eu.tillor.sdk.generated.orgs.item.accessmethods.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodsPutRequestBodyStatus implements ValuedEnum {
    BLOCKED("BLOCKED"),
    INACTIVE("INACTIVE"),
    SOFT_BLOCKED("SOFT_BLOCKED"),
    ACTIVE("ACTIVE");
    public final String value;
    AccessMethodsPutRequestBodyStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodsPutRequestBodyStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BLOCKED": return BLOCKED;
            case "INACTIVE": return INACTIVE;
            case "SOFT_BLOCKED": return SOFT_BLOCKED;
            case "ACTIVE": return ACTIVE;
            default: return null;
        }
    }
}
