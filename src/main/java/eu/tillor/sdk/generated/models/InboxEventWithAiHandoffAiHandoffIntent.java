package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InboxEventWithAiHandoffAiHandoffIntent implements ValuedEnum {
    CARAVAN_RENTAL("CARAVAN_RENTAL"),
    OTHER("OTHER"),
    RESERVATION("RESERVATION"),
    SALE("SALE");
    public final String value;
    InboxEventWithAiHandoffAiHandoffIntent(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InboxEventWithAiHandoffAiHandoffIntent forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CARAVAN_RENTAL": return CARAVAN_RENTAL;
            case "OTHER": return OTHER;
            case "RESERVATION": return RESERVATION;
            case "SALE": return SALE;
            default: return null;
        }
    }
}
