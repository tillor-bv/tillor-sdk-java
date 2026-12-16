package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PaymentGroupWithRelationsStatus implements ValuedEnum {
    ASSIGNED("ASSIGNED"),
    OPEN("OPEN");
    public final String value;
    PaymentGroupWithRelationsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PaymentGroupWithRelationsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ASSIGNED": return ASSIGNED;
            case "OPEN": return OPEN;
            default: return null;
        }
    }
}
