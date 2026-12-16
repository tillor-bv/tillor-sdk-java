package eu.tillor.sdk.generated.orgs.item.realtime.subscribe;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetChannelQueryParameterType implements ValuedEnum {
    Events("events"),
    ControllerLogs("controller-logs"),
    ControllerIo("controller-io");
    public final String value;
    GetChannelQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetChannelQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "events": return Events;
            case "controller-logs": return ControllerLogs;
            case "controller-io": return ControllerIo;
            default: return null;
        }
    }
}
