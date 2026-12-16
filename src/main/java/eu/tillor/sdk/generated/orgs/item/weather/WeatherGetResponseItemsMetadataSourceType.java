package eu.tillor.sdk.generated.orgs.item.weather;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WeatherGetResponseItemsMetadataSourceType implements ValuedEnum {
    Archived("archived"),
    Fresh("fresh");
    public final String value;
    WeatherGetResponseItemsMetadataSourceType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WeatherGetResponseItemsMetadataSourceType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "archived": return Archived;
            case "fresh": return Fresh;
            default: return null;
        }
    }
}
