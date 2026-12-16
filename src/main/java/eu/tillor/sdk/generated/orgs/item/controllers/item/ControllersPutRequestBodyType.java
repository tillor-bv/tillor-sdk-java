package eu.tillor.sdk.generated.orgs.item.controllers.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllersPutRequestBodyType implements ValuedEnum {
    ACCESS("ACCESS"),
    SHOWER("SHOWER"),
    CHARGE_POINT("CHARGE_POINT"),
    MACHINE("MACHINE");
    public final String value;
    ControllersPutRequestBodyType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllersPutRequestBodyType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACCESS": return ACCESS;
            case "SHOWER": return SHOWER;
            case "CHARGE_POINT": return CHARGE_POINT;
            case "MACHINE": return MACHINE;
            default: return null;
        }
    }
}
