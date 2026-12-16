package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum NfcTagTransactionWithControllerAndNfcTagActorType implements ValuedEnum {
    APP("APP"),
    CONTROLLER("CONTROLLER"),
    SYSTEM("SYSTEM"),
    USER("USER");
    public final String value;
    NfcTagTransactionWithControllerAndNfcTagActorType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static NfcTagTransactionWithControllerAndNfcTagActorType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "APP": return APP;
            case "CONTROLLER": return CONTROLLER;
            case "SYSTEM": return SYSTEM;
            case "USER": return USER;
            default: return null;
        }
    }
}
