package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GroupsGetResponseViewDefinitionLayout implements ValuedEnum {
    TABLE("TABLE"),
    BOARD("BOARD"),
    CALENDAR("CALENDAR");
    public final String value;
    GroupsGetResponseViewDefinitionLayout(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GroupsGetResponseViewDefinitionLayout forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "TABLE": return TABLE;
            case "BOARD": return BOARD;
            case "CALENDAR": return CALENDAR;
            default: return null;
        }
    }
}
