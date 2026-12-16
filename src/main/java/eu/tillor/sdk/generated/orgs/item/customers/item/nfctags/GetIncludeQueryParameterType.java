package eu.tillor.sdk.generated.orgs.item.customers.item.nfctags;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    AuthorizedGroups("authorizedGroups"),
    Customer("customer"),
    Transactions("transactions"),
    PhysicalCheckReceipts("physicalCheckReceipts"),
    WalletPasses("walletPasses"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs");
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
            case "authorizedGroups": return AuthorizedGroups;
            case "customer": return Customer;
            case "transactions": return Transactions;
            case "physicalCheckReceipts": return PhysicalCheckReceipts;
            case "walletPasses": return WalletPasses;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            default: return null;
        }
    }
}
