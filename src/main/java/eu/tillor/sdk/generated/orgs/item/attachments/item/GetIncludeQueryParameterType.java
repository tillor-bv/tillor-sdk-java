package eu.tillor.sdk.generated.orgs.item.attachments.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Comment("comment"),
    Task("task"),
    InboxMessage("inboxMessage"),
    EventLog("eventLog"),
    MeterReading("meterReading"),
    TillieKnowledgeSource("tillieKnowledgeSource"),
    CreatedBy("createdBy");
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
            case "comment": return Comment;
            case "task": return Task;
            case "inboxMessage": return InboxMessage;
            case "eventLog": return EventLog;
            case "meterReading": return MeterReading;
            case "tillieKnowledgeSource": return TillieKnowledgeSource;
            case "createdBy": return CreatedBy;
            default: return null;
        }
    }
}
