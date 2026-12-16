package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.messages;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MessagesGetResponseItemsReplyToMessageOutboundSenderType implements ValuedEnum {
    AI_ASSISTANT("AI_ASSISTANT"),
    USER("USER"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    MessagesGetResponseItemsReplyToMessageOutboundSenderType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MessagesGetResponseItemsReplyToMessageOutboundSenderType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "AI_ASSISTANT": return AI_ASSISTANT;
            case "USER": return USER;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
