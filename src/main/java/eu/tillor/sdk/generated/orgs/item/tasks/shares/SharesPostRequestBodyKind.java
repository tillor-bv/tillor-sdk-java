package eu.tillor.sdk.generated.orgs.item.tasks.shares;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SharesPostRequestBodyKind implements ValuedEnum {
    ICS("ICS"),
    PAGE("PAGE");
    public final String value;
    SharesPostRequestBodyKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SharesPostRequestBodyKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ICS": return ICS;
            case "PAGE": return PAGE;
            default: return null;
        }
    }
}
