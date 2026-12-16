package eu.tillor.sdk.generated.orgs.item.inbox;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Channel("channel"),
    Status("status"),
    ParticipantExternalId("participantExternalId"),
    ParticipantPhone("participantPhone"),
    ParticipantEmail("participantEmail"),
    ParticipantDisplayName("participantDisplayName"),
    ParticipantCustomFields("participantCustomFields"),
    ParticipantAvatarS3Folder("participantAvatarS3Folder"),
    ParticipantAvatarS3Key("participantAvatarS3Key"),
    ParticipantUserAgent("participantUserAgent"),
    ParticipantIpAddress("participantIpAddress"),
    ParticipantLocale("participantLocale"),
    ParticipantTracingData("participantTracingData"),
    ParticipantLastSeenAt("participantLastSeenAt"),
    ParticipantCurrentPageUrl("participantCurrentPageUrl"),
    ExternalThreadId("externalThreadId"),
    CustomerId("customerId"),
    ContactId("contactId"),
    LastMessageAt("lastMessageAt"),
    LastMessageDirection("lastMessageDirection"),
    LastMessagePreview("lastMessagePreview"),
    HasUnread("hasUnread"),
    StaffTypingExpiresAt("staffTypingExpiresAt"),
    ParticipantTypingExpiresAt("participantTypingExpiresAt"),
    ParticipantUnreadFollowupEmailSentAt("participantUnreadFollowupEmailSentAt"),
    PinnedAt("pinnedAt"),
    AiAssistantMode("aiAssistantMode"),
    AiAssistantPausedUntil("aiAssistantPausedUntil"),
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
            case "channel": return Channel;
            case "status": return Status;
            case "participantExternalId": return ParticipantExternalId;
            case "participantPhone": return ParticipantPhone;
            case "participantEmail": return ParticipantEmail;
            case "participantDisplayName": return ParticipantDisplayName;
            case "participantCustomFields": return ParticipantCustomFields;
            case "participantAvatarS3Folder": return ParticipantAvatarS3Folder;
            case "participantAvatarS3Key": return ParticipantAvatarS3Key;
            case "participantUserAgent": return ParticipantUserAgent;
            case "participantIpAddress": return ParticipantIpAddress;
            case "participantLocale": return ParticipantLocale;
            case "participantTracingData": return ParticipantTracingData;
            case "participantLastSeenAt": return ParticipantLastSeenAt;
            case "participantCurrentPageUrl": return ParticipantCurrentPageUrl;
            case "externalThreadId": return ExternalThreadId;
            case "customerId": return CustomerId;
            case "contactId": return ContactId;
            case "lastMessageAt": return LastMessageAt;
            case "lastMessageDirection": return LastMessageDirection;
            case "lastMessagePreview": return LastMessagePreview;
            case "hasUnread": return HasUnread;
            case "staffTypingExpiresAt": return StaffTypingExpiresAt;
            case "participantTypingExpiresAt": return ParticipantTypingExpiresAt;
            case "participantUnreadFollowupEmailSentAt": return ParticipantUnreadFollowupEmailSentAt;
            case "pinnedAt": return PinnedAt;
            case "aiAssistantMode": return AiAssistantMode;
            case "aiAssistantPausedUntil": return AiAssistantPausedUntil;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
