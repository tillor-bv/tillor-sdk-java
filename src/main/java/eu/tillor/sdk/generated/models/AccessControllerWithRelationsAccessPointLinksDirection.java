package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessControllerWithRelationsAccessPointLinksDirection implements ValuedEnum {
    ENTRANCE("ENTRANCE"),
    EXIT("EXIT");
    public final String value;
    AccessControllerWithRelationsAccessPointLinksDirection(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessControllerWithRelationsAccessPointLinksDirection forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ENTRANCE": return ENTRANCE;
            case "EXIT": return EXIT;
            default: return null;
        }
    }
}
