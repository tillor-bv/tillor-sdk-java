package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelPrintQueueJobAccessMethodStatus implements ValuedEnum {
    ACTIVE("ACTIVE"),
    BLOCKED("BLOCKED"),
    INACTIVE("INACTIVE"),
    SOFT_BLOCKED("SOFT_BLOCKED");
    public final String value;
    PrintQueueJobWithRelationsForCancelPrintQueueJobAccessMethodStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelPrintQueueJobAccessMethodStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACTIVE": return ACTIVE;
            case "BLOCKED": return BLOCKED;
            case "INACTIVE": return INACTIVE;
            case "SOFT_BLOCKED": return SOFT_BLOCKED;
            default: return null;
        }
    }
}
