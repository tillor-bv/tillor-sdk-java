package eu.tillor.sdk.generated.orgs.item.printer.printpdf;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintPdfPostRequestBodyColorMode implements ValuedEnum {
    Color("color"),
    Grayscale("grayscale"),
    Monochrome("monochrome");
    public final String value;
    PrintPdfPostRequestBodyColorMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintPdfPostRequestBodyColorMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "color": return Color;
            case "grayscale": return Grayscale;
            case "monochrome": return Monochrome;
            default: return null;
        }
    }
}
