package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.participantprofile;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    EmailReplyTokens("emailReplyTokens"),
    Customer("customer"),
    Contact("contact"),
    Messages("messages"),
    Events("events"),
    AiHandoffs("aiHandoffs"),
    Tags("tags"),
    Tasks("tasks"),
    SendOperations("sendOperations");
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
            case "emailReplyTokens": return EmailReplyTokens;
            case "customer": return Customer;
            case "contact": return Contact;
            case "messages": return Messages;
            case "events": return Events;
            case "aiHandoffs": return AiHandoffs;
            case "tags": return Tags;
            case "tasks": return Tasks;
            case "sendOperations": return SendOperations;
            default: return null;
        }
    }
}
