package eu.tillor.sdk.generated.orgs.item.automations.item.versions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WithVersionGetResponseDefinitionNotesKind implements ValuedEnum {
    Container("container"),
    Note("note");
    public final String value;
    WithVersionGetResponseDefinitionNotesKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WithVersionGetResponseDefinitionNotesKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "container": return Container;
            case "note": return Note;
            default: return null;
        }
    }
}
