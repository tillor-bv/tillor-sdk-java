package eu.tillor.sdk.generated.orgs.item.signaturerequests;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Title("title"),
    Message("message"),
    Status("status"),
    CustomerId("customerId"),
    SourceDocumentId("sourceDocumentId"),
    SourceKey("sourceKey"),
    SourceSha256("sourceSha256"),
    PageCount("pageCount"),
    SignedDocumentId("signedDocumentId"),
    SignedSha256("signedSha256"),
    StampedSha256("stampedSha256"),
    SealFingerprint("sealFingerprint"),
    TimestampedAt("timestampedAt"),
    TimestampAuthority("timestampAuthority"),
    ExpiresAt("expiresAt"),
    ReminderAfterDays("reminderAfterDays"),
    SentAt("sentAt"),
    CompletedAt("completedAt"),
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
            case "title": return Title;
            case "message": return Message;
            case "status": return Status;
            case "customerId": return CustomerId;
            case "sourceDocumentId": return SourceDocumentId;
            case "sourceKey": return SourceKey;
            case "sourceSha256": return SourceSha256;
            case "pageCount": return PageCount;
            case "signedDocumentId": return SignedDocumentId;
            case "signedSha256": return SignedSha256;
            case "stampedSha256": return StampedSha256;
            case "sealFingerprint": return SealFingerprint;
            case "timestampedAt": return TimestampedAt;
            case "timestampAuthority": return TimestampAuthority;
            case "expiresAt": return ExpiresAt;
            case "reminderAfterDays": return ReminderAfterDays;
            case "sentAt": return SentAt;
            case "completedAt": return CompletedAt;
            case "createdById": return CreatedById;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
