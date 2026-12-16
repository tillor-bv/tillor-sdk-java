package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.invoice;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InvoicePostRequestBodyScope implements ValuedEnum {
    Stay("stay"),
    Group("group");
    public final String value;
    InvoicePostRequestBodyScope(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InvoicePostRequestBodyScope forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "stay": return Stay;
            case "group": return Group;
            default: return null;
        }
    }
}
