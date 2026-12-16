package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GroupsGetResponseViewScope implements ValuedEnum {
    ORGANIZATION("ORGANIZATION"),
    PERSONAL("PERSONAL");
    public final String value;
    GroupsGetResponseViewScope(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GroupsGetResponseViewScope forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ORGANIZATION": return ORGANIZATION;
            case "PERSONAL": return PERSONAL;
            default: return null;
        }
    }
}
