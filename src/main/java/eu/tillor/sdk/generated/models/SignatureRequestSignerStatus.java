package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SignatureRequestSignerStatus implements ValuedEnum {
    DECLINED("DECLINED"),
    NOTIFIED("NOTIFIED"),
    SIGNED("SIGNED"),
    WAITING("WAITING");
    public final String value;
    SignatureRequestSignerStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SignatureRequestSignerStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DECLINED": return DECLINED;
            case "NOTIFIED": return NOTIFIED;
            case "SIGNED": return SIGNED;
            case "WAITING": return WAITING;
            default: return null;
        }
    }
}
