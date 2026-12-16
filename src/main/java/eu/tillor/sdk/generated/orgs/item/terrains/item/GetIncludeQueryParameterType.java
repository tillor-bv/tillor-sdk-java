package eu.tillor.sdk.generated.orgs.item.terrains.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    TerrainType("terrainType"),
    Reservations("reservations"),
    Meters("meters"),
    MeterCabinets("meterCabinets"),
    Thermostats("thermostats"),
    Occupations("occupations"),
    Comments("comments"),
    Tasks("tasks"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    Occupation("occupation"),
    Customer("customer");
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
            case "terrainType": return TerrainType;
            case "reservations": return Reservations;
            case "meters": return Meters;
            case "meterCabinets": return MeterCabinets;
            case "thermostats": return Thermostats;
            case "occupations": return Occupations;
            case "comments": return Comments;
            case "tasks": return Tasks;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "occupation": return Occupation;
            case "customer": return Customer;
            default: return null;
        }
    }
}
