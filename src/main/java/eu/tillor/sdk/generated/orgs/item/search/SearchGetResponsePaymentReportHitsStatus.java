package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SearchGetResponsePaymentReportHitsStatus implements ValuedEnum {
    CONCEPT("CONCEPT"),
    FINAL("FINAL");
    public final String value;
    SearchGetResponsePaymentReportHitsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SearchGetResponsePaymentReportHitsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CONCEPT": return CONCEPT;
            case "FINAL": return FINAL;
            default: return null;
        }
    }
}
