package eu.tillor.sdk.generated.orgs.item.holidays;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetKindQueryParameterType implements ValuedEnum {
    School("school"),
    Public("public");
    public final String value;
    GetKindQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetKindQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "school": return School;
            case "public": return Public;
            default: return null;
        }
    }
}
