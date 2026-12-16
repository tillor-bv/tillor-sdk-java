package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelStatus implements ValuedEnum {
    CANCELLED("CANCELLED"),
    COMPLETED("COMPLETED"),
    FAILED("FAILED"),
    PENDING("PENDING"),
    PROCESSING("PROCESSING"),
    SCHEDULED("SCHEDULED");
    public final String value;
    PrintQueueJobWithRelationsForCancelStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CANCELLED": return CANCELLED;
            case "COMPLETED": return COMPLETED;
            case "FAILED": return FAILED;
            case "PENDING": return PENDING;
            case "PROCESSING": return PROCESSING;
            case "SCHEDULED": return SCHEDULED;
            default: return null;
        }
    }
}
