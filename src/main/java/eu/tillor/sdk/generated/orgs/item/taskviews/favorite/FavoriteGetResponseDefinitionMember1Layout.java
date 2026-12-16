package eu.tillor.sdk.generated.orgs.item.taskviews.favorite;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FavoriteGetResponseDefinitionMember1Layout implements ValuedEnum {
    TABLE("TABLE"),
    BOARD("BOARD"),
    CALENDAR("CALENDAR");
    public final String value;
    FavoriteGetResponseDefinitionMember1Layout(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FavoriteGetResponseDefinitionMember1Layout forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "TABLE": return TABLE;
            case "BOARD": return BOARD;
            case "CALENDAR": return CALENDAR;
            default: return null;
        }
    }
}
