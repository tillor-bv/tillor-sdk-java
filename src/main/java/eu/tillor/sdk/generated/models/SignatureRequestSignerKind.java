package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SignatureRequestSignerKind implements ValuedEnum {
    CONTACT("CONTACT"),
    CUSTOMER("CUSTOMER"),
    EXTERNAL("EXTERNAL"),
    USER("USER");
    public final String value;
    SignatureRequestSignerKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SignatureRequestSignerKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONTACT": return CONTACT;
            case "CUSTOMER": return CUSTOMER;
            case "EXTERNAL": return EXTERNAL;
            case "USER": return USER;
            default: return null;
        }
    }
}
