package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsNfcTagDisplayNameType implements ValuedEnum {
    BRACELET("BRACELET"),
    CARD("CARD"),
    KEY_FOB("KEY_FOB"),
    STICKER("STICKER"),
    WALLET("WALLET"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    EventLogWithRelationsNfcTagDisplayNameType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsNfcTagDisplayNameType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BRACELET": return BRACELET;
            case "CARD": return CARD;
            case "KEY_FOB": return KEY_FOB;
            case "STICKER": return STICKER;
            case "WALLET": return WALLET;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
