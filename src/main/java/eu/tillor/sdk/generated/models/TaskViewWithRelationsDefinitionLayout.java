package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TaskViewWithRelationsDefinitionLayout implements ValuedEnum {
    TABLE("TABLE"),
    BOARD("BOARD"),
    CALENDAR("CALENDAR");
    public final String value;
    TaskViewWithRelationsDefinitionLayout(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TaskViewWithRelationsDefinitionLayout forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "TABLE": return TABLE;
            case "BOARD": return BOARD;
            case "CALENDAR": return CALENDAR;
            default: return null;
        }
    }
}
