package eu.tillor.sdk.generated.orgs.item.vehiclepresences.trends;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TrendsGetResponseGranularity implements ValuedEnum {
    Day("day"),
    Hour("hour");
    public final String value;
    TrendsGetResponseGranularity(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TrendsGetResponseGranularity forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "day": return Day;
            case "hour": return Hour;
            default: return null;
        }
    }
}
