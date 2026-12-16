package eu.tillor.sdk.generated.orgs.item.inbox.threads.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetResponseChannel implements ValuedEnum {
    INSTAGRAM("INSTAGRAM"),
    MESSENGER("MESSENGER"),
    WEBSITE("WEBSITE"),
    WHATSAPP("WHATSAPP");
    public final String value;
    GetResponseChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetResponseChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "INSTAGRAM": return INSTAGRAM;
            case "MESSENGER": return MESSENGER;
            case "WEBSITE": return WEBSITE;
            case "WHATSAPP": return WHATSAPP;
            default: return null;
        }
    }
}
