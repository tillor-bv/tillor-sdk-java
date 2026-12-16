package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SearchGetResponseVoipcallHitsRecordingStatus implements ValuedEnum {
    FOUND("FOUND"),
    NOT_FOUND("NOT_FOUND"),
    PENDING("PENDING");
    public final String value;
    SearchGetResponseVoipcallHitsRecordingStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SearchGetResponseVoipcallHitsRecordingStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "FOUND": return FOUND;
            case "NOT_FOUND": return NOT_FOUND;
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
