package eu.tillor.sdk.generated.orgs.item.taskviews.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PatchRequestBodyScope implements ValuedEnum {
    PERSONAL("PERSONAL"),
    ORGANIZATION("ORGANIZATION");
    public final String value;
    PatchRequestBodyScope(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PatchRequestBodyScope forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PERSONAL": return PERSONAL;
            case "ORGANIZATION": return ORGANIZATION;
            default: return null;
        }
    }
}
