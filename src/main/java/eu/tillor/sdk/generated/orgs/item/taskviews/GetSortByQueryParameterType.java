package eu.tillor.sdk.generated.orgs.item.taskviews;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Description("description"),
    Icon("icon"),
    Color("color"),
    Kind("kind"),
    Scope("scope"),
    OwnerId("ownerId"),
    SortOrder("sortOrder"),
    Definition("definition"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt");
    public final String value;
    GetSortByQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetSortByQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "id": return Id;
            case "name": return Name;
            case "description": return Description;
            case "icon": return Icon;
            case "color": return Color;
            case "kind": return Kind;
            case "scope": return Scope;
            case "ownerId": return OwnerId;
            case "sortOrder": return SortOrder;
            case "definition": return Definition;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
