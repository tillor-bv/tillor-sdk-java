package eu.tillor.sdk.generated.orgs.item.invoices;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InvoicesGetResponseItemsMandateStatus implements ValuedEnum {
    ACTIVE("ACTIVE"),
    CANCELED("CANCELED"),
    INACTIVE("INACTIVE"),
    PENDING("PENDING");
    public final String value;
    InvoicesGetResponseItemsMandateStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InvoicesGetResponseItemsMandateStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACTIVE": return ACTIVE;
            case "CANCELED": return CANCELED;
            case "INACTIVE": return INACTIVE;
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
