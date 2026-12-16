package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetEntityQueryParameterType implements ValuedEnum {
    CUSTOMER("CUSTOMER"),
    TERRAIN("TERRAIN"),
    OCCUPATION("OCCUPATION"),
    METER("METER"),
    TASK("TASK"),
    PRODUCT("PRODUCT"),
    DOCUMENT("DOCUMENT"),
    RESERVATION("RESERVATION"),
    ACCESS_METHOD("ACCESS_METHOD");
    public final String value;
    GetEntityQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetEntityQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CUSTOMER": return CUSTOMER;
            case "TERRAIN": return TERRAIN;
            case "OCCUPATION": return OCCUPATION;
            case "METER": return METER;
            case "TASK": return TASK;
            case "PRODUCT": return PRODUCT;
            case "DOCUMENT": return DOCUMENT;
            case "RESERVATION": return RESERVATION;
            case "ACCESS_METHOD": return ACCESS_METHOD;
            default: return null;
        }
    }
}
