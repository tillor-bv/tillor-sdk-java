package eu.tillor.sdk.generated.orgs.item.nfctags.registerprovision;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum RegisterProvisionPostRequestBodyProvisionOutcome implements ValuedEnum {
    Provisioned("provisioned"),
    Already_provisioned("already_provisioned");
    public final String value;
    RegisterProvisionPostRequestBodyProvisionOutcome(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static RegisterProvisionPostRequestBodyProvisionOutcome forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "provisioned": return Provisioned;
            case "already_provisioned": return Already_provisioned;
            default: return null;
        }
    }
}
