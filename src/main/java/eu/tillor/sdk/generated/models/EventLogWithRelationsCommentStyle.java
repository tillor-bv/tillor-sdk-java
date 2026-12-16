package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsCommentStyle implements ValuedEnum {
    ALERT("ALERT"),
    INFO("INFO"),
    NORMAL("NORMAL"),
    WARNING("WARNING");
    public final String value;
    EventLogWithRelationsCommentStyle(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsCommentStyle forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ALERT": return ALERT;
            case "INFO": return INFO;
            case "NORMAL": return NORMAL;
            case "WARNING": return WARNING;
            default: return null;
        }
    }
}
