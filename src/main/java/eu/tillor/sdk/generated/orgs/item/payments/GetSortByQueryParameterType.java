package eu.tillor.sdk.generated.orgs.item.payments;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Amount("amount"),
    AmountRefunded("amountRefunded"),
    AmountRemaining("amountRemaining"),
    Currency("currency"),
    Description("description"),
    Reference("reference"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    ExpiresAt("expiresAt"),
    PaidAt("paidAt"),
    DelayUntil("delayUntil"),
    ErrorMessage("errorMessage"),
    ErrorMessageTranslationKey("errorMessageTranslationKey"),
    Status("status"),
    Method("method"),
    Channel("channel"),
    Provider("provider"),
    ChannelInfo("channelInfo"),
    AccountingSoftwareProvider("accountingSoftwareProvider"),
    AccountingSoftwareMetadata("accountingSoftwareMetadata"),
    CreatedById("createdById"),
    InvoiceId("invoiceId"),
    CustomerId("customerId"),
    MandateId("mandateId"),
    PaymentReportId("paymentReportId"),
    PaymentGroupId("paymentGroupId");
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
            case "amount": return Amount;
            case "amountRefunded": return AmountRefunded;
            case "amountRemaining": return AmountRemaining;
            case "currency": return Currency;
            case "description": return Description;
            case "reference": return Reference;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "expiresAt": return ExpiresAt;
            case "paidAt": return PaidAt;
            case "delayUntil": return DelayUntil;
            case "errorMessage": return ErrorMessage;
            case "errorMessageTranslationKey": return ErrorMessageTranslationKey;
            case "status": return Status;
            case "method": return Method;
            case "channel": return Channel;
            case "provider": return Provider;
            case "channelInfo": return ChannelInfo;
            case "accountingSoftwareProvider": return AccountingSoftwareProvider;
            case "accountingSoftwareMetadata": return AccountingSoftwareMetadata;
            case "createdById": return CreatedById;
            case "invoiceId": return InvoiceId;
            case "customerId": return CustomerId;
            case "mandateId": return MandateId;
            case "paymentReportId": return PaymentReportId;
            case "paymentGroupId": return PaymentGroupId;
            default: return null;
        }
    }
}
