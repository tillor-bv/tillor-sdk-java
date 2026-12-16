package eu.tillor.sdk.generated.orgs.item.taskviews.favorite;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FavoritePutResponseDefinitionMember1GroupBy implements ValuedEnum {
    NONE("NONE"),
    MANUAL("MANUAL"),
    STATUS("STATUS"),
    PRIORITY("PRIORITY"),
    ASSIGNEE("ASSIGNEE"),
    LABEL("LABEL"),
    CUSTOMER("CUSTOMER"),
    DUE_DATE("DUE_DATE");
    public final String value;
    FavoritePutResponseDefinitionMember1GroupBy(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FavoritePutResponseDefinitionMember1GroupBy forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NONE": return NONE;
            case "MANUAL": return MANUAL;
            case "STATUS": return STATUS;
            case "PRIORITY": return PRIORITY;
            case "ASSIGNEE": return ASSIGNEE;
            case "LABEL": return LABEL;
            case "CUSTOMER": return CUSTOMER;
            case "DUE_DATE": return DUE_DATE;
            default: return null;
        }
    }
}
