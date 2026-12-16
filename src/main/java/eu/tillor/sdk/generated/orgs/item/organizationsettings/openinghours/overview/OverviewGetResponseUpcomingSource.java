package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours.overview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OverviewGetResponseUpcomingSource implements ValuedEnum {
    Exception("exception"),
    Period("period"),
    Regular("regular");
    public final String value;
    OverviewGetResponseUpcomingSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OverviewGetResponseUpcomingSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "exception": return Exception;
            case "period": return Period;
            case "regular": return Regular;
            default: return null;
        }
    }
}
