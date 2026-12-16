package eu.tillor.sdk.generated.orgs.item.accesscontrollers;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessControllersPostRequestBodyAccessPointLinksDirection implements ValuedEnum {
    ENTRANCE("ENTRANCE"),
    EXIT("EXIT");
    public final String value;
    AccessControllersPostRequestBodyAccessPointLinksDirection(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessControllersPostRequestBodyAccessPointLinksDirection forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ENTRANCE": return ENTRANCE;
            case "EXIT": return EXIT;
            default: return null;
        }
    }
}
