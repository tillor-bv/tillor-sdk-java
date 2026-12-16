package eu.tillor.sdk.generated.orgs.item.terrains;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Description("description"),
    Bookable("bookable"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    GeoJson("geoJson"),
    SurfaceArea("surfaceArea"),
    Metadata("metadata"),
    CustomFields("customFields"),
    CalculatedTariff("calculatedTariff"),
    TerrainTypeId("terrainTypeId");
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
            case "bookable": return Bookable;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "geoJson": return GeoJson;
            case "surfaceArea": return SurfaceArea;
            case "metadata": return Metadata;
            case "customFields": return CustomFields;
            case "calculatedTariff": return CalculatedTariff;
            case "terrainTypeId": return TerrainTypeId;
            default: return null;
        }
    }
}
