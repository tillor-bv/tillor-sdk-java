package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentWithRelationsStatus implements ValuedEnum {
    ACTIVE("ACTIVE"),
    ARCHIVED("ARCHIVED");
    public final String value;
    DocumentWithRelationsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentWithRelationsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACTIVE": return ACTIVE;
            case "ARCHIVED": return ARCHIVED;
            default: return null;
        }
    }
}
