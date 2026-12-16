package eu.tillor.sdk.generated.orgs.item.accesspointstateevents;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    AccessPointId("accessPointId"),
    State("state"),
    Source("source"),
    Metadata("metadata"),
    CreatedAt("createdAt");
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
            case "accessPointId": return AccessPointId;
            case "state": return State;
            case "source": return Source;
            case "metadata": return Metadata;
            case "createdAt": return CreatedAt;
            default: return null;
        }
    }
}
