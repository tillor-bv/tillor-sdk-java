package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelPrintQueueJobTaskPriority implements ValuedEnum {
    HIGH("HIGH"),
    LOW("LOW"),
    MEDIUM("MEDIUM"),
    URGENT("URGENT");
    public final String value;
    PrintQueueJobWithRelationsForCancelPrintQueueJobTaskPriority(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelPrintQueueJobTaskPriority forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "HIGH": return HIGH;
            case "LOW": return LOW;
            case "MEDIUM": return MEDIUM;
            case "URGENT": return URGENT;
            default: return null;
        }
    }
}
