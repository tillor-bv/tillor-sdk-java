package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FilterConditionsPreset implements ValuedEnum {
    Future("future"),
    NextWeek("nextWeek"),
    Overdue("overdue"),
    Past("past"),
    ThisMonth("thisMonth"),
    ThisWeek("thisWeek"),
    Today("today"),
    Tomorrow("tomorrow");
    public final String value;
    FilterConditionsPreset(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FilterConditionsPreset forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "future": return Future;
            case "nextWeek": return NextWeek;
            case "overdue": return Overdue;
            case "past": return Past;
            case "thisMonth": return ThisMonth;
            case "thisWeek": return ThisWeek;
            case "today": return Today;
            case "tomorrow": return Tomorrow;
            default: return null;
        }
    }
}
