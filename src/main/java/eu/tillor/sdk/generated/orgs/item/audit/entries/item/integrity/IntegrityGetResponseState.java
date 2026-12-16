package eu.tillor.sdk.generated.orgs.item.audit.entries.item.integrity;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum IntegrityGetResponseState implements ValuedEnum {
    Broken("broken"),
    History("history"),
    NotSealed("notSealed"),
    Pending("pending"),
    Sealed("sealed"),
    SealedLate("sealedLate");
    public final String value;
    IntegrityGetResponseState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static IntegrityGetResponseState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "broken": return Broken;
            case "history": return History;
            case "notSealed": return NotSealed;
            case "pending": return Pending;
            case "sealed": return Sealed;
            case "sealedLate": return SealedLate;
            default: return null;
        }
    }
}
