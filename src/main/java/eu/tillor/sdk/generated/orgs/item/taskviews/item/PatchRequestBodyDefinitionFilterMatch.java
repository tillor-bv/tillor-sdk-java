package eu.tillor.sdk.generated.orgs.item.taskviews.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PatchRequestBodyDefinitionFilterMatch implements ValuedEnum {
    All("all"),
    Any("any");
    public final String value;
    PatchRequestBodyDefinitionFilterMatch(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PatchRequestBodyDefinitionFilterMatch forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "all": return All;
            case "any": return Any;
            default: return null;
        }
    }
}
