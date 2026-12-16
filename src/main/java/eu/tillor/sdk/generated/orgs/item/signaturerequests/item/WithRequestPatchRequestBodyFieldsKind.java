package eu.tillor.sdk.generated.orgs.item.signaturerequests.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WithRequestPatchRequestBodyFieldsKind implements ValuedEnum {
    SIGNATURE("SIGNATURE"),
    INITIALS("INITIALS"),
    NAME("NAME"),
    DATE_SIGNED("DATE_SIGNED"),
    TEXT("TEXT"),
    TEXTAREA("TEXTAREA"),
    CHECKBOX("CHECKBOX"),
    DATE("DATE");
    public final String value;
    WithRequestPatchRequestBodyFieldsKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WithRequestPatchRequestBodyFieldsKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "SIGNATURE": return SIGNATURE;
            case "INITIALS": return INITIALS;
            case "NAME": return NAME;
            case "DATE_SIGNED": return DATE_SIGNED;
            case "TEXT": return TEXT;
            case "TEXTAREA": return TEXTAREA;
            case "CHECKBOX": return CHECKBOX;
            case "DATE": return DATE;
            default: return null;
        }
    }
}
