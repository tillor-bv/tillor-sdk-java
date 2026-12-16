package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    OccupationType("occupationType"),
    RentPeriod("rentPeriod"),
    Price("price"),
    Description("description"),
    PaidUntil("paidUntil"),
    InvoicedUntil("invoicedUntil"),
    CustomFields("customFields"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    CustomerId("customerId"),
    ReservationId("reservationId"),
    TerrainId("terrainId"),
    ExtendProductId("extendProductId");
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
            case "occupationType": return OccupationType;
            case "rentPeriod": return RentPeriod;
            case "price": return Price;
            case "description": return Description;
            case "paidUntil": return PaidUntil;
            case "invoicedUntil": return InvoicedUntil;
            case "customFields": return CustomFields;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "customerId": return CustomerId;
            case "reservationId": return ReservationId;
            case "terrainId": return TerrainId;
            case "extendProductId": return ExtendProductId;
            default: return null;
        }
    }
}
