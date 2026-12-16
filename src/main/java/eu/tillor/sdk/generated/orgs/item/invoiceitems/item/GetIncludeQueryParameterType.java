package eu.tillor.sdk.generated.orgs.item.invoiceitems.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Invoice("invoice"),
    Product("product"),
    Actions("actions"),
    ParentLine("parentLine"),
    ChildLines("childLines"),
    Reservation("reservation");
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
            case "invoice": return Invoice;
            case "product": return Product;
            case "actions": return Actions;
            case "parentLine": return ParentLine;
            case "childLines": return ChildLines;
            case "reservation": return Reservation;
            default: return null;
        }
    }
}
