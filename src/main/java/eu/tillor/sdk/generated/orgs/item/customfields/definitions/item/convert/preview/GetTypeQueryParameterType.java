package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item.convert.preview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetTypeQueryParameterType implements ValuedEnum {
    TEXT("TEXT"),
    LONG_TEXT("LONG_TEXT"),
    NUMBER("NUMBER"),
    CURRENCY("CURRENCY"),
    BOOLEAN("BOOLEAN"),
    DATE("DATE"),
    SELECT("SELECT"),
    MULTI_SELECT("MULTI_SELECT"),
    REFERENCE("REFERENCE"),
    GROUP("GROUP"),
    LIST("LIST"),
    FILE("FILE"),
    JSON("JSON");
    public final String value;
    GetTypeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetTypeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "TEXT": return TEXT;
            case "LONG_TEXT": return LONG_TEXT;
            case "NUMBER": return NUMBER;
            case "CURRENCY": return CURRENCY;
            case "BOOLEAN": return BOOLEAN;
            case "DATE": return DATE;
            case "SELECT": return SELECT;
            case "MULTI_SELECT": return MULTI_SELECT;
            case "REFERENCE": return REFERENCE;
            case "GROUP": return GROUP;
            case "LIST": return LIST;
            case "FILE": return FILE;
            case "JSON": return JSON;
            default: return null;
        }
    }
}
