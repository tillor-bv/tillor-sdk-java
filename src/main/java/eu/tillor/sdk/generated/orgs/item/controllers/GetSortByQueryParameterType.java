package eu.tillor.sdk.generated.orgs.item.controllers;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    EfuseId("efuseId"),
    PublicKeyPem("publicKeyPem"),
    Model("model"),
    Type("type"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    LastSeenAt("lastSeenAt"),
    LastSyncAt("lastSyncAt"),
    Version("version"),
    Metadata("metadata"),
    CommandManifest("commandManifest"),
    ControllerGroupId("controllerGroupId"),
    TariffPlanId("tariffPlanId"),
    PaymentPointId("paymentPointId"),
    ShortCode("shortCode"),
    ControllerSettingsId("controllerSettingsId");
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
            case "name": return Name;
            case "efuseId": return EfuseId;
            case "publicKeyPem": return PublicKeyPem;
            case "model": return Model;
            case "type": return Type;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "lastSeenAt": return LastSeenAt;
            case "lastSyncAt": return LastSyncAt;
            case "version": return Version;
            case "metadata": return Metadata;
            case "commandManifest": return CommandManifest;
            case "controllerGroupId": return ControllerGroupId;
            case "tariffPlanId": return TariffPlanId;
            case "paymentPointId": return PaymentPointId;
            case "shortCode": return ShortCode;
            case "controllerSettingsId": return ControllerSettingsId;
            default: return null;
        }
    }
}
