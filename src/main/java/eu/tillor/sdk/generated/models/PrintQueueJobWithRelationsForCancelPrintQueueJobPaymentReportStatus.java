package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelPrintQueueJobPaymentReportStatus implements ValuedEnum {
    CONCEPT("CONCEPT"),
    FINAL("FINAL");
    public final String value;
    PrintQueueJobWithRelationsForCancelPrintQueueJobPaymentReportStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelPrintQueueJobPaymentReportStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONCEPT": return CONCEPT;
            case "FINAL": return FINAL;
            default: return null;
        }
    }
}
