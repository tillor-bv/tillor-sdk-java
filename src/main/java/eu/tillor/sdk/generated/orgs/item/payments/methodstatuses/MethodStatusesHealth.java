package eu.tillor.sdk.generated.orgs.item.payments.methodstatuses;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MethodStatusesHealth implements ValuedEnum {
    Degraded("degraded"),
    Major_outage("major_outage"),
    Partial_outage("partial_outage"),
    Under_maintenance("under_maintenance");
    public final String value;
    MethodStatusesHealth(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MethodStatusesHealth forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "degraded": return Degraded;
            case "major_outage": return Major_outage;
            case "partial_outage": return Partial_outage;
            case "under_maintenance": return Under_maintenance;
            default: return null;
        }
    }
}
