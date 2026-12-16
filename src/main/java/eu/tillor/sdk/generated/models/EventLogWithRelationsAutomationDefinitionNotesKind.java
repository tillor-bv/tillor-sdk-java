package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsAutomationDefinitionNotesKind implements ValuedEnum {
    Note("note"),
    Container("container");
    public final String value;
    EventLogWithRelationsAutomationDefinitionNotesKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsAutomationDefinitionNotesKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "note": return Note;
            case "container": return Container;
            default: return null;
        }
    }
}
