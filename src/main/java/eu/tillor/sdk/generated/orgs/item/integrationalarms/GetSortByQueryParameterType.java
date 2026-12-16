package eu.tillor.sdk.generated.orgs.item.integrationalarms;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    ExternalId("externalId"),
    Message("message"),
    StartedAt("startedAt"),
    ResolvedAt("resolvedAt"),
    Metadata("metadata"),
    MeterId("meterId"),
    IcyControllerId("icyControllerId"),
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
            case "externalId": return ExternalId;
            case "message": return Message;
            case "startedAt": return StartedAt;
            case "resolvedAt": return ResolvedAt;
            case "metadata": return Metadata;
            case "meterId": return MeterId;
            case "icyControllerId": return IcyControllerId;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
