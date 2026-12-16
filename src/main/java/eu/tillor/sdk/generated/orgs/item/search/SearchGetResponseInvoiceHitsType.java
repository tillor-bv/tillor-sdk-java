package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SearchGetResponseInvoiceHitsType implements ValuedEnum {
    CREDIT_NOTE("CREDIT_NOTE"),
    INVOICE("INVOICE");
    public final String value;
    SearchGetResponseInvoiceHitsType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SearchGetResponseInvoiceHitsType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CREDIT_NOTE": return CREDIT_NOTE;
            case "INVOICE": return INVOICE;
            default: return null;
        }
    }
}
