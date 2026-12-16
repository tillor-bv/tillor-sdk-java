package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomerLedgerOpeningBalanceSource implements ValuedEnum {
    IMPORT("IMPORT"),
    MANUAL("MANUAL");
    public final String value;
    CustomerLedgerOpeningBalanceSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomerLedgerOpeningBalanceSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "IMPORT": return IMPORT;
            case "MANUAL": return MANUAL;
            default: return null;
        }
    }
}
