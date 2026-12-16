package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AttachmentWithRelationsTillieKnowledgeSourceStatus implements ValuedEnum {
    ERROR("ERROR"),
    INDEXED("INDEXED"),
    INDEXING("INDEXING"),
    PENDING("PENDING");
    public final String value;
    AttachmentWithRelationsTillieKnowledgeSourceStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AttachmentWithRelationsTillieKnowledgeSourceStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ERROR": return ERROR;
            case "INDEXED": return INDEXED;
            case "INDEXING": return INDEXING;
            case "PENDING": return PENDING;
            default: return null;
        }
    }
}
