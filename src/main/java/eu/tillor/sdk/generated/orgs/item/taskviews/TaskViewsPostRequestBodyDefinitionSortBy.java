package eu.tillor.sdk.generated.orgs.item.taskviews;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TaskViewsPostRequestBodyDefinitionSortBy implements ValuedEnum {
    MANUAL("MANUAL"),
    DueDate("dueDate"),
    Priority("priority"),
    Status("status"),
    Name("name"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt");
    public final String value;
    TaskViewsPostRequestBodyDefinitionSortBy(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TaskViewsPostRequestBodyDefinitionSortBy forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "MANUAL": return MANUAL;
            case "dueDate": return DueDate;
            case "priority": return Priority;
            case "status": return Status;
            case "name": return Name;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
