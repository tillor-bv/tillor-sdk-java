package eu.tillor.sdk.generated.orgs.item.automationruns;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    AutomationId("automationId"),
    Status("status"),
    EventKey("eventKey"),
    SubjectId("subjectId"),
    NextNodeId("nextNodeId"),
    Error("error"),
    ResumeAt("resumeAt"),
    ParentRunId("parentRunId"),
    LoopIndex("loopIndex"),
    WaitEventKeys("waitEventKeys"),
    WaitSubjectId("waitSubjectId"),
    TraceId("traceId"),
    TriggerRunId("triggerRunId"),
    WakeUpRunId("wakeUpRunId"),
    IdempotencyKey("idempotencyKey"),
    StartedAt("startedAt"),
    FinishedAt("finishedAt"),
    UpdatedAt("updatedAt");
    public final String value;
    GetSortByQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetSortByQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "id": return Id;
            case "automationId": return AutomationId;
            case "status": return Status;
            case "eventKey": return EventKey;
            case "subjectId": return SubjectId;
            case "nextNodeId": return NextNodeId;
            case "error": return Error;
            case "resumeAt": return ResumeAt;
            case "parentRunId": return ParentRunId;
            case "loopIndex": return LoopIndex;
            case "waitEventKeys": return WaitEventKeys;
            case "waitSubjectId": return WaitSubjectId;
            case "traceId": return TraceId;
            case "triggerRunId": return TriggerRunId;
            case "wakeUpRunId": return WakeUpRunId;
            case "idempotencyKey": return IdempotencyKey;
            case "startedAt": return StartedAt;
            case "finishedAt": return FinishedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
