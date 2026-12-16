package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat implements ValuedEnum {
    Email("email"),
    Phone("phone"),
    Url("url"),
    Iban("iban"),
    Postcode("postcode"),
    Digits("digits");
    public final String value;
    DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPatchRequestBodyDefinitionMember1ConfigFormat forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "email": return Email;
            case "phone": return Phone;
            case "url": return Url;
            case "iban": return Iban;
            case "postcode": return Postcode;
            case "digits": return Digits;
            default: return null;
        }
    }
}
