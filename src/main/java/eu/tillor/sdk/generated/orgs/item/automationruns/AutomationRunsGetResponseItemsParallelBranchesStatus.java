package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum AutomationRunsGetResponseItemsParallelBranchesStatus implements ValuedEnum {
    CANCELED("CANCELED"),
    COMPLETED("COMPLETED"),
    FAILED("FAILED"),
    RUNNING("RUNNING"),
    WAITING("WAITING");
    public final String value;
    AutomationRunsGetResponseItemsParallelBranchesStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static AutomationRunsGetResponseItemsParallelBranchesStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "CANCELED": return CANCELED;
            case "COMPLETED": return COMPLETED;
            case "FAILED": return FAILED;
            case "RUNNING": return RUNNING;
            case "WAITING": return WAITING;
            default: return null;
        }
    }
}
