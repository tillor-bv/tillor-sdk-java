package eu.tillor.sdk.generated.orgs.item.thermostats;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    DevEui("devEui"),
    TerrainId("terrainId"),
    LoraApplicationId("loraApplicationId"),
    LastSeenAt("lastSeenAt"),
    Temperature("temperature"),
    TargetTemperature("targetTemperature"),
    Humidity("humidity"),
    SystemOn("systemOn"),
    Mode("mode"),
    ControlStatus("controlStatus"),
    FanMode("fanMode"),
    SerialNumber("serialNumber"),
    HardwareVersion("hardwareVersion"),
    FirmwareVersion("firmwareVersion"),
    LorawanClass("lorawanClass"),
    FanStatus("fanStatus"),
    PlanEvent("planEvent"),
    Relays("relays"),
    Wiring("wiring"),
    Supported("supported"),
    TemperatureAlarm("temperatureAlarm"),
    TemperatureAlarmAt("temperatureAlarmAt"),
    TemperatureSensorError("temperatureSensorError"),
    HumiditySensorError("humiditySensorError"),
    LastDownlinkAt("lastDownlinkAt"),
    HeardDownlinkFrame("heardDownlinkFrame"),
    HeardDownlinkFrameAt("heardDownlinkFrameAt"),
    DownlinkSettledAt("downlinkSettledAt"),
    Rssi("rssi"),
    Snr("snr"),
    Sf("sf"),
    SignalQuality("signalQuality"),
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
            case "name": return Name;
            case "devEui": return DevEui;
            case "terrainId": return TerrainId;
            case "loraApplicationId": return LoraApplicationId;
            case "lastSeenAt": return LastSeenAt;
            case "temperature": return Temperature;
            case "targetTemperature": return TargetTemperature;
            case "humidity": return Humidity;
            case "systemOn": return SystemOn;
            case "mode": return Mode;
            case "controlStatus": return ControlStatus;
            case "fanMode": return FanMode;
            case "serialNumber": return SerialNumber;
            case "hardwareVersion": return HardwareVersion;
            case "firmwareVersion": return FirmwareVersion;
            case "lorawanClass": return LorawanClass;
            case "fanStatus": return FanStatus;
            case "planEvent": return PlanEvent;
            case "relays": return Relays;
            case "wiring": return Wiring;
            case "supported": return Supported;
            case "temperatureAlarm": return TemperatureAlarm;
            case "temperatureAlarmAt": return TemperatureAlarmAt;
            case "temperatureSensorError": return TemperatureSensorError;
            case "humiditySensorError": return HumiditySensorError;
            case "lastDownlinkAt": return LastDownlinkAt;
            case "heardDownlinkFrame": return HeardDownlinkFrame;
            case "heardDownlinkFrameAt": return HeardDownlinkFrameAt;
            case "downlinkSettledAt": return DownlinkSettledAt;
            case "rssi": return Rssi;
            case "snr": return Snr;
            case "sf": return Sf;
            case "signalQuality": return SignalQuality;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
