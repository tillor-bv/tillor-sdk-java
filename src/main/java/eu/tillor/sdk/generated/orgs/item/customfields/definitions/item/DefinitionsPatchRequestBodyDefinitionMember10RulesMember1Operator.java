package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPatchRequestBodyDefinitionMember10RulesMember1Operator implements ValuedEnum {
    Before("before"),
    OnOrBefore("onOrBefore"),
    After("after"),
    OnOrAfter("onOrAfter");
    public final String value;
    DefinitionsPatchRequestBodyDefinitionMember10RulesMember1Operator(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPatchRequestBodyDefinitionMember10RulesMember1Operator forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "before": return Before;
            case "onOrBefore": return OnOrBefore;
            case "after": return After;
            case "onOrAfter": return OnOrAfter;
            default: return null;
        }
    }
}
