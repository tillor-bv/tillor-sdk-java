package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelPrintQueueJobType implements ValuedEnum {
    ACCESS_METHOD_POS("ACCESS_METHOD_POS"),
    DOCUMENT_A4("DOCUMENT_A4"),
    IDENTITY_DOCUMENT_SCAN("IDENTITY_DOCUMENT_SCAN"),
    INVOICE_A4("INVOICE_A4"),
    INVOICE_POS("INVOICE_POS"),
    PAYMENT_REPORT("PAYMENT_REPORT"),
    TASK_A4("TASK_A4"),
    TASK_POS("TASK_POS");
    public final String value;
    PrintQueueJobWithRelationsForCancelPrintQueueJobType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelPrintQueueJobType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACCESS_METHOD_POS": return ACCESS_METHOD_POS;
            case "DOCUMENT_A4": return DOCUMENT_A4;
            case "IDENTITY_DOCUMENT_SCAN": return IDENTITY_DOCUMENT_SCAN;
            case "INVOICE_A4": return INVOICE_A4;
            case "INVOICE_POS": return INVOICE_POS;
            case "PAYMENT_REPORT": return PAYMENT_REPORT;
            case "TASK_A4": return TASK_A4;
            case "TASK_POS": return TASK_POS;
            default: return null;
        }
    }
}
