package eu.tillor.sdk.generated.orgs.item.customers.item.mandates;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MandatesGetResponseItemsSetupPaymentProvider implements ValuedEnum {
    ENABLE_BANKING("ENABLE_BANKING"),
    MANUAL("MANUAL"),
    MOLLIE("MOLLIE"),
    PONTO("PONTO");
    public final String value;
    MandatesGetResponseItemsSetupPaymentProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MandatesGetResponseItemsSetupPaymentProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ENABLE_BANKING": return ENABLE_BANKING;
            case "MANUAL": return MANUAL;
            case "MOLLIE": return MOLLIE;
            case "PONTO": return PONTO;
            default: return null;
        }
    }
}
