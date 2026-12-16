package eu.tillor.sdk.generated.orgs.item.inbox.threads.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PatchRequestBodyAiAssistantMode implements ValuedEnum {
    AUTO("AUTO"),
    ENABLED("ENABLED"),
    DISABLED("DISABLED");
    public final String value;
    PatchRequestBodyAiAssistantMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PatchRequestBodyAiAssistantMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AUTO": return AUTO;
            case "ENABLED": return ENABLED;
            case "DISABLED": return DISABLED;
            default: return null;
        }
    }
}
