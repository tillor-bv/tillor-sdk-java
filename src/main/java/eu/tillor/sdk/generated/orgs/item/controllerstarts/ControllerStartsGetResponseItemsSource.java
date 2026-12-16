package eu.tillor.sdk.generated.orgs.item.controllerstarts;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ControllerStartsGetResponseItemsSource implements ValuedEnum {
    NFC("NFC"),
    QR("QR");
    public final String value;
    ControllerStartsGetResponseItemsSource(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ControllerStartsGetResponseItemsSource forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "NFC": return NFC;
            case "QR": return QR;
            default: return null;
        }
    }
}
