package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsCustomFieldDefinitionType implements ValuedEnum {
    BOOLEAN("BOOLEAN"),
    CURRENCY("CURRENCY"),
    DATE("DATE"),
    FILE("FILE"),
    GROUP("GROUP"),
    JSON("JSON"),
    LIST("LIST"),
    LONG_TEXT("LONG_TEXT"),
    MULTI_SELECT("MULTI_SELECT"),
    NUMBER("NUMBER"),
    REFERENCE("REFERENCE"),
    SELECT("SELECT"),
    TEXT("TEXT");
    public final String value;
    EventLogWithRelationsCustomFieldDefinitionType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsCustomFieldDefinitionType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BOOLEAN": return BOOLEAN;
            case "CURRENCY": return CURRENCY;
            case "DATE": return DATE;
            case "FILE": return FILE;
            case "GROUP": return GROUP;
            case "JSON": return JSON;
            case "LIST": return LIST;
            case "LONG_TEXT": return LONG_TEXT;
            case "MULTI_SELECT": return MULTI_SELECT;
            case "NUMBER": return NUMBER;
            case "REFERENCE": return REFERENCE;
            case "SELECT": return SELECT;
            case "TEXT": return TEXT;
            default: return null;
        }
    }
}
