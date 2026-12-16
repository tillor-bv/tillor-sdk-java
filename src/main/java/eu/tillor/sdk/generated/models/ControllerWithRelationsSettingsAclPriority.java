package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllerWithRelationsSettingsAclPriority implements ValuedEnum {
    API_FIRST("API_FIRST"),
    LOCAL_FIRST("LOCAL_FIRST");
    public final String value;
    ControllerWithRelationsSettingsAclPriority(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllerWithRelationsSettingsAclPriority forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "API_FIRST": return API_FIRST;
            case "LOCAL_FIRST": return LOCAL_FIRST;
            default: return null;
        }
    }
}
