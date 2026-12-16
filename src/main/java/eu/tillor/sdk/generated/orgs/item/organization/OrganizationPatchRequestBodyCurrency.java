package eu.tillor.sdk.generated.orgs.item.organization;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OrganizationPatchRequestBodyCurrency implements ValuedEnum {
    EUR("EUR"),
    GBP("GBP"),
    CHF("CHF"),
    PLN("PLN"),
    RON("RON"),
    CZK("CZK"),
    DKK("DKK"),
    SEK("SEK"),
    NOK("NOK"),
    USD("USD");
    public final String value;
    OrganizationPatchRequestBodyCurrency(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OrganizationPatchRequestBodyCurrency forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "EUR": return EUR;
            case "GBP": return GBP;
            case "CHF": return CHF;
            case "PLN": return PLN;
            case "RON": return RON;
            case "CZK": return CZK;
            case "DKK": return DKK;
            case "SEK": return SEK;
            case "NOK": return NOK;
            case "USD": return USD;
            default: return null;
        }
    }
}
