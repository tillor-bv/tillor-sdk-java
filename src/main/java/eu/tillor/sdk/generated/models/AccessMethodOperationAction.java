package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodOperationAction implements ValuedEnum {
    CREATE("CREATE"),
    DELETE("DELETE"),
    SYNC("SYNC"),
    SYSTEM("SYSTEM"),
    UPDATE("UPDATE");
    public final String value;
    AccessMethodOperationAction(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodOperationAction forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CREATE": return CREATE;
            case "DELETE": return DELETE;
            case "SYNC": return SYNC;
            case "SYSTEM": return SYSTEM;
            case "UPDATE": return UPDATE;
            default: return null;
        }
    }
}
