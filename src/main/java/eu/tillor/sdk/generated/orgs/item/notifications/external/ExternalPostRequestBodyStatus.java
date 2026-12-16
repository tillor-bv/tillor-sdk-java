package eu.tillor.sdk.generated.orgs.item.notifications.external;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ExternalPostRequestBodyStatus implements ValuedEnum {
    SENT("SENT"),
    FAILED("FAILED"),
    BOUNCED("BOUNCED"),
    COMPLAINED("COMPLAINED");
    public final String value;
    ExternalPostRequestBodyStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ExternalPostRequestBodyStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
