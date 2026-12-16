package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FilterConditionsField implements ValuedEnum {
    Assignee("assignee"),
    Blocked("blocked"),
    CreatedAt("createdAt"),
    Customer("customer"),
    DueDate("dueDate"),
    Entity("entity"),
    Label("label"),
    Parent("parent"),
    Priority("priority"),
    Status("status"),
    Text("text"),
    View("view");
    public final String value;
    FilterConditionsField(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FilterConditionsField forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "assignee": return Assignee;
            case "blocked": return Blocked;
            case "createdAt": return CreatedAt;
            case "customer": return Customer;
            case "dueDate": return DueDate;
            case "entity": return Entity;
            case "label": return Label;
            case "parent": return Parent;
            case "priority": return Priority;
            case "status": return Status;
            case "text": return Text;
            case "view": return View;
            default: return null;
        }
    }
}
