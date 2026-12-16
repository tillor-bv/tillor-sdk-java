package eu.tillor.sdk.generated.orgs.item.comments.tree;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    ResolvedBy("resolvedBy"),
    Customer("customer"),
    Invoice("invoice"),
    Reservation("reservation"),
    Payment("payment"),
    Terrain("terrain"),
    Meter("meter"),
    PaymentReport("paymentReport"),
    Task("task"),
    CreatedBy("createdBy"),
    Parent("parent"),
    Replies("replies"),
    MentionedUsers("mentionedUsers"),
    Attachments("attachments"),
    Tasks("tasks"),
    EmailReplyTokens("emailReplyTokens"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs");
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
            case "resolvedBy": return ResolvedBy;
            case "customer": return Customer;
            case "invoice": return Invoice;
            case "reservation": return Reservation;
            case "payment": return Payment;
            case "terrain": return Terrain;
            case "meter": return Meter;
            case "paymentReport": return PaymentReport;
            case "task": return Task;
            case "createdBy": return CreatedBy;
            case "parent": return Parent;
            case "replies": return Replies;
            case "mentionedUsers": return MentionedUsers;
            case "attachments": return Attachments;
            case "tasks": return Tasks;
            case "emailReplyTokens": return EmailReplyTokens;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            default: return null;
        }
    }
}
