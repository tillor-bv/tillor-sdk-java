package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesGetResponseReportingAccountStatus implements ValuedEnum {
    Bound("bound"),
    Unbound("unbound");
    public final String value;
    NativeDevicesGetResponseReportingAccountStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesGetResponseReportingAccountStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "bound": return Bound;
            case "unbound": return Unbound;
            default: return null;
        }
    }
}
