package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AttachmentWithRelationsEventLogActorKind implements ValuedEnum {
    API_KEY("API_KEY"),
    ASSISTANT("ASSISTANT"),
    AUTOMATION("AUTOMATION"),
    CONNECTOR("CONNECTOR"),
    OAUTH_CLIENT("OAUTH_CLIENT"),
    SYSTEM("SYSTEM"),
    USER("USER"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    AttachmentWithRelationsEventLogActorKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AttachmentWithRelationsEventLogActorKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "API_KEY": return API_KEY;
            case "ASSISTANT": return ASSISTANT;
            case "AUTOMATION": return AUTOMATION;
            case "CONNECTOR": return CONNECTOR;
            case "OAUTH_CLIENT": return OAUTH_CLIENT;
            case "SYSTEM": return SYSTEM;
            case "USER": return USER;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
