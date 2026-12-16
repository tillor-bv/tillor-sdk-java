package eu.tillor.sdk.generated.orgs.item.audit.integrity;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum IntegrityGetResponseBrokenReason implements ValuedEnum {
    CheckpointAheadOfChain("checkpointAheadOfChain"),
    CheckpointCopyMismatch("checkpointCopyMismatch"),
    CheckpointMismatch("checkpointMismatch"),
    CheckpointTampered("checkpointTampered"),
    ContentChanged("contentChanged"),
    HeadMismatch("headMismatch"),
    LinkBroken("linkBroken"),
    MissingRow("missingRow");
    public final String value;
    IntegrityGetResponseBrokenReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static IntegrityGetResponseBrokenReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "checkpointAheadOfChain": return CheckpointAheadOfChain;
            case "checkpointCopyMismatch": return CheckpointCopyMismatch;
            case "checkpointMismatch": return CheckpointMismatch;
            case "checkpointTampered": return CheckpointTampered;
            case "contentChanged": return ContentChanged;
            case "headMismatch": return HeadMismatch;
            case "linkBroken": return LinkBroken;
            case "missingRow": return MissingRow;
            default: return null;
        }
    }
}
