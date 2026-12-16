package eu.tillor.sdk.generated.orgs.item.controllerstarts;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllerStartsGetResponseItemsStatus implements ValuedEnum {
    FAILED("FAILED"),
    REFUSED("REFUSED"),
    STARTED("STARTED"),
    UNPAID("UNPAID"),
    WAITING("WAITING");
    public final String value;
    ControllerStartsGetResponseItemsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllerStartsGetResponseItemsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "FAILED": return FAILED;
            case "REFUSED": return REFUSED;
            case "STARTED": return STARTED;
            case "UNPAID": return UNPAID;
            case "WAITING": return WAITING;
            default: return null;
        }
    }
}
