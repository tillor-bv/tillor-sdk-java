package eu.tillor.sdk.generated.orgs.item.terminals;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TerminalsStatus implements ValuedEnum {
    Active("active"),
    Inactive("inactive"),
    Pending("pending");
    public final String value;
    TerminalsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TerminalsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "active": return Active;
            case "inactive": return Inactive;
            case "pending": return Pending;
            default: return null;
        }
    }
}
