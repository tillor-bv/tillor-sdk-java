package eu.tillor.sdk.generated.orgs.item.terraintypes.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TerrainTypesPutRequestBodyColor implements ValuedEnum {
    Blue("blue"),
    Sky("sky"),
    Cyan("cyan"),
    Teal("teal"),
    Emerald("emerald"),
    Green("green"),
    Lime("lime"),
    Yellow("yellow"),
    Amber("amber"),
    Orange("orange"),
    Red("red"),
    Rose("rose"),
    Pink("pink"),
    Fuchsia("fuchsia"),
    Purple("purple"),
    Violet("violet"),
    Indigo("indigo"),
    Slate("slate"),
    Gray("gray"),
    Stone("stone");
    public final String value;
    TerrainTypesPutRequestBodyColor(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TerrainTypesPutRequestBodyColor forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "blue": return Blue;
            case "sky": return Sky;
            case "cyan": return Cyan;
            case "teal": return Teal;
            case "emerald": return Emerald;
            case "green": return Green;
            case "lime": return Lime;
            case "yellow": return Yellow;
            case "amber": return Amber;
            case "orange": return Orange;
            case "red": return Red;
            case "rose": return Rose;
            case "pink": return Pink;
            case "fuchsia": return Fuchsia;
            case "purple": return Purple;
            case "violet": return Violet;
            case "indigo": return Indigo;
            case "slate": return Slate;
            case "gray": return Gray;
            case "stone": return Stone;
            default: return null;
        }
    }
}
