package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SignatureRequestWithRelationsSignedDocumentStatus implements ValuedEnum {
    ACTIVE("ACTIVE"),
    ARCHIVED("ARCHIVED");
    public final String value;
    SignatureRequestWithRelationsSignedDocumentStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SignatureRequestWithRelationsSignedDocumentStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACTIVE": return ACTIVE;
            case "ARCHIVED": return ARCHIVED;
            default: return null;
        }
    }
}
