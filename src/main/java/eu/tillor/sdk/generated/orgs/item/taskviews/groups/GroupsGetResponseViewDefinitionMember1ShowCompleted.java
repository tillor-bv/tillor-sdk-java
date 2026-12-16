package eu.tillor.sdk.generated.orgs.item.taskviews.groups;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GroupsGetResponseViewDefinitionMember1ShowCompleted implements ValuedEnum {
    All("all"),
    None("none"),
    Oned("1d"),
    Sevend("7d"),
    ThreeZerod("30d");
    public final String value;
    GroupsGetResponseViewDefinitionMember1ShowCompleted(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GroupsGetResponseViewDefinitionMember1ShowCompleted forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "all": return All;
            case "none": return None;
            case "1d": return Oned;
            case "7d": return Sevend;
            case "30d": return ThreeZerod;
            default: return null;
        }
    }
}
