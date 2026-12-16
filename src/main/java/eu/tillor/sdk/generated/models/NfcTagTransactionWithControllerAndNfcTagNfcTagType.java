package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionWithControllerAndNfcTagNfcTagType implements ValuedEnum {
    BRACELET("BRACELET"),
    CARD("CARD"),
    KEY_FOB("KEY_FOB"),
    STICKER("STICKER"),
    WALLET("WALLET");
    public final String value;
    NfcTagTransactionWithControllerAndNfcTagNfcTagType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTagTransactionWithControllerAndNfcTagNfcTagType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BRACELET": return BRACELET;
            case "CARD": return CARD;
            case "KEY_FOB": return KEY_FOB;
            case "STICKER": return STICKER;
            case "WALLET": return WALLET;
            default: return null;
        }
    }
}
