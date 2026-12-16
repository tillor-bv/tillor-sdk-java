package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPatchRequestBodyDefinitionMember13RulesMember1OffsetUnit implements ValuedEnum {
    Days("days"),
    Weeks("weeks"),
    Months("months");
    public final String value;
    DefinitionsPatchRequestBodyDefinitionMember13RulesMember1OffsetUnit(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPatchRequestBodyDefinitionMember13RulesMember1OffsetUnit forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "days": return Days;
            case "weeks": return Weeks;
            case "months": return Months;
            default: return null;
        }
    }
}
