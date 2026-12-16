package eu.tillor.sdk.generated.orgs.item.notificationinbox;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    NotificationType("notificationType"),
    NotificationName("notificationName"),
    Metadata("metadata"),
    Source("source"),
    ExternalSource("externalSource"),
    ExternalReference("externalReference"),
    CreatedByApiKeyId("createdByApiKeyId"),
    CreatedByApiKeyName("createdByApiKeyName"),
    CustomerId("customerId"),
    InvoiceId("invoiceId"),
    PaymentId("paymentId"),
    TriggeredByUserId("triggeredByUserId"),
    RecipientUserId("recipientUserId"),
    RecipientReadAt("recipientReadAt"),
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
            case "notificationType": return NotificationType;
            case "notificationName": return NotificationName;
            case "metadata": return Metadata;
            case "source": return Source;
            case "externalSource": return ExternalSource;
            case "externalReference": return ExternalReference;
            case "createdByApiKeyId": return CreatedByApiKeyId;
            case "createdByApiKeyName": return CreatedByApiKeyName;
            case "customerId": return CustomerId;
            case "invoiceId": return InvoiceId;
            case "paymentId": return PaymentId;
            case "triggeredByUserId": return TriggeredByUserId;
            case "recipientUserId": return RecipientUserId;
            case "recipientReadAt": return RecipientReadAt;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
