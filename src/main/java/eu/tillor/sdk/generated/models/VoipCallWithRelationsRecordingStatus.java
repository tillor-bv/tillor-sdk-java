package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum VoipCallWithRelationsRecordingStatus implements ValuedEnum {
    FOUND("FOUND"),
    NOT_FOUND("NOT_FOUND"),
    PENDING("PENDING");
    public final String value;
    VoipCallWithRelationsRecordingStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static VoipCallWithRelationsRecordingStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "FOUND": return FOUND;
            case "NOT_FOUND": return NOT_FOUND;
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
