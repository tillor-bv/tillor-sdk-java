package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPatchRequestBodyDefinitionMember11LayoutPosition implements ValuedEnum {
    Before("before"),
    After("after");
    public final String value;
    DefinitionsPatchRequestBodyDefinitionMember11LayoutPosition(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPatchRequestBodyDefinitionMember11LayoutPosition forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "before": return Before;
            case "after": return After;
            default: return null;
        }
    }
}
