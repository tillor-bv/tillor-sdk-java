package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceReportingAccountStatus implements ValuedEnum {
    Bound("bound"),
    Unbound("unbound");
    public final String value;
    NativeDeviceReportingAccountStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceReportingAccountStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "bound": return Bound;
            case "unbound": return Unbound;
            default: return null;
        }
    }
}
