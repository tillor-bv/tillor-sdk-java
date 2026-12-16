package eu.tillor.sdk.generated.orgs.item.printqueue.pause;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PausePostRequestBodyDuration implements ValuedEnum {
    OneFivem("15m"),
    Oneh("1h"),
    Fourh("4h"),
    Sixh("6h"),
    Oned("1d"),
    Indefinite("indefinite"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    PausePostRequestBodyDuration(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PausePostRequestBodyDuration forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "15m": return OneFivem;
            case "1h": return Oneh;
            case "4h": return Fourh;
            case "6h": return Sixh;
            case "1d": return Oned;
            case "indefinite": return Indefinite;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
