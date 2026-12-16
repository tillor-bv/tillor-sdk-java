package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxThreadWithRelationsChannel implements ValuedEnum {
    INSTAGRAM("INSTAGRAM"),
    MESSENGER("MESSENGER"),
    WEBSITE("WEBSITE"),
    WHATSAPP("WHATSAPP");
    public final String value;
    InboxThreadWithRelationsChannel(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxThreadWithRelationsChannel forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
