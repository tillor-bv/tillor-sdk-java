package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    CustomerId("customerId"),
    Type("type"),
    Value("value"),
    Status("status"),
    Brand("brand"),
    Color("color"),
    Model("model"),
    PeriodFrom("periodFrom"),
    PeriodTo("periodTo"),
    Comments("comments"),
    ReservationId("reservationId"),
    DoNotAutoExtend("doNotAutoExtend"),
    AutoConvertToLpr("autoConvertToLpr"),
    Metadata("metadata"),
    CustomFields("customFields"),
    LastSyncedAt("lastSyncedAt"),
    LastAccessLogEntryId("lastAccessLogEntryId"),
    LastAccessLogAt("lastAccessLogAt"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt");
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
            case "customerId": return CustomerId;
            case "type": return Type;
            case "value": return Value;
            case "status": return Status;
            case "brand": return Brand;
            case "color": return Color;
            case "model": return Model;
            case "periodFrom": return PeriodFrom;
            case "periodTo": return PeriodTo;
            case "comments": return Comments;
            case "reservationId": return ReservationId;
            case "doNotAutoExtend": return DoNotAutoExtend;
            case "autoConvertToLpr": return AutoConvertToLpr;
            case "metadata": return Metadata;
            case "customFields": return CustomFields;
            case "lastSyncedAt": return LastSyncedAt;
            case "lastAccessLogEntryId": return LastAccessLogEntryId;
            case "lastAccessLogAt": return LastAccessLogAt;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
