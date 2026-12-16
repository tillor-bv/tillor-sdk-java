package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Serial("serial"),
    Type("type"),
    Provider("provider"),
    CustomFields("customFields"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    TerrainId("terrainId"),
    LastReadingId("lastReadingId"),
    ManualMetadata("manualMetadata"),
    MeterCabinetId("meterCabinetId");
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
            case "serial": return Serial;
            case "type": return Type;
            case "provider": return Provider;
            case "customFields": return CustomFields;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "terrainId": return TerrainId;
            case "lastReadingId": return LastReadingId;
            case "manualMetadata": return ManualMetadata;
            case "meterCabinetId": return MeterCabinetId;
            default: return null;
        }
    }
}
