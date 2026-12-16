package eu.tillor.sdk.generated.orgs.item.inbox;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxGetResponseItemsStatus implements ValuedEnum {
    ARCHIVED("ARCHIVED"),
    OPEN("OPEN");
    public final String value;
    InboxGetResponseItemsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxGetResponseItemsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ARCHIVED": return ARCHIVED;
            case "OPEN": return OPEN;
            default: return null;
        }
    }
}
