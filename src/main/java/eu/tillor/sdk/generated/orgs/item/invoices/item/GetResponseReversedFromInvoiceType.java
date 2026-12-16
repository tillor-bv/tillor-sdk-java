package eu.tillor.sdk.generated.orgs.item.invoices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetResponseReversedFromInvoiceType implements ValuedEnum {
    CREDIT_NOTE("CREDIT_NOTE"),
    INVOICE("INVOICE");
    public final String value;
    GetResponseReversedFromInvoiceType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetResponseReversedFromInvoiceType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CREDIT_NOTE": return CREDIT_NOTE;
            case "INVOICE": return INVOICE;
            default: return null;
        }
    }
}
