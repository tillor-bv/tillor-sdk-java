package eu.tillor.sdk.generated.orgs.item.misc.display.current;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CurrentGetResponseDisplayKind implements ValuedEnum {
    Image("image"),
    Pdf("pdf"),
    Sign("sign");
    public final String value;
    CurrentGetResponseDisplayKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CurrentGetResponseDisplayKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "image": return Image;
            case "pdf": return Pdf;
            case "sign": return Sign;
            default: return null;
        }
    }
}
