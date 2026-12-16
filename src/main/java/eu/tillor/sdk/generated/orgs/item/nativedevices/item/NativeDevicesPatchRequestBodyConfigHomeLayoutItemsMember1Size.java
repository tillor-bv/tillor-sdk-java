package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1Size implements ValuedEnum {
    Quarter("quarter"),
    Half("half"),
    ThreeQuarter("threeQuarter"),
    Full("full");
    public final String value;
    NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1Size(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NativeDevicesPatchRequestBodyConfigHomeLayoutItemsMember1Size forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "quarter": return Quarter;
            case "half": return Half;
            case "threeQuarter": return ThreeQuarter;
            case "full": return Full;
            default: return null;
        }
    }
}
