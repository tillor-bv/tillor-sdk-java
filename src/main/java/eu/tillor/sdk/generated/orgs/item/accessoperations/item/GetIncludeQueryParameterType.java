package eu.tillor.sdk.generated.orgs.item.accessoperations.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    AccessController("accessController"),
    AccessMethod("accessMethod"),
    TargetCustomer("targetCustomer"),
    TriggeredBy("triggeredBy");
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
            case "accessController": return AccessController;
            case "accessMethod": return AccessMethod;
            case "targetCustomer": return TargetCustomer;
            case "triggeredBy": return TriggeredBy;
            default: return null;
        }
    }
}
