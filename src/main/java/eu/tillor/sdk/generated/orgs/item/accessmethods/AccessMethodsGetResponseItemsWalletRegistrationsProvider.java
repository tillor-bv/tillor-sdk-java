package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AccessMethodsGetResponseItemsWalletRegistrationsProvider implements ValuedEnum {
    APPLE("APPLE"),
    GOOGLE("GOOGLE");
    public final String value;
    AccessMethodsGetResponseItemsWalletRegistrationsProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AccessMethodsGetResponseItemsWalletRegistrationsProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "APPLE": return APPLE;
            case "GOOGLE": return GOOGLE;
            default: return null;
        }
    }
}
