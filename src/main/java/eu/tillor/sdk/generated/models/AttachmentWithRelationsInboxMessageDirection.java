package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AttachmentWithRelationsInboxMessageDirection implements ValuedEnum {
    INBOUND("INBOUND"),
    OUTBOUND("OUTBOUND");
    public final String value;
    AttachmentWithRelationsInboxMessageDirection(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AttachmentWithRelationsInboxMessageDirection forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "INBOUND": return INBOUND;
            case "OUTBOUND": return OUTBOUND;
            default: return null;
        }
    }
}
