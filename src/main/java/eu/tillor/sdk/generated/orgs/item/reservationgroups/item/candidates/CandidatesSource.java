package eu.tillor.sdk.generated.orgs.item.reservationgroups.item.candidates;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CandidatesSource implements ValuedEnum {
    API("API"),
    STAFF("STAFF"),
    WEBSITE("WEBSITE");
    public final String value;
    CandidatesSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CandidatesSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "API": return API;
            case "STAFF": return STAFF;
            case "WEBSITE": return WEBSITE;
            default: return null;
        }
    }
}
