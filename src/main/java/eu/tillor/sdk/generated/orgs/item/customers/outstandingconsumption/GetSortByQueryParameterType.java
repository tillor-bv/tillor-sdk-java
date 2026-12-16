package eu.tillor.sdk.generated.orgs.item.customers.outstandingconsumption;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    TotalOutstandingAmount("totalOutstandingAmount"),
    LastUtilityInvoiceDate("lastUtilityInvoiceDate"),
    Customer("customer"),
    AutoBillEnabled("autoBillEnabled");
    public final String value;
    GetSortByQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetSortByQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "totalOutstandingAmount": return TotalOutstandingAmount;
            case "lastUtilityInvoiceDate": return LastUtilityInvoiceDate;
            case "customer": return Customer;
            case "autoBillEnabled": return AutoBillEnabled;
            default: return null;
        }
    }
}
