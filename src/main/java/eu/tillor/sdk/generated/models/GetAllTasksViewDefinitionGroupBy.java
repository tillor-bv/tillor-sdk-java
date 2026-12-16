package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetAllTasksViewDefinitionGroupBy implements ValuedEnum {
    ASSIGNEE("ASSIGNEE"),
    CUSTOMER("CUSTOMER"),
    DUE_DATE("DUE_DATE"),
    LABEL("LABEL"),
    MANUAL("MANUAL"),
    NONE("NONE"),
    PRIORITY("PRIORITY"),
    STATUS("STATUS");
    public final String value;
    GetAllTasksViewDefinitionGroupBy(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetAllTasksViewDefinitionGroupBy forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ASSIGNEE": return ASSIGNEE;
            case "CUSTOMER": return CUSTOMER;
            case "DUE_DATE": return DUE_DATE;
            case "LABEL": return LABEL;
            case "MANUAL": return MANUAL;
            case "NONE": return NONE;
            case "PRIORITY": return PRIORITY;
            case "STATUS": return STATUS;
            default: return null;
        }
    }
}
