package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDeviceConfigTheme implements ValuedEnum {
    Dark("dark"),
    Light("light"),
    System("system");
    public final String value;
    NativeDeviceConfigTheme(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDeviceConfigTheme forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "dark": return Dark;
            case "light": return Light;
            case "system": return System;
            default: return null;
        }
    }
}
