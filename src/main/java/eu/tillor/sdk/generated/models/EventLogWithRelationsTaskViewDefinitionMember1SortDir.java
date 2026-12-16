package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsTaskViewDefinitionMember1SortDir implements ValuedEnum {
    Asc("asc"),
    Desc("desc");
    public final String value;
    EventLogWithRelationsTaskViewDefinitionMember1SortDir(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsTaskViewDefinitionMember1SortDir forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "asc": return Asc;
            case "desc": return Desc;
            default: return null;
        }
    }
}
