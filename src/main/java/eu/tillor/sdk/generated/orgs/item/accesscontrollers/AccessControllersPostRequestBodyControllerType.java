package eu.tillor.sdk.generated.orgs.item.accesscontrollers;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessControllersPostRequestBodyControllerType implements ValuedEnum {
    KOOLE_KC80("KOOLE_KC80");
    public final String value;
    AccessControllersPostRequestBodyControllerType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessControllersPostRequestBodyControllerType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "KOOLE_KC80": return KOOLE_KC80;
            default: return null;
        }
    }
}
