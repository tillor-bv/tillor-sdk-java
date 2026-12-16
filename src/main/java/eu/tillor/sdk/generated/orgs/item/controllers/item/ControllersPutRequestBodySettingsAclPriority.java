package eu.tillor.sdk.generated.orgs.item.controllers.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllersPutRequestBodySettingsAclPriority implements ValuedEnum {
    LOCAL_FIRST("LOCAL_FIRST"),
    API_FIRST("API_FIRST");
    public final String value;
    ControllersPutRequestBodySettingsAclPriority(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllersPutRequestBodySettingsAclPriority forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "LOCAL_FIRST": return LOCAL_FIRST;
            case "API_FIRST": return API_FIRST;
            default: return null;
        }
    }
}
