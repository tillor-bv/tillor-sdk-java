package eu.tillor.sdk.generated.orgs.item.attachments;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Size("size"),
    MimeType("mimeType"),
    StorageType("storageType"),
    S3Folder("s3Folder"),
    S3Key("s3Key"),
    PreviewS3Key("previewS3Key"),
    CommentId("commentId"),
    TaskId("taskId"),
    InboxMessageId("inboxMessageId"),
    EventLogId("eventLogId"),
    MeterReadingId("meterReadingId"),
    TillieKnowledgeSourceId("tillieKnowledgeSourceId"),
    CustomFieldEntity("customFieldEntity"),
    CustomFieldPath("customFieldPath"),
    CreatedById("createdById"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt");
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
            case "size": return Size;
            case "mimeType": return MimeType;
            case "storageType": return StorageType;
            case "s3Folder": return S3Folder;
            case "s3Key": return S3Key;
            case "previewS3Key": return PreviewS3Key;
            case "commentId": return CommentId;
            case "taskId": return TaskId;
            case "inboxMessageId": return InboxMessageId;
            case "eventLogId": return EventLogId;
            case "meterReadingId": return MeterReadingId;
            case "tillieKnowledgeSourceId": return TillieKnowledgeSourceId;
            case "customFieldEntity": return CustomFieldEntity;
            case "customFieldPath": return CustomFieldPath;
            case "createdById": return CreatedById;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
