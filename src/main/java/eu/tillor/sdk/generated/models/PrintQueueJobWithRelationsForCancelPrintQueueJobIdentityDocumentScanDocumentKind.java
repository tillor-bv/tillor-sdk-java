package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PrintQueueJobWithRelationsForCancelPrintQueueJobIdentityDocumentScanDocumentKind implements ValuedEnum {
    BOARDING_PASS("BOARDING_PASS"),
    DRIVER_LICENSE("DRIVER_LICENSE"),
    ID_CARD("ID_CARD"),
    PASSPORT("PASSPORT"),
    PAYMENT_CARD("PAYMENT_CARD"),
    RESIDENCE_PERMIT("RESIDENCE_PERMIT"),
    TRAVEL_DOCUMENT("TRAVEL_DOCUMENT"),
    UNKNOWN("UNKNOWN"),
    VEHICLE_REGISTRATION("VEHICLE_REGISTRATION"),
    VISA("VISA");
    public final String value;
    PrintQueueJobWithRelationsForCancelPrintQueueJobIdentityDocumentScanDocumentKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PrintQueueJobWithRelationsForCancelPrintQueueJobIdentityDocumentScanDocumentKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "BOARDING_PASS": return BOARDING_PASS;
            case "DRIVER_LICENSE": return DRIVER_LICENSE;
            case "ID_CARD": return ID_CARD;
            case "PASSPORT": return PASSPORT;
            case "PAYMENT_CARD": return PAYMENT_CARD;
            case "RESIDENCE_PERMIT": return RESIDENCE_PERMIT;
            case "TRAVEL_DOCUMENT": return TRAVEL_DOCUMENT;
            case "UNKNOWN": return UNKNOWN;
            case "VEHICLE_REGISTRATION": return VEHICLE_REGISTRATION;
            case "VISA": return VISA;
            default: return null;
        }
    }
}
