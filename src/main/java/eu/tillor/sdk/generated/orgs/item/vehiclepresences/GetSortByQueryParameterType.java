package eu.tillor.sdk.generated.orgs.item.vehiclepresences;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Plate("plate"),
    Status("status"),
    EnteredAt("enteredAt"),
    LastSeenAt("lastSeenAt"),
    LeftAt("leftAt"),
    GhostedAt("ghostedAt"),
    LastAccessPointId("lastAccessPointId"),
    AccessMethodId("accessMethodId"),
    CustomerId("customerId"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt");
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
            case "plate": return Plate;
            case "status": return Status;
            case "enteredAt": return EnteredAt;
            case "lastSeenAt": return LastSeenAt;
            case "leftAt": return LeftAt;
            case "ghostedAt": return GhostedAt;
            case "lastAccessPointId": return LastAccessPointId;
            case "accessMethodId": return AccessMethodId;
            case "customerId": return CustomerId;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
