package eu.tillor.sdk.generated.orgs.item.nativedevices.item.command;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CommandPostRequestBodyCommand implements ValuedEnum {
    Identify("identify"),
    Reload("reload"),
    Update("update"),
    Wake("wake"),
    Sleep("sleep"),
    TestSleep("testSleep"),
    Reboot("reboot"),
    TestSound("testSound"),
    PlaySound("playSound"),
    Screenshot("screenshot"),
    NativeUpdate("nativeUpdate");
    public final String value;
    CommandPostRequestBodyCommand(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CommandPostRequestBodyCommand forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "identify": return Identify;
            case "reload": return Reload;
            case "update": return Update;
            case "wake": return Wake;
            case "sleep": return Sleep;
            case "testSleep": return TestSleep;
            case "reboot": return Reboot;
            case "testSound": return TestSound;
            case "playSound": return PlaySound;
            case "screenshot": return Screenshot;
            case "nativeUpdate": return NativeUpdate;
            default: return null;
        }
    }
}
