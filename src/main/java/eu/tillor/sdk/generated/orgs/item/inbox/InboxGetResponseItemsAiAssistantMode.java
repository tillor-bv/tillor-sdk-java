package eu.tillor.sdk.generated.orgs.item.inbox;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxGetResponseItemsAiAssistantMode implements ValuedEnum {
    AUTO("AUTO"),
    DISABLED("DISABLED"),
    ENABLED("ENABLED");
    public final String value;
    InboxGetResponseItemsAiAssistantMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxGetResponseItemsAiAssistantMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AUTO": return AUTO;
            case "DISABLED": return DISABLED;
            case "ENABLED": return ENABLED;
            default: return null;
        }
    }
}
