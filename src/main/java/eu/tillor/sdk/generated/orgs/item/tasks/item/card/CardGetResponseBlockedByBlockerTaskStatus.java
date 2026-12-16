package eu.tillor.sdk.generated.orgs.item.tasks.item.card;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CardGetResponseBlockedByBlockerTaskStatus implements ValuedEnum {
    COMPLETED("COMPLETED"),
    IN_PROGRESS("IN_PROGRESS"),
    PENDING("PENDING"),
    WAITING("WAITING");
    public final String value;
    CardGetResponseBlockedByBlockerTaskStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CardGetResponseBlockedByBlockerTaskStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "COMPLETED": return COMPLETED;
            case "IN_PROGRESS": return IN_PROGRESS;
            case "PENDING": return PENDING;
            case "WAITING": return WAITING;
            default: return null;
        }
    }
}
