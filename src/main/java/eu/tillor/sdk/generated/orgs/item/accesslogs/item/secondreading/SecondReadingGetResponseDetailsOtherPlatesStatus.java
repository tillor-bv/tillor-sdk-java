package eu.tillor.sdk.generated.orgs.item.accesslogs.item.secondreading;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SecondReadingGetResponseDetailsOtherPlatesStatus implements ValuedEnum {
    Full("full"),
    Partial("partial"),
    Unverified("unverified");
    public final String value;
    SecondReadingGetResponseDetailsOtherPlatesStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SecondReadingGetResponseDetailsOtherPlatesStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "full": return Full;
            case "partial": return Partial;
            case "unverified": return Unverified;
            default: return null;
        }
    }
}
