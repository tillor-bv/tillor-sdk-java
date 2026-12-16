package eu.tillor.sdk.generated.orgs.item.taskviews.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PatchRequestBodyKind implements ValuedEnum {
    MANUAL("MANUAL"),
    SMART("SMART");
    public final String value;
    PatchRequestBodyKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PatchRequestBodyKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "MANUAL": return MANUAL;
            case "SMART": return SMART;
            default: return null;
        }
    }
}
