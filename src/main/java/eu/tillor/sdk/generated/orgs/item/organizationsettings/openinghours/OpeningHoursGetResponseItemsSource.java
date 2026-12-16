package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OpeningHoursGetResponseItemsSource implements ValuedEnum {
    Exception("exception"),
    Period("period"),
    Regular("regular");
    public final String value;
    OpeningHoursGetResponseItemsSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OpeningHoursGetResponseItemsSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "exception": return Exception;
            case "period": return Period;
            case "regular": return Regular;
            default: return null;
        }
    }
}
