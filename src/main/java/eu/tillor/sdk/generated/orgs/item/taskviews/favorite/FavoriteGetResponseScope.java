package eu.tillor.sdk.generated.orgs.item.taskviews.favorite;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FavoriteGetResponseScope implements ValuedEnum {
    ORGANIZATION("ORGANIZATION"),
    PERSONAL("PERSONAL");
    public final String value;
    FavoriteGetResponseScope(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FavoriteGetResponseScope forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ORGANIZATION": return ORGANIZATION;
            case "PERSONAL": return PERSONAL;
            default: return null;
        }
    }
}
