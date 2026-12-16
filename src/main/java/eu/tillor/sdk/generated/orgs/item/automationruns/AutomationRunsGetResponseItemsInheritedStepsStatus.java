package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AutomationRunsGetResponseItemsInheritedStepsStatus implements ValuedEnum {
    Done("done"),
    Failed("failed"),
    Waited("waited");
    public final String value;
    AutomationRunsGetResponseItemsInheritedStepsStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AutomationRunsGetResponseItemsInheritedStepsStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "done": return Done;
            case "failed": return Failed;
            case "waited": return Waited;
            default: return null;
        }
    }
}
