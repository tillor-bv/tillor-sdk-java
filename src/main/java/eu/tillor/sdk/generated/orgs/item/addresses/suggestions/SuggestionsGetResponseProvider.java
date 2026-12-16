package eu.tillor.sdk.generated.orgs.item.addresses.suggestions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SuggestionsGetResponseProvider implements ValuedEnum {
    Photon("photon"),
    Geoapify("geoapify");
    public final String value;
    SuggestionsGetResponseProvider(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SuggestionsGetResponseProvider forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "photon": return Photon;
            case "geoapify": return Geoapify;
            default: return null;
        }
    }
}
