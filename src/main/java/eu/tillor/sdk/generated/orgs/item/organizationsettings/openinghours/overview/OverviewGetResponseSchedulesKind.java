package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours.overview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OverviewGetResponseSchedulesKind implements ValuedEnum {
    Regular("regular"),
    Period("period");
    public final String value;
    OverviewGetResponseSchedulesKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OverviewGetResponseSchedulesKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "regular": return Regular;
            case "period": return Period;
            default: return null;
        }
    }
}
