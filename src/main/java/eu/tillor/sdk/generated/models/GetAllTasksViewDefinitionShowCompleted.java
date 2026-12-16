package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetAllTasksViewDefinitionShowCompleted implements ValuedEnum {
    Oned("1d"),
    ThreeZerod("30d"),
    Sevend("7d"),
    All("all"),
    None("none");
    public final String value;
    GetAllTasksViewDefinitionShowCompleted(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetAllTasksViewDefinitionShowCompleted forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "1d": return Oned;
            case "30d": return ThreeZerod;
            case "7d": return Sevend;
            case "all": return All;
            case "none": return None;
            default: return null;
        }
    }
}
