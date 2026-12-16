package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition implements ValuedEnum {
    After("after"),
    Before("before");
    public final String value;
    CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsLayoutPosition forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "after": return After;
            case "before": return Before;
            default: return null;
        }
    }
}
