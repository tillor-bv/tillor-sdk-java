package eu.tillor.sdk.generated.orgs.item.invoiceitems;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Description("description"),
    Style("style"),
    Quantity("quantity"),
    TaxPercentage("taxPercentage"),
    TaxRegime("taxRegime"),
    Ledger("ledger"),
    AmountPerUnit("amountPerUnit"),
    AmountPerUnitWithTax("amountPerUnitWithTax"),
    AmountSubtotal("amountSubtotal"),
    AmountTax("amountTax"),
    AmountTotal("amountTotal"),
    DisplaySequence("displaySequence"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    InvoiceId("invoiceId"),
    ProductId("productId"),
    ParentItemId("parentItemId"),
    ReservationId("reservationId"),
    QuoteLineKey("quoteLineKey");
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
            case "id": return Id;
            case "description": return Description;
            case "style": return Style;
            case "quantity": return Quantity;
            case "taxPercentage": return TaxPercentage;
            case "taxRegime": return TaxRegime;
            case "ledger": return Ledger;
            case "amountPerUnit": return AmountPerUnit;
            case "amountPerUnitWithTax": return AmountPerUnitWithTax;
            case "amountSubtotal": return AmountSubtotal;
            case "amountTax": return AmountTax;
            case "amountTotal": return AmountTotal;
            case "displaySequence": return DisplaySequence;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "invoiceId": return InvoiceId;
            case "productId": return ProductId;
            case "parentItemId": return ParentItemId;
            case "reservationId": return ReservationId;
            case "quoteLineKey": return QuoteLineKey;
            default: return null;
        }
    }
}
