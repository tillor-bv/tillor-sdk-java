package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item.convert.preview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PreviewGetResponseFailuresReason implements ValuedEnum {
    Invalid("invalid"),
    MultipleValues("multipleValues"),
    NotAnOption("notAnOption");
    public final String value;
    PreviewGetResponseFailuresReason(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PreviewGetResponseFailuresReason forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "invalid": return Invalid;
            case "multipleValues": return MultipleValues;
            case "notAnOption": return NotAnOption;
            default: return null;
        }
    }
}
