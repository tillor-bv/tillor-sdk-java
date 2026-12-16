package eu.tillor.sdk.generated.orgs.item.automations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AutomationsPostRequestBodyDefinitionNotesKind implements ValuedEnum {
    Note("note"),
    Container("container");
    public final String value;
    AutomationsPostRequestBodyDefinitionNotesKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AutomationsPostRequestBodyDefinitionNotesKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "note": return Note;
            case "container": return Container;
            default: return null;
        }
    }
}
