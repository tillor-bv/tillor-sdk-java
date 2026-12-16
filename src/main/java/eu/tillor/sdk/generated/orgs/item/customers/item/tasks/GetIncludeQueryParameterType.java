package eu.tillor.sdk.generated.orgs.item.customers.item.tasks;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Actions("actions"),
    ChosenAction("chosenAction"),
    ActionChosenBy("actionChosenBy"),
    CreatedBy("createdBy"),
    Customers("customers"),
    Comment("comment"),
    InboxThreads("inboxThreads"),
    Terrains("terrains"),
    Invoices("invoices"),
    Reservations("reservations"),
    Meters("meters"),
    VoipCalls("voipCalls"),
    BankAccountTransactions("bankAccountTransactions"),
    Products("products"),
    Parent("parent"),
    Subtasks("subtasks"),
    BlockedBy("blockedBy"),
    Blocking("blocking"),
    Assignees("assignees"),
    AssigneeGroups("assigneeGroups"),
    AssigneeOrders("assigneeOrders"),
    ViewMemberships("viewMemberships"),
    Labels("labels"),
    Comments("comments"),
    ThreadComments("threadComments"),
    Attachments("attachments"),
    TimeEntries("timeEntries"),
    TimeTrackers("timeTrackers"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    PrintQueueJobs("printQueueJobs");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "actions": return Actions;
            case "chosenAction": return ChosenAction;
            case "actionChosenBy": return ActionChosenBy;
            case "createdBy": return CreatedBy;
            case "customers": return Customers;
            case "comment": return Comment;
            case "inboxThreads": return InboxThreads;
            case "terrains": return Terrains;
            case "invoices": return Invoices;
            case "reservations": return Reservations;
            case "meters": return Meters;
            case "voipCalls": return VoipCalls;
            case "bankAccountTransactions": return BankAccountTransactions;
            case "products": return Products;
            case "parent": return Parent;
            case "subtasks": return Subtasks;
            case "blockedBy": return BlockedBy;
            case "blocking": return Blocking;
            case "assignees": return Assignees;
            case "assigneeGroups": return AssigneeGroups;
            case "assigneeOrders": return AssigneeOrders;
            case "viewMemberships": return ViewMemberships;
            case "labels": return Labels;
            case "comments": return Comments;
            case "threadComments": return ThreadComments;
            case "attachments": return Attachments;
            case "timeEntries": return TimeEntries;
            case "timeTrackers": return TimeTrackers;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "printQueueJobs": return PrintQueueJobs;
            default: return null;
        }
    }
}
