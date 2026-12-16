package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxThreadWithRelationsWhatsAppOutOfWindowTemplateStatus implements ValuedEnum {
    Approved("approved"),
    Pending("pending"),
    Unavailable("unavailable");
    public final String value;
    InboxThreadWithRelationsWhatsAppOutOfWindowTemplateStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxThreadWithRelationsWhatsAppOutOfWindowTemplateStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "approved": return Approved;
            case "pending": return Pending;
            case "unavailable": return Unavailable;
            default: return null;
        }
    }
}
