package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SignatureFieldKind implements ValuedEnum {
    CHECKBOX("CHECKBOX"),
    DATE("DATE"),
    DATE_SIGNED("DATE_SIGNED"),
    INITIALS("INITIALS"),
    NAME("NAME"),
    SIGNATURE("SIGNATURE"),
    TEXT("TEXT"),
    TEXTAREA("TEXTAREA");
    public final String value;
    SignatureFieldKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SignatureFieldKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CHECKBOX": return CHECKBOX;
            case "DATE": return DATE;
            case "DATE_SIGNED": return DATE_SIGNED;
            case "INITIALS": return INITIALS;
            case "NAME": return NAME;
            case "SIGNATURE": return SIGNATURE;
            case "TEXT": return TEXT;
            case "TEXTAREA": return TEXTAREA;
            default: return null;
        }
    }
}
