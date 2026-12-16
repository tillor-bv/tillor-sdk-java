package eu.tillor.sdk.generated.orgs.item.comments;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommentsPostRequestBodyStyle implements ValuedEnum {
    NORMAL("NORMAL"),
    INFO("INFO"),
    WARNING("WARNING"),
    ALERT("ALERT");
    public final String value;
    CommentsPostRequestBodyStyle(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommentsPostRequestBodyStyle forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NORMAL": return NORMAL;
            case "INFO": return INFO;
            case "WARNING": return WARNING;
            case "ALERT": return ALERT;
            default: return null;
        }
    }
}
