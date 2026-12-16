package eu.tillor.sdk.generated.orgs.item.printer.printpdf;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintPdfPostRequestBodyPaperRotation implements ValuedEnum {
    Landscape("landscape"),
    Portrait("portrait");
    public final String value;
    PrintPdfPostRequestBodyPaperRotation(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintPdfPostRequestBodyPaperRotation forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "landscape": return Landscape;
            case "portrait": return Portrait;
            default: return null;
        }
    }
}
