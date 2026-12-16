package eu.tillor.sdk.generated.orgs.item.addresses.suggestions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetModeQueryParameterType implements ValuedEnum {
    Complete("complete"),
    Verify("verify");
    public final String value;
    GetModeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetModeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "complete": return Complete;
            case "verify": return Verify;
            default: return null;
        }
    }
}
