package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GroupsGetResponseViewDefinitionMember1Columns implements ValuedEnum {
    Name("name"),
    Status("status"),
    Priority("priority"),
    DueDate("dueDate"),
    Views("views"),
    Assignees("assignees"),
    Links("links"),
    Labels("labels");
    public final String value;
    GroupsGetResponseViewDefinitionMember1Columns(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GroupsGetResponseViewDefinitionMember1Columns forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "name": return Name;
            case "status": return Status;
            case "priority": return Priority;
            case "dueDate": return DueDate;
            case "views": return Views;
            case "assignees": return Assignees;
            case "links": return Links;
            case "labels": return Labels;
            default: return null;
        }
    }
}
