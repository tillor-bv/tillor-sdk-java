package eu.tillor.sdk.generated.orgs.item.products.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Items("items"),
    ConfiguredActions("configuredActions"),
    PriceChanges("priceChanges"),
    ExtendOccupations("extendOccupations"),
    Tasks("tasks"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "items": return Items;
            case "configuredActions": return ConfiguredActions;
            case "priceChanges": return PriceChanges;
            case "extendOccupations": return ExtendOccupations;
            case "tasks": return Tasks;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            default: return null;
        }
    }
}
