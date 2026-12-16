package eu.tillor.sdk.generated.orgs.item.banktransactions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    ExternalId("externalId"),
    AccountId("accountId"),
    Currency("currency"),
    Amount("amount"),
    Fee("fee"),
    ExecutionDate("executionDate"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    ValueDate("valueDate"),
    PaymentReportId("paymentReportId"),
    PaymentId("paymentId");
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
            case "externalId": return ExternalId;
            case "accountId": return AccountId;
            case "currency": return Currency;
            case "amount": return Amount;
            case "fee": return Fee;
            case "executionDate": return ExecutionDate;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "valueDate": return ValueDate;
            case "paymentReportId": return PaymentReportId;
            case "paymentId": return PaymentId;
            default: return null;
        }
    }
}
