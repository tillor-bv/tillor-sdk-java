package eu.tillor.sdk.generated.orgs.item.nfctagtransactions;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    TransactionId("transactionId"),
    NfcTagId("nfcTagId"),
    ActorType("actorType"),
    ActorId("actorId"),
    ControllerId("controllerId"),
    ReasonTranslationKey("reasonTranslationKey"),
    ReasonTranslationData("reasonTranslationData"),
    Description("description"),
    Amount("amount"),
    Origin("origin"),
    Medium("medium"),
    Status("status"),
    CancelReason("cancelReason"),
    ProjectedBalance("projectedBalance"),
    CardBalanceBefore("cardBalanceBefore"),
    CardBalanceAfter("cardBalanceAfter"),
    OccurredAt("occurredAt"),
    SyncedAt("syncedAt"),
    ConfirmedAt("confirmedAt"),
    ExpiresAt("expiresAt"),
    ControllerSequence("controllerSequence"),
    TapId("tapId"),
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
            case "transactionId": return TransactionId;
            case "nfcTagId": return NfcTagId;
            case "actorType": return ActorType;
            case "actorId": return ActorId;
            case "controllerId": return ControllerId;
            case "reasonTranslationKey": return ReasonTranslationKey;
            case "reasonTranslationData": return ReasonTranslationData;
            case "description": return Description;
            case "amount": return Amount;
            case "origin": return Origin;
            case "medium": return Medium;
            case "status": return Status;
            case "cancelReason": return CancelReason;
            case "projectedBalance": return ProjectedBalance;
            case "cardBalanceBefore": return CardBalanceBefore;
            case "cardBalanceAfter": return CardBalanceAfter;
            case "occurredAt": return OccurredAt;
            case "syncedAt": return SyncedAt;
            case "confirmedAt": return ConfirmedAt;
            case "expiresAt": return ExpiresAt;
            case "controllerSequence": return ControllerSequence;
            case "tapId": return TapId;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            default: return null;
        }
    }
}
