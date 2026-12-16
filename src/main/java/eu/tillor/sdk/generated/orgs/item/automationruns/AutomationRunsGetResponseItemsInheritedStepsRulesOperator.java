package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AutomationRunsGetResponseItemsInheritedStepsRulesOperator implements ValuedEnum {
    Contains("contains"),
    GreaterThan("greaterThan"),
    Is("is"),
    IsEmpty("isEmpty"),
    IsNot("isNot"),
    IsNotEmpty("isNotEmpty"),
    IsNotOneOf("isNotOneOf"),
    IsOneOf("isOneOf"),
    LessThan("lessThan");
    public final String value;
    AutomationRunsGetResponseItemsInheritedStepsRulesOperator(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AutomationRunsGetResponseItemsInheritedStepsRulesOperator forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "contains": return Contains;
            case "greaterThan": return GreaterThan;
            case "is": return Is;
            case "isEmpty": return IsEmpty;
            case "isNot": return IsNot;
            case "isNotEmpty": return IsNotEmpty;
            case "isNotOneOf": return IsNotOneOf;
            case "isOneOf": return IsOneOf;
            case "lessThan": return LessThan;
            default: return null;
        }
    }
}
