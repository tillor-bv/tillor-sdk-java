package eu.tillor.sdk.generated.orgs.item.customers.item.nfctags;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Uid("uid"),
    Type("type"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    Balance("balance"),
    BlockedAt("blockedAt"),
    ActivatedFrom("activatedFrom"),
    ActivatedUntil("activatedUntil"),
    PhysicalBalance("physicalBalance"),
    PhysicalCheckedAt("physicalCheckedAt"),
    NdefUrl("ndefUrl"),
    NdefUrlSeenAt("ndefUrlSeenAt"),
    DisplayName("displayName"),
    CustomerId("customerId");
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
            case "uid": return Uid;
            case "type": return Type;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "balance": return Balance;
            case "blockedAt": return BlockedAt;
            case "activatedFrom": return ActivatedFrom;
            case "activatedUntil": return ActivatedUntil;
            case "physicalBalance": return PhysicalBalance;
            case "physicalCheckedAt": return PhysicalCheckedAt;
            case "ndefUrl": return NdefUrl;
            case "ndefUrlSeenAt": return NdefUrlSeenAt;
            case "displayName": return DisplayName;
            case "customerId": return CustomerId;
            default: return null;
        }
    }
}
