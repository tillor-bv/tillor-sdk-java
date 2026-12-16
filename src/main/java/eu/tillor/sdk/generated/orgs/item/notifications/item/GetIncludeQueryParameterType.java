package eu.tillor.sdk.generated.orgs.item.notifications.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Customer("customer"),
    Invoice("invoice"),
    Payment("payment"),
    TriggeredByUser("triggeredByUser"),
    EmailDeliveries("emailDeliveries"),
    SmsDeliveries("smsDeliveries"),
    PostDeliveries("postDeliveries"),
    WhatsappDeliveries("whatsappDeliveries"),
    PushDeliveries("pushDeliveries"),
    VoiceDeliveries("voiceDeliveries");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "customer": return Customer;
            case "invoice": return Invoice;
            case "payment": return Payment;
            case "triggeredByUser": return TriggeredByUser;
            case "emailDeliveries": return EmailDeliveries;
            case "smsDeliveries": return SmsDeliveries;
            case "postDeliveries": return PostDeliveries;
            case "whatsappDeliveries": return WhatsappDeliveries;
            case "pushDeliveries": return PushDeliveries;
            case "voiceDeliveries": return VoiceDeliveries;
            default: return null;
        }
    }
}
