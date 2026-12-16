package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcPosTopUpStateMethod implements ValuedEnum {
    CASH("CASH"),
    TERMINAL("TERMINAL");
    public final String value;
    NfcPosTopUpStateMethod(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcPosTopUpStateMethod forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CASH": return CASH;
            case "TERMINAL": return TERMINAL;
            default: return null;
        }
    }
}
