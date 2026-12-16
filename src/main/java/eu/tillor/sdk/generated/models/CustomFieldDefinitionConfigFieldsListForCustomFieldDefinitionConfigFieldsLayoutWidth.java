package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayoutWidth implements ValuedEnum {
    Full("full"),
    Half("half");
    public final String value;
    CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayoutWidth(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayoutWidth forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "full": return Full;
            case "half": return Half;
            default: return null;
        }
    }
}
