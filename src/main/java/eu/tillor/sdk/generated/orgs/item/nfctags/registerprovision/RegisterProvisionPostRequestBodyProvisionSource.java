package eu.tillor.sdk.generated.orgs.item.nfctags.registerprovision;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum RegisterProvisionPostRequestBodyProvisionSource implements ValuedEnum {
    Nxp_factory("nxp_factory"),
    Card_key("card_key");
    public final String value;
    RegisterProvisionPostRequestBodyProvisionSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static RegisterProvisionPostRequestBodyProvisionSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "nxp_factory": return Nxp_factory;
            case "card_key": return Card_key;
            default: return null;
        }
    }
}
