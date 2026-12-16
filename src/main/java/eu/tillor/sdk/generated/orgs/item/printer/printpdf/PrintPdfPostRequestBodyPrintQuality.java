package eu.tillor.sdk.generated.orgs.item.printer.printpdf;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintPdfPostRequestBodyPrintQuality implements ValuedEnum {
    Fastest("fastest"),
    Fast("fast"),
    Draft("draft"),
    Normal("normal"),
    High("high");
    public final String value;
    PrintPdfPostRequestBodyPrintQuality(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintPdfPostRequestBodyPrintQuality forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "fastest": return Fastest;
            case "fast": return Fast;
            case "draft": return Draft;
            case "normal": return Normal;
            case "high": return High;
            default: return null;
        }
    }
}
