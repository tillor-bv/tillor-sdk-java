package eu.tillor.sdk.generated.orgs.item.meters.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Readings("readings"),
    Terrain("terrain"),
    LastReading("lastReading"),
    Alarms("alarms"),
    Anomalies("anomalies"),
    ConsumptionBatches("consumptionBatches"),
    IcyMetadata("icyMetadata"),
    TillorHydrodigitMetadata("tillorHydrodigitMetadata"),
    TillorEm300Metadata("tillorEm300Metadata"),
    MeterCabinet("meterCabinet"),
    Comments("comments"),
    Tasks("tasks"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    Occupation("occupation"),
    Customer("customer"),
    ActiveAlarms("activeAlarms");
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
            case "readings": return Readings;
            case "terrain": return Terrain;
            case "lastReading": return LastReading;
            case "alarms": return Alarms;
            case "anomalies": return Anomalies;
            case "consumptionBatches": return ConsumptionBatches;
            case "icyMetadata": return IcyMetadata;
            case "tillorHydrodigitMetadata": return TillorHydrodigitMetadata;
            case "tillorEm300Metadata": return TillorEm300Metadata;
            case "meterCabinet": return MeterCabinet;
            case "comments": return Comments;
            case "tasks": return Tasks;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "occupation": return Occupation;
            case "customer": return Customer;
            case "activeAlarms": return ActiveAlarms;
            default: return null;
        }
    }
}
