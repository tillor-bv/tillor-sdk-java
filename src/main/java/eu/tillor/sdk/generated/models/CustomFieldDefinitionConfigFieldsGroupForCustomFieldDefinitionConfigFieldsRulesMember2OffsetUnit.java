package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit implements ValuedEnum {
    Days("days"),
    Months("months"),
    Weeks("weeks");
    public final String value;
    CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2OffsetUnit forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "days": return Days;
            case "months": return Months;
            case "weeks": return Weeks;
            default: return null;
        }
    }
}
