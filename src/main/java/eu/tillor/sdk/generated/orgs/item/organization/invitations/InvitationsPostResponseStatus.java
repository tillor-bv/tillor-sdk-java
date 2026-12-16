package eu.tillor.sdk.generated.orgs.item.organization.invitations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InvitationsPostResponseStatus implements ValuedEnum {
    Added("added"),
    Invited("invited");
    public final String value;
    InvitationsPostResponseStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InvitationsPostResponseStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "added": return Added;
            case "invited": return Invited;
            default: return null;
        }
    }
}
