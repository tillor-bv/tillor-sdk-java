package eu.tillor.sdk.generated.orgs.item.meters.item.consumptiontrends;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetGranularityQueryParameterType implements ValuedEnum {
    Day("day"),
    Hour("hour");
    public final String value;
    GetGranularityQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetGranularityQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "day": return Day;
            case "hour": return Hour;
            default: return null;
        }
    }
}
