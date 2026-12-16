package eu.tillor.sdk.generated.orgs.item.taskviews;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TaskViewsPostRequestBodyScope implements ValuedEnum {
    PERSONAL("PERSONAL"),
    ORGANIZATION("ORGANIZATION");
    public final String value;
    TaskViewsPostRequestBodyScope(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TaskViewsPostRequestBodyScope forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PERSONAL": return PERSONAL;
            case "ORGANIZATION": return ORGANIZATION;
            default: return null;
        }
    }
}
