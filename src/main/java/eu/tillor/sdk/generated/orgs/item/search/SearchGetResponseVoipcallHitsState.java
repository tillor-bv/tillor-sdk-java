package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SearchGetResponseVoipcallHitsState implements ValuedEnum {
    ANSWERED("ANSWERED"),
    COLD_TRANSFER("COLD_TRANSFER"),
    CREATED("CREATED"),
    ENDED("ENDED"),
    FAILED("FAILED"),
    HUNG_UP("HUNG_UP"),
    IN_PROGRESS("IN_PROGRESS"),
    RINGING("RINGING"),
    WARM_TRANSFER("WARM_TRANSFER");
    public final String value;
    SearchGetResponseVoipcallHitsState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SearchGetResponseVoipcallHitsState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ANSWERED": return ANSWERED;
            case "COLD_TRANSFER": return COLD_TRANSFER;
            case "CREATED": return CREATED;
            case "ENDED": return ENDED;
            case "FAILED": return FAILED;
            case "HUNG_UP": return HUNG_UP;
            case "IN_PROGRESS": return IN_PROGRESS;
            case "RINGING": return RINGING;
            case "WARM_TRANSFER": return WARM_TRANSFER;
            default: return null;
        }
    }
}
