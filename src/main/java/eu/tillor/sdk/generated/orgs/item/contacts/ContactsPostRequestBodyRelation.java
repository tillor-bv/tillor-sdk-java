package eu.tillor.sdk.generated.orgs.item.contacts;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ContactsPostRequestBodyRelation implements ValuedEnum {
    SPOUSE("SPOUSE"),
    CHILD("CHILD"),
    GRANDCHILD("GRANDCHILD"),
    PARENT("PARENT"),
    SIBLING("SIBLING"),
    FRIEND("FRIEND"),
    COLLEAGUE("COLLEAGUE"),
    COMPANY_MANAGER("COMPANY_MANAGER"),
    OTHER("OTHER");
    public final String value;
    ContactsPostRequestBodyRelation(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ContactsPostRequestBodyRelation forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "SPOUSE": return SPOUSE;
            case "CHILD": return CHILD;
            case "GRANDCHILD": return GRANDCHILD;
            case "PARENT": return PARENT;
            case "SIBLING": return SIBLING;
            case "FRIEND": return FRIEND;
            case "COLLEAGUE": return COLLEAGUE;
            case "COMPANY_MANAGER": return COMPANY_MANAGER;
            case "OTHER": return OTHER;
            default: return null;
        }
    }
}
