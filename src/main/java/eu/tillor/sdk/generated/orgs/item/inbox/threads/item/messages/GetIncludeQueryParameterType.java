package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.messages;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Thread("thread"),
    SentByUser("sentByUser"),
    ReplyToMessage("replyToMessage"),
    Replies("replies"),
    Attachments("attachments"),
    AiSources("aiSources");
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
            case "thread": return Thread;
            case "sentByUser": return SentByUser;
            case "replyToMessage": return ReplyToMessage;
            case "replies": return Replies;
            case "attachments": return Attachments;
            case "aiSources": return AiSources;
            default: return null;
        }
    }
}
