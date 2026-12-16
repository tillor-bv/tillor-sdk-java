package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AttachmentWithRelationsTillieKnowledgeSourceType implements ValuedEnum {
    DOCUMENT("DOCUMENT"),
    NOTE("NOTE"),
    WEBSITE("WEBSITE");
    public final String value;
    AttachmentWithRelationsTillieKnowledgeSourceType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AttachmentWithRelationsTillieKnowledgeSourceType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "DOCUMENT": return DOCUMENT;
            case "NOTE": return NOTE;
            case "WEBSITE": return WEBSITE;
            default: return null;
        }
    }
}
