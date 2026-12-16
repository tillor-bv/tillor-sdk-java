package eu.tillor.sdk.generated.orgs.item.customers.item.mandates;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    MandateId("mandateId"),
    Status("status"),
    Provider("provider"),
    PaymentMethod("paymentMethod"),
    ProviderInfo("providerInfo"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    MaximumAmount("maximumAmount"),
    Currency("currency"),
    LastUsedAt("lastUsedAt"),
    ExpiresAt("expiresAt"),
    CustomerId("customerId"),
    SetupPaymentId("setupPaymentId");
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
            case "mandateId": return MandateId;
            case "status": return Status;
            case "provider": return Provider;
            case "paymentMethod": return PaymentMethod;
            case "providerInfo": return ProviderInfo;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "maximumAmount": return MaximumAmount;
            case "currency": return Currency;
            case "lastUsedAt": return LastUsedAt;
            case "expiresAt": return ExpiresAt;
            case "customerId": return CustomerId;
            case "setupPaymentId": return SetupPaymentId;
            default: return null;
        }
    }
}
