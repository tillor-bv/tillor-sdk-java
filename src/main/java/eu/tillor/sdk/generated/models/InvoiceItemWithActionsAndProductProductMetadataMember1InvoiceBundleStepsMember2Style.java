package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InvoiceItemWithActionsAndProductProductMetadataMember1InvoiceBundleStepsMember2Style implements ValuedEnum {
    DEFAULT("DEFAULT"),
    INFO("INFO");
    public final String value;
    InvoiceItemWithActionsAndProductProductMetadataMember1InvoiceBundleStepsMember2Style(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InvoiceItemWithActionsAndProductProductMetadataMember1InvoiceBundleStepsMember2Style forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DEFAULT": return DEFAULT;
            case "INFO": return INFO;
            default: return null;
        }
    }
}
