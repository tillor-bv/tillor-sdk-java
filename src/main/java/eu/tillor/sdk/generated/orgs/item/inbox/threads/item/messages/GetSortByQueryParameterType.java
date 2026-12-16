package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.messages;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    ThreadId("threadId"),
    Direction("direction"),
    Body("body"),
    ExternalMessageId("externalMessageId"),
    ReplyToMessageId("replyToMessageId"),
    Reactions("reactions"),
    SentByUserId("sentByUserId"),
    OutboundSenderType("outboundSenderType"),
    SentAt("sentAt"),
    DeliveredAt("deliveredAt"),
    ReadAt("readAt"),
    FailedAt("failedAt"),
    DeliveryErrorMessage("deliveryErrorMessage"),
    EditedAt("editedAt"),
    DeletedAt("deletedAt"),
    Metadata("metadata"),
    CreatedAt("createdAt");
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
            case "threadId": return ThreadId;
            case "direction": return Direction;
            case "body": return Body;
            case "externalMessageId": return ExternalMessageId;
            case "replyToMessageId": return ReplyToMessageId;
            case "reactions": return Reactions;
            case "sentByUserId": return SentByUserId;
            case "outboundSenderType": return OutboundSenderType;
            case "sentAt": return SentAt;
            case "deliveredAt": return DeliveredAt;
            case "readAt": return ReadAt;
            case "failedAt": return FailedAt;
            case "deliveryErrorMessage": return DeliveryErrorMessage;
            case "editedAt": return EditedAt;
            case "deletedAt": return DeletedAt;
            case "metadata": return Metadata;
            case "createdAt": return CreatedAt;
            default: return null;
        }
    }
}
