package eu.tillor.sdk.generated.orgs.item.calls;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    ExternalId("externalId"),
    To("to"),
    From("from"),
    State("state"),
    Direction("direction"),
    CustomerId("customerId"),
    ContactId("contactId"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    Duration("duration"),
    RecordingStatus("recordingStatus"),
    MaybeCallerName("maybeCallerName"),
    CurrentTranscriptionId("currentTranscriptionId");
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
            case "externalId": return ExternalId;
            case "to": return To;
            case "from": return From;
            case "state": return State;
            case "direction": return Direction;
            case "customerId": return CustomerId;
            case "contactId": return ContactId;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "duration": return Duration;
            case "recordingStatus": return RecordingStatus;
            case "maybeCallerName": return MaybeCallerName;
            case "currentTranscriptionId": return CurrentTranscriptionId;
            default: return null;
        }
    }
}
