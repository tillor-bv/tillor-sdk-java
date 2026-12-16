package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetAllTasksViewDefinitionSortBy implements ValuedEnum {
    MANUAL("MANUAL"),
    CreatedAt("createdAt"),
    DueDate("dueDate"),
    Name("name"),
    Priority("priority"),
    Status("status"),
    UpdatedAt("updatedAt");
    public final String value;
    GetAllTasksViewDefinitionSortBy(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetAllTasksViewDefinitionSortBy forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "MANUAL": return MANUAL;
            case "createdAt": return CreatedAt;
            case "dueDate": return DueDate;
            case "name": return Name;
            case "priority": return Priority;
            case "status": return Status;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
