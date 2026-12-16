package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldReferenceConfigTarget implements ValuedEnum {
    ACCESS_METHOD("ACCESS_METHOD"),
    CONTACT("CONTACT"),
    CUSTOMER("CUSTOMER"),
    DOCUMENT("DOCUMENT"),
    INVOICE("INVOICE"),
    METER("METER"),
    METER_CABINET("METER_CABINET"),
    NFC_TAG("NFC_TAG"),
    OCCUPATION("OCCUPATION"),
    PAYMENT("PAYMENT"),
    PAYMENT_REPORT("PAYMENT_REPORT"),
    PRODUCT("PRODUCT"),
    RESERVATION("RESERVATION"),
    TASK("TASK"),
    TERRAIN("TERRAIN"),
    VOIP_CALL("VOIP_CALL");
    public final String value;
    CustomFieldReferenceConfigTarget(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldReferenceConfigTarget forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACCESS_METHOD": return ACCESS_METHOD;
            case "CONTACT": return CONTACT;
            case "CUSTOMER": return CUSTOMER;
            case "DOCUMENT": return DOCUMENT;
            case "INVOICE": return INVOICE;
            case "METER": return METER;
            case "METER_CABINET": return METER_CABINET;
            case "NFC_TAG": return NFC_TAG;
            case "OCCUPATION": return OCCUPATION;
            case "PAYMENT": return PAYMENT;
            case "PAYMENT_REPORT": return PAYMENT_REPORT;
            case "PRODUCT": return PRODUCT;
            case "RESERVATION": return RESERVATION;
            case "TASK": return TASK;
            case "TERRAIN": return TERRAIN;
            case "VOIP_CALL": return VOIP_CALL;
            default: return null;
        }
    }
}
