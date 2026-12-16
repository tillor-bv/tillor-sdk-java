package eu.tillor.sdk.generated.orgs.item.smsnotificationdeliveries;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    NotificationDeliveryId("notificationDeliveryId"),
    Status("status"),
    ExternalId("externalId"),
    ClickedAt("clickedAt"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    SentAt("sentAt");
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
            case "notificationDeliveryId": return NotificationDeliveryId;
            case "status": return Status;
            case "externalId": return ExternalId;
            case "clickedAt": return ClickedAt;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "sentAt": return SentAt;
            default: return null;
        }
    }
}
