package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRulesOperator implements ValuedEnum {
    Is("is"),
    IsNot("isNot"),
    Contains("contains"),
    GreaterThan("greaterThan"),
    LessThan("lessThan"),
    IsOneOf("isOneOf"),
    IsNotOneOf("isNotOneOf"),
    IsEmpty("isEmpty"),
    IsNotEmpty("isNotEmpty");
    public final String value;
    DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRulesOperator(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRulesOperator forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "is": return Is;
            case "isNot": return IsNot;
            case "contains": return Contains;
            case "greaterThan": return GreaterThan;
            case "lessThan": return LessThan;
            case "isOneOf": return IsOneOf;
            case "isNotOneOf": return IsNotOneOf;
            case "isEmpty": return IsEmpty;
            case "isNotEmpty": return IsNotEmpty;
            default: return null;
        }
    }
}
