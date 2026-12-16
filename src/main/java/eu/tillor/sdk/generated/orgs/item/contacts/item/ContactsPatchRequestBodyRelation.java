package eu.tillor.sdk.generated.orgs.item.contacts.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ContactsPatchRequestBodyRelation implements ValuedEnum {
    SPOUSE("SPOUSE"),
    CHILD("CHILD"),
    GRANDCHILD("GRANDCHILD"),
    PARENT("PARENT"),
    SIBLING("SIBLING"),
    FRIEND("FRIEND"),
    COLLEAGUE("COLLEAGUE"),
    COMPANY_MANAGER("COMPANY_MANAGER"),
    OTHER("OTHER"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    ContactsPatchRequestBodyRelation(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ContactsPatchRequestBodyRelation forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
