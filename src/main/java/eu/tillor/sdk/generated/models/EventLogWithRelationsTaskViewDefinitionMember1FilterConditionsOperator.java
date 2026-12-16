package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator implements ValuedEnum {
    In("in"),
    NotIn("notIn"),
    IsEmpty("isEmpty"),
    IsNotEmpty("isNotEmpty"),
    Contains("contains"),
    NotContains("notContains"),
    Between("between"),
    Relative("relative");
    public final String value;
    EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsOperator forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "in": return In;
            case "notIn": return NotIn;
            case "isEmpty": return IsEmpty;
            case "isNotEmpty": return IsNotEmpty;
            case "contains": return Contains;
            case "notContains": return NotContains;
            case "between": return Between;
            case "relative": return Relative;
            default: return null;
        }
    }
}
