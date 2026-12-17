package eu.tillor.sdk.generated.orgs.item.products;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Description("description"),
    AmountPerUnit("amountPerUnit"),
    Ledger("ledger"),
    TaxPercentage("taxPercentage"),
    TaxRegime("taxRegime"),
    Disabled("disabled"),
    Metadata("metadata"),
    CustomFields("customFields"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    InvoiceDescription("invoiceDescription"),
    GuardCustomerLedgerBalance("guardCustomerLedgerBalance"),
    GuardAdditionalLedgers("guardAdditionalLedgers");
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
            case "name": return Name;
            case "description": return Description;
            case "amountPerUnit": return AmountPerUnit;
            case "ledger": return Ledger;
            case "taxPercentage": return TaxPercentage;
            case "taxRegime": return TaxRegime;
            case "disabled": return Disabled;
            case "metadata": return Metadata;
            case "customFields": return CustomFields;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "invoiceDescription": return InvoiceDescription;
            case "guardCustomerLedgerBalance": return GuardCustomerLedgerBalance;
            case "guardAdditionalLedgers": return GuardAdditionalLedgers;
            default: return null;
        }
    }
}
