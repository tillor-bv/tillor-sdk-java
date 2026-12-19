package eu.tillor.sdk.generated.orgs.item.connectordevicekeys.overview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OverviewGetResponseRequestsStatus implements ValuedEnum {
    PENDING("PENDING"),
    APPROVED("APPROVED"),
    REJECTED("REJECTED");
    public final String value;
    OverviewGetResponseRequestsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OverviewGetResponseRequestsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "PENDING": return PENDING;
            case "APPROVED": return APPROVED;
            case "REJECTED": return REJECTED;
            default: return null;
        }
    }
}
