package eu.tillor.sdk.generated.orgs.item.accesslogs.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Customer("customer"),
    AccessMethod("accessMethod"),
    LastForAccessMethod("lastForAccessMethod"),
    AccessPoint("accessPoint"),
    MatchedLprEntry("matchedLprEntry"),
    MatchedByEntries("matchedByEntries");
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
            case "customer": return Customer;
            case "accessMethod": return AccessMethod;
            case "lastForAccessMethod": return LastForAccessMethod;
            case "accessPoint": return AccessPoint;
            case "matchedLprEntry": return MatchedLprEntry;
            case "matchedByEntries": return MatchedByEntries;
            default: return null;
        }
    }
}
