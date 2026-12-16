package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SearchGetResponseReservationHitsSource implements ValuedEnum {
    API("API"),
    STAFF("STAFF"),
    WEBSITE("WEBSITE");
    public final String value;
    SearchGetResponseReservationHitsSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SearchGetResponseReservationHitsSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "API": return API;
            case "STAFF": return STAFF;
            case "WEBSITE": return WEBSITE;
            default: return null;
        }
    }
}
