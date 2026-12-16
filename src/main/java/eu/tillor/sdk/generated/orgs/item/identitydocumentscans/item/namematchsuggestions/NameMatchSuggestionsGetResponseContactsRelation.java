package eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.namematchsuggestions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NameMatchSuggestionsGetResponseContactsRelation implements ValuedEnum {
    CHILD("CHILD"),
    COLLEAGUE("COLLEAGUE"),
    COMPANY_MANAGER("COMPANY_MANAGER"),
    FRIEND("FRIEND"),
    GRANDCHILD("GRANDCHILD"),
    OTHER("OTHER"),
    PARENT("PARENT"),
    SIBLING("SIBLING"),
    SPOUSE("SPOUSE"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    NameMatchSuggestionsGetResponseContactsRelation(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NameMatchSuggestionsGetResponseContactsRelation forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CHILD": return CHILD;
            case "COLLEAGUE": return COLLEAGUE;
            case "COMPANY_MANAGER": return COMPANY_MANAGER;
            case "FRIEND": return FRIEND;
            case "GRANDCHILD": return GRANDCHILD;
            case "OTHER": return OTHER;
            case "PARENT": return PARENT;
            case "SIBLING": return SIBLING;
            case "SPOUSE": return SPOUSE;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
