package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator implements ValuedEnum {
    After("after"),
    Before("before"),
    OnOrAfter("onOrAfter"),
    OnOrBefore("onOrBefore");
    public final String value;
    CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFieldsRulesMember2Operator forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "after": return After;
            case "before": return Before;
            case "onOrAfter": return OnOrAfter;
            case "onOrBefore": return OnOrBefore;
            default: return null;
        }
    }
}
