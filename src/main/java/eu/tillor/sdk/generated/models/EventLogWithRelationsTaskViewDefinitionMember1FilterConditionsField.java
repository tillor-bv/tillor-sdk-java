package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField implements ValuedEnum {
    Status("status"),
    Priority("priority"),
    Assignee("assignee"),
    Label("label"),
    Customer("customer"),
    View("view"),
    Entity("entity"),
    DueDate("dueDate"),
    CreatedAt("createdAt"),
    Text("text"),
    Parent("parent"),
    Blocked("blocked");
    public final String value;
    EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsTaskViewDefinitionMember1FilterConditionsField forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "status": return Status;
            case "priority": return Priority;
            case "assignee": return Assignee;
            case "label": return Label;
            case "customer": return Customer;
            case "view": return View;
            case "entity": return Entity;
            case "dueDate": return DueDate;
            case "createdAt": return CreatedAt;
            case "text": return Text;
            case "parent": return Parent;
            case "blocked": return Blocked;
            default: return null;
        }
    }
}
