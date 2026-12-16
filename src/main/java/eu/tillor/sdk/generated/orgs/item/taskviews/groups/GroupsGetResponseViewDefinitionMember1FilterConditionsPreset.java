package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GroupsGetResponseViewDefinitionMember1FilterConditionsPreset implements ValuedEnum {
    Overdue("overdue"),
    Today("today"),
    Tomorrow("tomorrow"),
    ThisWeek("thisWeek"),
    NextWeek("nextWeek"),
    ThisMonth("thisMonth"),
    Past("past"),
    Future("future");
    public final String value;
    GroupsGetResponseViewDefinitionMember1FilterConditionsPreset(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GroupsGetResponseViewDefinitionMember1FilterConditionsPreset forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "overdue": return Overdue;
            case "today": return Today;
            case "tomorrow": return Tomorrow;
            case "thisWeek": return ThisWeek;
            case "nextWeek": return NextWeek;
            case "thisMonth": return ThisMonth;
            case "past": return Past;
            case "future": return Future;
            default: return null;
        }
    }
}
