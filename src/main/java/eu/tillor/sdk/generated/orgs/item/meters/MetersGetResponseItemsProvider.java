package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MetersGetResponseItemsProvider implements ValuedEnum {
    ICY("ICY"),
    MANUAL("MANUAL"),
    TILLOR_EM300("TILLOR_EM300"),
    TILLOR_HYDRODIGIT("TILLOR_HYDRODIGIT");
    public final String value;
    MetersGetResponseItemsProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MetersGetResponseItemsProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ICY": return ICY;
            case "MANUAL": return MANUAL;
            case "TILLOR_EM300": return TILLOR_EM300;
            case "TILLOR_HYDRODIGIT": return TILLOR_HYDRODIGIT;
            default: return null;
        }
    }
}
