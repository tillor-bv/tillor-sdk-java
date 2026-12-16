package eu.tillor.sdk.generated.orgs.item.automations.steprequests;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum StepRequestsPostRequestBodyKind implements ValuedEnum {
    Trigger("trigger"),
    Condition("condition"),
    Action("action"),
    Other("other");
    public final String value;
    StepRequestsPostRequestBodyKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static StepRequestsPostRequestBodyKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "trigger": return Trigger;
            case "condition": return Condition;
            case "action": return Action;
            case "other": return Other;
            default: return null;
        }
    }
}
