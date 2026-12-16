package eu.tillor.sdk.generated.orgs.item.notifications.external.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ExternalPatchRequestBodyStatus implements ValuedEnum {
    SENT("SENT"),
    FAILED("FAILED"),
    BOUNCED("BOUNCED"),
    COMPLAINED("COMPLAINED");
    public final String value;
    ExternalPatchRequestBodyStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ExternalPatchRequestBodyStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "SENT": return SENT;
            case "FAILED": return FAILED;
            case "BOUNCED": return BOUNCED;
            case "COMPLAINED": return COMPLAINED;
            default: return null;
        }
    }
}
