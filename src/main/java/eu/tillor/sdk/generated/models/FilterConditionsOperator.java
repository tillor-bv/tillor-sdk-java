package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FilterConditionsOperator implements ValuedEnum {
    Between("between"),
    Contains("contains"),
    In("in"),
    IsEmpty("isEmpty"),
    IsNotEmpty("isNotEmpty"),
    NotContains("notContains"),
    NotIn("notIn"),
    Relative("relative");
    public final String value;
    FilterConditionsOperator(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FilterConditionsOperator forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "between": return Between;
            case "contains": return Contains;
            case "in": return In;
            case "isEmpty": return IsEmpty;
            case "isNotEmpty": return IsNotEmpty;
            case "notContains": return NotContains;
            case "notIn": return NotIn;
            case "relative": return Relative;
            default: return null;
        }
    }
}
