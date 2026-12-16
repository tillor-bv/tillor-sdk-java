package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum VoipCallWithRelationsCurrentTranscriptionProvider implements ValuedEnum {
    ELEVENLABS("ELEVENLABS"),
    LOCALAI("LOCALAI"),
    WHISPERX("WHISPERX");
    public final String value;
    VoipCallWithRelationsCurrentTranscriptionProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static VoipCallWithRelationsCurrentTranscriptionProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ELEVENLABS": return ELEVENLABS;
            case "LOCALAI": return LOCALAI;
            case "WHISPERX": return WHISPERX;
            default: return null;
        }
    }
}
