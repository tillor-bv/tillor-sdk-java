package eu.tillor.sdk.generated.orgs.item.holidays;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum HolidaysGetResponseItemsType implements ValuedEnum {
    Public("Public"),
    Bank("Bank"),
    Optional("Optional"),
    School("School"),
    BackToSchool("BackToSchool"),
    EndOfLessons("EndOfLessons");
    public final String value;
    HolidaysGetResponseItemsType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static HolidaysGetResponseItemsType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "Public": return Public;
            case "Bank": return Bank;
            case "Optional": return Optional;
            case "School": return School;
            case "BackToSchool": return BackToSchool;
            case "EndOfLessons": return EndOfLessons;
            default: return null;
        }
    }
}
