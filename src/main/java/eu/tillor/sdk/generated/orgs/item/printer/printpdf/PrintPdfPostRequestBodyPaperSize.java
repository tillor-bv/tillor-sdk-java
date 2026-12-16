package eu.tillor.sdk.generated.orgs.item.printer.printpdf;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintPdfPostRequestBodyPaperSize implements ValuedEnum {
    A4("a4"),
    A3("a3"),
    Sra3("sra3");
    public final String value;
    PrintPdfPostRequestBodyPaperSize(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintPdfPostRequestBodyPaperSize forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "a4": return A4;
            case "a3": return A3;
            case "sra3": return Sra3;
            default: return null;
        }
    }
}
