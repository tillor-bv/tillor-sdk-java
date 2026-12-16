package eu.tillor.sdk.generated.orgs.item.banktransactions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    PaymentReport("paymentReport"),
    Payment("payment"),
    Tasks("tasks");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "paymentReport": return PaymentReport;
            case "payment": return Payment;
            case "tasks": return Tasks;
            default: return null;
        }
    }
}
