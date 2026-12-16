package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxThreadWithRelationsAiAssistantMode implements ValuedEnum {
    AUTO("AUTO"),
    DISABLED("DISABLED"),
    ENABLED("ENABLED");
    public final String value;
    InboxThreadWithRelationsAiAssistantMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxThreadWithRelationsAiAssistantMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AUTO": return AUTO;
            case "DISABLED": return DISABLED;
            case "ENABLED": return ENABLED;
            default: return null;
        }
    }
}
