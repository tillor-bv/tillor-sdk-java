package eu.tillor.sdk.generated.orgs.item.invoices.item.printpdf;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintPdfPostRequestBodyPrinter implements ValuedEnum {
    A4("a4"),
    Pos("pos");
    public final String value;
    PrintPdfPostRequestBodyPrinter(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintPdfPostRequestBodyPrinter forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "a4": return A4;
            case "pos": return Pos;
            default: return null;
        }
    }
}
