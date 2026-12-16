package eu.tillor.sdk.generated.orgs.item.attachments.item.preview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PreviewPostResponseStatus implements ValuedEnum {
    Ready("ready"),
    Generating("generating"),
    Unsupported("unsupported");
    public final String value;
    PreviewPostResponseStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PreviewPostResponseStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ready": return Ready;
            case "generating": return Generating;
            case "unsupported": return Unsupported;
            default: return null;
        }
    }
}
