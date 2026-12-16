package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetAllTasksViewDefinitionLanesColor implements ValuedEnum {
    Amber("amber"),
    Blue("blue"),
    Cyan("cyan"),
    Emerald("emerald"),
    Fuchsia("fuchsia"),
    Gray("gray"),
    Green("green"),
    Indigo("indigo"),
    Lime("lime"),
    Orange("orange"),
    Pink("pink"),
    Purple("purple"),
    Red("red"),
    Rose("rose"),
    Sky("sky"),
    Slate("slate"),
    Stone("stone"),
    Teal("teal"),
    Violet("violet"),
    Yellow("yellow"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    GetAllTasksViewDefinitionLanesColor(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetAllTasksViewDefinitionLanesColor forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "amber": return Amber;
            case "blue": return Blue;
            case "cyan": return Cyan;
            case "emerald": return Emerald;
            case "fuchsia": return Fuchsia;
            case "gray": return Gray;
            case "green": return Green;
            case "indigo": return Indigo;
            case "lime": return Lime;
            case "orange": return Orange;
            case "pink": return Pink;
            case "purple": return Purple;
            case "red": return Red;
            case "rose": return Rose;
            case "sky": return Sky;
            case "slate": return Slate;
            case "stone": return Stone;
            case "teal": return Teal;
            case "violet": return Violet;
            case "yellow": return Yellow;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
