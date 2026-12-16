package eu.tillor.sdk.generated.orgs.item.paymentreports;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    DisplayId("displayId"),
    ReportDate("reportDate"),
    Status("status"),
    TotalAmount("totalAmount"),
    PaymentCount("paymentCount"),
    MollieSettlementId("mollieSettlementId"),
    MollieSettlement("mollieSettlement"),
    Metadata("metadata"),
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
            case "displayId": return DisplayId;
            case "reportDate": return ReportDate;
            case "status": return Status;
            case "totalAmount": return TotalAmount;
            case "paymentCount": return PaymentCount;
            case "mollieSettlementId": return MollieSettlementId;
            case "mollieSettlement": return MollieSettlement;
            case "metadata": return Metadata;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
