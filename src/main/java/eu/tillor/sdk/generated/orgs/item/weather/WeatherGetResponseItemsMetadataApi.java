package eu.tillor.sdk.generated.orgs.item.weather;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WeatherGetResponseItemsMetadataApi implements ValuedEnum {
    Archive("archive"),
    Forecast("forecast");
    public final String value;
    WeatherGetResponseItemsMetadataApi(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WeatherGetResponseItemsMetadataApi forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "archive": return Archive;
            case "forecast": return Forecast;
            default: return null;
        }
    }
}
