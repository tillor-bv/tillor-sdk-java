package eu.tillor.sdk.generated.orgs.item.invoices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PutRequestBodyItemsStyle implements ValuedEnum {
    DEFAULT("DEFAULT"),
    INFO("INFO");
    public final String value;
    PutRequestBodyItemsStyle(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PutRequestBodyItemsStyle forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DEFAULT": return DEFAULT;
            case "INFO": return INFO;
            default: return null;
        }
    }
}
