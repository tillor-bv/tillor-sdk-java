package eu.tillor.sdk.generated.orgs.item.mandateagreements;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MandateAgreementsPostRequestBodyDelivery implements ValuedEnum {
    Email("email"),
    Device("device");
    public final String value;
    MandateAgreementsPostRequestBodyDelivery(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MandateAgreementsPostRequestBodyDelivery forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "email": return Email;
            case "device": return Device;
            default: return null;
        }
    }
}
