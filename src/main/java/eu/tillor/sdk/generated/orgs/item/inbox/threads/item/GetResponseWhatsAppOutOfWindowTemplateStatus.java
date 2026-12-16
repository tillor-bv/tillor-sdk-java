package eu.tillor.sdk.generated.orgs.item.inbox.threads.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetResponseWhatsAppOutOfWindowTemplateStatus implements ValuedEnum {
    Approved("approved"),
    Pending("pending"),
    Unavailable("unavailable");
    public final String value;
    GetResponseWhatsAppOutOfWindowTemplateStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetResponseWhatsAppOutOfWindowTemplateStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "approved": return Approved;
            case "pending": return Pending;
            case "unavailable": return Unavailable;
            default: return null;
        }
    }
}
