package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PromoCodeDeleteResponseQuoteMember1IssuesCode implements ValuedEnum {
    INVALID_RANGE("INVALID_RANGE"),
    MIN_NIGHTS("MIN_NIGHTS"),
    MAX_NIGHTS("MAX_NIGHTS"),
    MAX_PERSONS("MAX_PERSONS"),
    ARRIVAL_DAY("ARRIVAL_DAY"),
    CLOSED("CLOSED"),
    LEAD_TIME("LEAD_TIME"),
    TOO_FAR_AHEAD("TOO_FAR_AHEAD"),
    NO_PRICE("NO_PRICE"),
    PROMO_INVALID("PROMO_INVALID"),
    PROMO_NOT_YET_VALID("PROMO_NOT_YET_VALID"),
    PROMO_EXPIRED("PROMO_EXPIRED"),
    PROMO_STAY_DATES("PROMO_STAY_DATES"),
    PROMO_MIN_NIGHTS("PROMO_MIN_NIGHTS"),
    PROMO_MAX_NIGHTS("PROMO_MAX_NIGHTS"),
    PROMO_CHECK_IN_DAY("PROMO_CHECK_IN_DAY"),
    PROMO_ACCOMMODATION("PROMO_ACCOMMODATION"),
    PROMO_USED_UP("PROMO_USED_UP"),
    PROMO_PER_CUSTOMER("PROMO_PER_CUSTOMER"),
    PROMO_FIRST_BOOKING("PROMO_FIRST_BOOKING");
    public final String value;
    PromoCodeDeleteResponseQuoteMember1IssuesCode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PromoCodeDeleteResponseQuoteMember1IssuesCode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "INVALID_RANGE": return INVALID_RANGE;
            case "MIN_NIGHTS": return MIN_NIGHTS;
            case "MAX_NIGHTS": return MAX_NIGHTS;
            case "MAX_PERSONS": return MAX_PERSONS;
            case "ARRIVAL_DAY": return ARRIVAL_DAY;
            case "CLOSED": return CLOSED;
            case "LEAD_TIME": return LEAD_TIME;
            case "TOO_FAR_AHEAD": return TOO_FAR_AHEAD;
            case "NO_PRICE": return NO_PRICE;
            case "PROMO_INVALID": return PROMO_INVALID;
            case "PROMO_NOT_YET_VALID": return PROMO_NOT_YET_VALID;
            case "PROMO_EXPIRED": return PROMO_EXPIRED;
            case "PROMO_STAY_DATES": return PROMO_STAY_DATES;
            case "PROMO_MIN_NIGHTS": return PROMO_MIN_NIGHTS;
            case "PROMO_MAX_NIGHTS": return PROMO_MAX_NIGHTS;
            case "PROMO_CHECK_IN_DAY": return PROMO_CHECK_IN_DAY;
            case "PROMO_ACCOMMODATION": return PROMO_ACCOMMODATION;
            case "PROMO_USED_UP": return PROMO_USED_UP;
            case "PROMO_PER_CUSTOMER": return PROMO_PER_CUSTOMER;
            case "PROMO_FIRST_BOOKING": return PROMO_FIRST_BOOKING;
            default: return null;
        }
    }
}
