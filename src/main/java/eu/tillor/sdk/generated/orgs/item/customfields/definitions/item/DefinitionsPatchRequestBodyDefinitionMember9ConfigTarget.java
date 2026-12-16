package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget implements ValuedEnum {
    CUSTOMER("CUSTOMER"),
    TERRAIN("TERRAIN"),
    OCCUPATION("OCCUPATION"),
    METER("METER"),
    TASK("TASK"),
    INVOICE("INVOICE"),
    RESERVATION("RESERVATION"),
    PAYMENT_REPORT("PAYMENT_REPORT"),
    VOIP_CALL("VOIP_CALL"),
    CONTACT("CONTACT"),
    PRODUCT("PRODUCT"),
    METER_CABINET("METER_CABINET"),
    PAYMENT("PAYMENT"),
    DOCUMENT("DOCUMENT"),
    NFC_TAG("NFC_TAG"),
    ACCESS_METHOD("ACCESS_METHOD");
    public final String value;
    DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DefinitionsPatchRequestBodyDefinitionMember9ConfigTarget forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CUSTOMER": return CUSTOMER;
            case "TERRAIN": return TERRAIN;
            case "OCCUPATION": return OCCUPATION;
            case "METER": return METER;
            case "TASK": return TASK;
            case "INVOICE": return INVOICE;
            case "RESERVATION": return RESERVATION;
            case "PAYMENT_REPORT": return PAYMENT_REPORT;
            case "VOIP_CALL": return VOIP_CALL;
            case "CONTACT": return CONTACT;
            case "PRODUCT": return PRODUCT;
            case "METER_CABINET": return METER_CABINET;
            case "PAYMENT": return PAYMENT;
            case "DOCUMENT": return DOCUMENT;
            case "NFC_TAG": return NFC_TAG;
            case "ACCESS_METHOD": return ACCESS_METHOD;
            default: return null;
        }
    }
}
