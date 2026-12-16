package eu.tillor.sdk.generated.orgs.item.webhooks.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WebhooksDeleteRequestBodyInclude implements ValuedEnum {
    DeadLetters("deadLetters"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs");
    public final String value;
    WebhooksDeleteRequestBodyInclude(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WebhooksDeleteRequestBodyInclude forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "deadLetters": return DeadLetters;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            default: return null;
        }
    }
}
