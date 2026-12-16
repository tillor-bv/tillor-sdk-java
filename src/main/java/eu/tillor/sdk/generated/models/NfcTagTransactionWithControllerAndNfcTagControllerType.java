package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionWithControllerAndNfcTagControllerType implements ValuedEnum {
    ACCESS("ACCESS"),
    CHARGE_POINT("CHARGE_POINT"),
    MACHINE("MACHINE"),
    SHOWER("SHOWER");
    public final String value;
    NfcTagTransactionWithControllerAndNfcTagControllerType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTagTransactionWithControllerAndNfcTagControllerType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACCESS": return ACCESS;
            case "CHARGE_POINT": return CHARGE_POINT;
            case "MACHINE": return MACHINE;
            case "SHOWER": return SHOWER;
            default: return null;
        }
    }
}
