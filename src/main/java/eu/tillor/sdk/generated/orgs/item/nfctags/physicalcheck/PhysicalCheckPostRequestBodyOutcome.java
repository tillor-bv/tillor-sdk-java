package eu.tillor.sdk.generated.orgs.item.nfctags.physicalcheck;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PhysicalCheckPostRequestBodyOutcome implements ValuedEnum {
    In_sync("in_sync"),
    Written("written"),
    Write_failed("write_failed");
    public final String value;
    PhysicalCheckPostRequestBodyOutcome(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PhysicalCheckPostRequestBodyOutcome forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "in_sync": return In_sync;
            case "written": return Written;
            case "write_failed": return Write_failed;
            default: return null;
        }
    }
}
