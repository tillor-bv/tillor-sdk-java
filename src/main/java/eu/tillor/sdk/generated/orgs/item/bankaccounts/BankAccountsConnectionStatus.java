package eu.tillor.sdk.generated.orgs.item.bankaccounts;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BankAccountsConnectionStatus implements ValuedEnum {
    Authorized("authorized"),
    Expired("expired"),
    Expiring("expiring");
    public final String value;
    BankAccountsConnectionStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BankAccountsConnectionStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "authorized": return Authorized;
            case "expired": return Expired;
            case "expiring": return Expiring;
            default: return null;
        }
    }
}
