package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.quote;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum QuoteGetResponseBillingMember1DocumentsStatus implements ValuedEnum {
    DRAFT("DRAFT"),
    BOOKED("BOOKED");
    public final String value;
    QuoteGetResponseBillingMember1DocumentsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static QuoteGetResponseBillingMember1DocumentsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DRAFT": return DRAFT;
            case "BOOKED": return BOOKED;
            default: return null;
        }
    }
}
