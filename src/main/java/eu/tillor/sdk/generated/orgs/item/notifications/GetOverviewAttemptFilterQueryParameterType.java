package eu.tillor.sdk.generated.orgs.item.notifications;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetOverviewAttemptFilterQueryParameterType implements ValuedEnum {
    BOUNCED("BOUNCED"),
    FAILED("FAILED"),
    PENDING("PENDING"),
    RECENT("RECENT");
    public final String value;
    GetOverviewAttemptFilterQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetOverviewAttemptFilterQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BOUNCED": return BOUNCED;
            case "FAILED": return FAILED;
            case "PENDING": return PENDING;
            case "RECENT": return RECENT;
            default: return null;
        }
    }
}
