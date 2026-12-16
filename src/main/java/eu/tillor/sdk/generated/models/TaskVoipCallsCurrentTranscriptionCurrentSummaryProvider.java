package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TaskVoipCallsCurrentTranscriptionCurrentSummaryProvider implements ValuedEnum {
    ANTHROPIC("ANTHROPIC"),
    HETZNER("HETZNER"),
    OLLAMA("OLLAMA"),
    OPENAI("OPENAI"),
    SCALEWAY("SCALEWAY");
    public final String value;
    TaskVoipCallsCurrentTranscriptionCurrentSummaryProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TaskVoipCallsCurrentTranscriptionCurrentSummaryProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ANTHROPIC": return ANTHROPIC;
            case "HETZNER": return HETZNER;
            case "OLLAMA": return OLLAMA;
            case "OPENAI": return OPENAI;
            case "SCALEWAY": return SCALEWAY;
            default: return null;
        }
    }
}
