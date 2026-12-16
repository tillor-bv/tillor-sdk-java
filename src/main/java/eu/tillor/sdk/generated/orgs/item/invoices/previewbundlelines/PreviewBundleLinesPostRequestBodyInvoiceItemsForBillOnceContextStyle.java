package eu.tillor.sdk.generated.orgs.item.invoices.previewbundlelines;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle implements ValuedEnum {
    DEFAULT("DEFAULT"),
    INFO("INFO");
    public final String value;
    PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextStyle forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DEFAULT": return DEFAULT;
            case "INFO": return INFO;
            default: return null;
        }
    }
}
