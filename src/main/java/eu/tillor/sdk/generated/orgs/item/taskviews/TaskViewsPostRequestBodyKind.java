package eu.tillor.sdk.generated.orgs.item.taskviews;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TaskViewsPostRequestBodyKind implements ValuedEnum {
    MANUAL("MANUAL"),
    SMART("SMART");
    public final String value;
    TaskViewsPostRequestBodyKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TaskViewsPostRequestBodyKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "MANUAL": return MANUAL;
            case "SMART": return SMART;
            default: return null;
        }
    }
}
