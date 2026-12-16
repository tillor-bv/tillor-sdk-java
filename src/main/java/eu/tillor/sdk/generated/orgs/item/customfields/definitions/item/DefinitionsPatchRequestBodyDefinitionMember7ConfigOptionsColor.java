package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPatchRequestBodyDefinitionMember7ConfigOptionsColor implements ValuedEnum {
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
    Stone("stone"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    DefinitionsPatchRequestBodyDefinitionMember7ConfigOptionsColor(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPatchRequestBodyDefinitionMember7ConfigOptionsColor forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
