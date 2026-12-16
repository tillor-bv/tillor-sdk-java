package eu.tillor.sdk.generated.orgs.item.scim;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ScimGetResponseGroupsKind implements ValuedEnum {
    Distribution("distribution"),
    MailSecurity("mailSecurity"),
    Microsoft365("microsoft365"),
    Security("security"),
    Unknown("unknown");
    public final String value;
    ScimGetResponseGroupsKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ScimGetResponseGroupsKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "distribution": return Distribution;
            case "mailSecurity": return MailSecurity;
            case "microsoft365": return Microsoft365;
            case "security": return Security;
            case "unknown": return Unknown;
            default: return null;
        }
    }
}
