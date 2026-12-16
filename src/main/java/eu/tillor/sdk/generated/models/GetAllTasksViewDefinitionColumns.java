package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetAllTasksViewDefinitionColumns implements ValuedEnum {
    Assignees("assignees"),
    DueDate("dueDate"),
    Labels("labels"),
    Links("links"),
    Name("name"),
    Priority("priority"),
    Status("status"),
    Views("views");
    public final String value;
    GetAllTasksViewDefinitionColumns(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetAllTasksViewDefinitionColumns forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "assignees": return Assignees;
            case "dueDate": return DueDate;
            case "labels": return Labels;
            case "links": return Links;
            case "name": return Name;
            case "priority": return Priority;
            case "status": return Status;
            case "views": return Views;
            default: return null;
        }
    }
}
