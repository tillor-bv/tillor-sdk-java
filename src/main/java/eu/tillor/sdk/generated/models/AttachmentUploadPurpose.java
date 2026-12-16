package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AttachmentUploadPurpose implements ValuedEnum {
    Comment("comment"),
    Task("task"),
    Inbox("inbox"),
    MeterReading("meterReading"),
    CustomField("customField");
    public final String value;
    AttachmentUploadPurpose(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AttachmentUploadPurpose forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "comment": return Comment;
            case "task": return Task;
            case "inbox": return Inbox;
            case "meterReading": return MeterReading;
            case "customField": return CustomField;
            default: return null;
        }
    }
}
