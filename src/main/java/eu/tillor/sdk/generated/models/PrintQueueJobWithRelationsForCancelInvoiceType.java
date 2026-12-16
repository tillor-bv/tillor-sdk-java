package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelInvoiceType implements ValuedEnum {
    CREDIT_NOTE("CREDIT_NOTE"),
    INVOICE("INVOICE");
    public final String value;
    PrintQueueJobWithRelationsForCancelInvoiceType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelInvoiceType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CREDIT_NOTE": return CREDIT_NOTE;
            case "INVOICE": return INVOICE;
            default: return null;
        }
    }
}
