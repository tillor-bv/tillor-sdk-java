package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelPrintQueueJobInvoiceType implements ValuedEnum {
    CREDIT_NOTE("CREDIT_NOTE"),
    INVOICE("INVOICE");
    public final String value;
    PrintQueueJobWithRelationsForCancelPrintQueueJobInvoiceType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelPrintQueueJobInvoiceType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CREDIT_NOTE": return CREDIT_NOTE;
            case "INVOICE": return INVOICE;
            default: return null;
        }
    }
}
