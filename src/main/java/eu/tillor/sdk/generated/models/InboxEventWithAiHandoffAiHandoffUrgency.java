package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxEventWithAiHandoffAiHandoffUrgency implements ValuedEnum {
    STANDARD("STANDARD"),
    URGENT("URGENT");
    public final String value;
    InboxEventWithAiHandoffAiHandoffUrgency(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxEventWithAiHandoffAiHandoffUrgency forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "STANDARD": return STANDARD;
            case "URGENT": return URGENT;
            default: return null;
        }
    }
}
