package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIndexesQueryParameterType implements ValuedEnum {
    Customer("customer"),
    Invoice("invoice"),
    Occupation("occupation"),
    PaymentReport("paymentReport"),
    Reservation("reservation"),
    Voipcall("voipcall"),
    Terrain("terrain"),
    Meter("meter"),
    Task("task"),
    NfcTag("nfcTag");
    public final String value;
    GetIndexesQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIndexesQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "customer": return Customer;
            case "invoice": return Invoice;
            case "occupation": return Occupation;
            case "paymentReport": return PaymentReport;
            case "reservation": return Reservation;
            case "voipcall": return Voipcall;
            case "terrain": return Terrain;
            case "meter": return Meter;
            case "task": return Task;
            case "nfcTag": return NfcTag;
            default: return null;
        }
    }
}
