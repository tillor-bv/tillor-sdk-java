package eu.tillor.sdk.generated.orgs.item.accesslogs.item.camerasnapshot;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CameraSnapshotGetResponseMember4Status implements ValuedEnum {
    ConnectorUnavailable("connectorUnavailable"),
    LoginFailed("loginFailed"),
    NoCamera("noCamera"),
    NotConfigured("notConfigured"),
    NotFound("notFound");
    public final String value;
    CameraSnapshotGetResponseMember4Status(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CameraSnapshotGetResponseMember4Status forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "connectorUnavailable": return ConnectorUnavailable;
            case "loginFailed": return LoginFailed;
            case "noCamera": return NoCamera;
            case "notConfigured": return NotConfigured;
            case "notFound": return NotFound;
            default: return null;
        }
    }
}
