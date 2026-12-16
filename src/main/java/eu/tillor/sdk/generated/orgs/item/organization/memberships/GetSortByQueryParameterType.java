package eu.tillor.sdk.generated.orgs.item.organization.memberships;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    UserId("userId"),
    OrganizationId("organizationId"),
    Permissions("permissions"),
    NotificationPreferences("notificationPreferences");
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
            case "userId": return UserId;
            case "organizationId": return OrganizationId;
            case "permissions": return Permissions;
            case "notificationPreferences": return NotificationPreferences;
            default: return null;
        }
    }
}
