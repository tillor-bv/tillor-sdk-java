package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AttachmentWithRelationsStorageType implements ValuedEnum {
    DIRECT("DIRECT"),
    LINK("LINK"),
    S3("S3");
    public final String value;
    AttachmentWithRelationsStorageType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AttachmentWithRelationsStorageType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DIRECT": return DIRECT;
            case "LINK": return LINK;
            case "S3": return S3;
            default: return null;
        }
    }
}
