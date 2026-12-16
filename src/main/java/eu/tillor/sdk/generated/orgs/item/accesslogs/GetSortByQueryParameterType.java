package eu.tillor.sdk.generated.orgs.item.accesslogs;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    CustomerId("customerId"),
    Value("value"),
    AccessMethodType("accessMethodType"),
    AccessMethodStatus("accessMethodStatus"),
    Status("status"),
    AccessMethodId("accessMethodId"),
    AccessPointId("accessPointId"),
    MatchedLprEntryId("matchedLprEntryId"),
    ExternalUuid("externalUuid"),
    Metadata("metadata"),
    SecondReadingOutcome("secondReadingOutcome"),
    SecondReadingPlate("secondReadingPlate"),
    SecondReadingAt("secondReadingAt"),
    SecondReading("secondReading"),
    CreatedAt("createdAt"),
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
            case "customerId": return CustomerId;
            case "value": return Value;
            case "accessMethodType": return AccessMethodType;
            case "accessMethodStatus": return AccessMethodStatus;
            case "status": return Status;
            case "accessMethodId": return AccessMethodId;
            case "accessPointId": return AccessPointId;
            case "matchedLprEntryId": return MatchedLprEntryId;
            case "externalUuid": return ExternalUuid;
            case "metadata": return Metadata;
            case "secondReadingOutcome": return SecondReadingOutcome;
            case "secondReadingPlate": return SecondReadingPlate;
            case "secondReadingAt": return SecondReadingAt;
            case "secondReading": return SecondReading;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
