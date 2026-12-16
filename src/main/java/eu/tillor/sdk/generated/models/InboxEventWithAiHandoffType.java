package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxEventWithAiHandoffType implements ValuedEnum {
    AI_ASSISTANT_HANDOFF("AI_ASSISTANT_HANDOFF"),
    AI_ASSISTANT_PROFILE_UPDATED("AI_ASSISTANT_PROFILE_UPDATED"),
    CHAT_CLOSED("CHAT_CLOSED"),
    CHAT_OPENED("CHAT_OPENED"),
    NAVIGATION("NAVIGATION"),
    PAGE_LEAVE("PAGE_LEAVE"),
    TAB_HIDDEN("TAB_HIDDEN"),
    UNREAD_FOLLOWUP_EMAIL_SENT("UNREAD_FOLLOWUP_EMAIL_SENT"),
    VISITOR_DETAILS_UPDATED("VISITOR_DETAILS_UPDATED");
    public final String value;
    InboxEventWithAiHandoffType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxEventWithAiHandoffType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AI_ASSISTANT_HANDOFF": return AI_ASSISTANT_HANDOFF;
            case "AI_ASSISTANT_PROFILE_UPDATED": return AI_ASSISTANT_PROFILE_UPDATED;
            case "CHAT_CLOSED": return CHAT_CLOSED;
            case "CHAT_OPENED": return CHAT_OPENED;
            case "NAVIGATION": return NAVIGATION;
            case "PAGE_LEAVE": return PAGE_LEAVE;
            case "TAB_HIDDEN": return TAB_HIDDEN;
            case "UNREAD_FOLLOWUP_EMAIL_SENT": return UNREAD_FOLLOWUP_EMAIL_SENT;
            case "VISITOR_DETAILS_UPDATED": return VISITOR_DETAILS_UPDATED;
            default: return null;
        }
    }
}
