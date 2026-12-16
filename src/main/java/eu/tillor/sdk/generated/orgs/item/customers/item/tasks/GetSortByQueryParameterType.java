package eu.tillor.sdk.generated.orgs.item.customers.item.tasks;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Description("description"),
    Status("status"),
    Priority("priority"),
    SortOrder("sortOrder"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    CompletedAt("completedAt"),
    DueDate("dueDate"),
    RemindAt("remindAt"),
    ReminderSentAt("reminderSentAt"),
    RemindByEmail("remindByEmail"),
    RemindByPush("remindByPush"),
    RemindRrule("remindRrule"),
    DeadlineNotifiedAt("deadlineNotifiedAt"),
    CommentId("commentId"),
    ParentId("parentId"),
    Metadata("metadata"),
    CustomFields("customFields"),
    ChosenActionId("chosenActionId"),
    ActionChosenAt("actionChosenAt"),
    ActionChosenById("actionChosenById"),
    ActionNote("actionNote"),
    CompletionLocked("completionLocked"),
    CreatedById("createdById");
    public final String value;
    GetSortByQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetSortByQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "id": return Id;
            case "name": return Name;
            case "description": return Description;
            case "status": return Status;
            case "priority": return Priority;
            case "sortOrder": return SortOrder;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "completedAt": return CompletedAt;
            case "dueDate": return DueDate;
            case "remindAt": return RemindAt;
            case "reminderSentAt": return ReminderSentAt;
            case "remindByEmail": return RemindByEmail;
            case "remindByPush": return RemindByPush;
            case "remindRrule": return RemindRrule;
            case "deadlineNotifiedAt": return DeadlineNotifiedAt;
            case "commentId": return CommentId;
            case "parentId": return ParentId;
            case "metadata": return Metadata;
            case "customFields": return CustomFields;
            case "chosenActionId": return ChosenActionId;
            case "actionChosenAt": return ActionChosenAt;
            case "actionChosenById": return ActionChosenById;
            case "actionNote": return ActionNote;
            case "completionLocked": return CompletionLocked;
            case "createdById": return CreatedById;
            default: return null;
        }
    }
}
