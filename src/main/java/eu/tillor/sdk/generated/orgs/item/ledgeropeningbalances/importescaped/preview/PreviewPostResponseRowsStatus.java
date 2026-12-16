package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.importescaped.preview;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PreviewPostResponseRowsStatus implements ValuedEnum {
    CREATE("CREATE"),
    CUSTOMER_NOT_FOUND("CUSTOMER_NOT_FOUND"),
    DUPLICATE("DUPLICATE"),
    UNCHANGED("UNCHANGED"),
    UPDATE("UPDATE");
    public final String value;
    PreviewPostResponseRowsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PreviewPostResponseRowsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CREATE": return CREATE;
            case "CUSTOMER_NOT_FOUND": return CUSTOMER_NOT_FOUND;
            case "DUPLICATE": return DUPLICATE;
            case "UNCHANGED": return UNCHANGED;
            case "UPDATE": return UPDATE;
            default: return null;
        }
    }
}
