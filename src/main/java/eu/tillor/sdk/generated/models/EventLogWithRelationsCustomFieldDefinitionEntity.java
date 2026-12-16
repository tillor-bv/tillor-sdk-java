package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsCustomFieldDefinitionEntity implements ValuedEnum {
    ACCESS_METHOD("ACCESS_METHOD"),
    CUSTOMER("CUSTOMER"),
    DOCUMENT("DOCUMENT"),
    METER("METER"),
    OCCUPATION("OCCUPATION"),
    PRODUCT("PRODUCT"),
    RESERVATION("RESERVATION"),
    TASK("TASK"),
    TERRAIN("TERRAIN");
    public final String value;
    EventLogWithRelationsCustomFieldDefinitionEntity(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsCustomFieldDefinitionEntity forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACCESS_METHOD": return ACCESS_METHOD;
            case "CUSTOMER": return CUSTOMER;
            case "DOCUMENT": return DOCUMENT;
            case "METER": return METER;
            case "OCCUPATION": return OCCUPATION;
            case "PRODUCT": return PRODUCT;
            case "RESERVATION": return RESERVATION;
            case "TASK": return TASK;
            case "TERRAIN": return TERRAIN;
            default: return null;
        }
    }
}
