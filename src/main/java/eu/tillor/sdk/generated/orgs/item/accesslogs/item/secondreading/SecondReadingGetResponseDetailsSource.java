package eu.tillor.sdk.generated.orgs.item.accesslogs.item.secondreading;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SecondReadingGetResponseDetailsSource implements ValuedEnum {
    RecordingSnapshots("recordingSnapshots"),
    VideoExport("videoExport");
    public final String value;
    SecondReadingGetResponseDetailsSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SecondReadingGetResponseDetailsSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "recordingSnapshots": return RecordingSnapshots;
            case "videoExport": return VideoExport;
            default: return null;
        }
    }
}
