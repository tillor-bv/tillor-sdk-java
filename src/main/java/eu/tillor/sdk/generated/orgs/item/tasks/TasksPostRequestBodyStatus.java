package eu.tillor.sdk.generated.orgs.item.tasks;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TasksPostRequestBodyStatus implements ValuedEnum {
    PENDING("PENDING"),
    IN_PROGRESS("IN_PROGRESS"),
    WAITING("WAITING"),
    COMPLETED("COMPLETED");
    public final String value;
    TasksPostRequestBodyStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TasksPostRequestBodyStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PENDING": return PENDING;
            case "IN_PROGRESS": return IN_PROGRESS;
            case "WAITING": return WAITING;
            case "COMPLETED": return COMPLETED;
            default: return null;
        }
    }
}
