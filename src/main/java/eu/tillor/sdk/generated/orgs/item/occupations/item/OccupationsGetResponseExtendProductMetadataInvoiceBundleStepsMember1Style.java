package eu.tillor.sdk.generated.orgs.item.occupations.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OccupationsGetResponseExtendProductMetadataInvoiceBundleStepsMember1Style implements ValuedEnum {
    DEFAULT("DEFAULT"),
    INFO("INFO");
    public final String value;
    OccupationsGetResponseExtendProductMetadataInvoiceBundleStepsMember1Style(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OccupationsGetResponseExtendProductMetadataInvoiceBundleStepsMember1Style forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DEFAULT": return DEFAULT;
            case "INFO": return INFO;
            default: return null;
        }
    }
}
