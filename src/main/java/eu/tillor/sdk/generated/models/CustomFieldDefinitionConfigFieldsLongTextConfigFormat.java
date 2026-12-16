package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldDefinitionConfigFieldsLongTextConfigFormat implements ValuedEnum {
    Digits("digits"),
    Email("email"),
    Iban("iban"),
    Phone("phone"),
    Postcode("postcode"),
    Url("url");
    public final String value;
    CustomFieldDefinitionConfigFieldsLongTextConfigFormat(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldDefinitionConfigFieldsLongTextConfigFormat forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "digits": return Digits;
            case "email": return Email;
            case "iban": return Iban;
            case "phone": return Phone;
            case "postcode": return Postcode;
            case "url": return Url;
            default: return null;
        }
    }
}
