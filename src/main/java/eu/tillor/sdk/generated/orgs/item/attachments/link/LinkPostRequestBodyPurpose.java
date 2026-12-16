package eu.tillor.sdk.generated.orgs.item.attachments.link;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LinkPostRequestBodyPurpose implements ValuedEnum {
    Comment("comment"),
    Task("task");
    public final String value;
    LinkPostRequestBodyPurpose(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LinkPostRequestBodyPurpose forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "comment": return Comment;
            case "task": return Task;
            default: return null;
        }
    }
}
