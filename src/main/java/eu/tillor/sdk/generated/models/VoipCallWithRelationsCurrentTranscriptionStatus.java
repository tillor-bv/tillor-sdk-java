package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum VoipCallWithRelationsCurrentTranscriptionStatus implements ValuedEnum {
    COMPLETED("COMPLETED"),
    EMPTY("EMPTY"),
    PENDING("PENDING");
    public final String value;
    VoipCallWithRelationsCurrentTranscriptionStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static VoipCallWithRelationsCurrentTranscriptionStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "COMPLETED": return COMPLETED;
            case "EMPTY": return EMPTY;
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
