package eu.tillor.sdk.generated.orgs.item.webhooks;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Url("url"),
    SubscribedEventKeys("subscribedEventKeys"),
    Enabled("enabled"),
    SigningSecretRotatedAt("signingSecretRotatedAt"),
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
            case "url": return Url;
            case "subscribedEventKeys": return SubscribedEventKeys;
            case "enabled": return Enabled;
            case "signingSecretRotatedAt": return SigningSecretRotatedAt;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
