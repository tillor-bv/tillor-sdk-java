package eu.tillor.sdk.generated.orgs.item.tasks.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PatchRequestBodyActionsTone implements ValuedEnum {
    NEUTRAL("NEUTRAL"),
    POSITIVE("POSITIVE"),
    NEGATIVE("NEGATIVE");
    public final String value;
    PatchRequestBodyActionsTone(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PatchRequestBodyActionsTone forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NEUTRAL": return NEUTRAL;
            case "POSITIVE": return POSITIVE;
            case "NEGATIVE": return NEGATIVE;
            default: return null;
        }
    }
}
