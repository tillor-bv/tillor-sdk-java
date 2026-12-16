package eu.tillor.sdk.generated.orgs.item.customers.item.reservations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    DisplayId("displayId"),
    Status("status"),
    Note("note"),
    CheckIn("checkIn"),
    CheckOut("checkOut"),
    CheckedInAt("checkedInAt"),
    CheckedOutAt("checkedOutAt"),
    CanceledAt("canceledAt"),
    NumberOfToddlers("numberOfToddlers"),
    NumberOfChildren("numberOfChildren"),
    NumberOfAdults("numberOfAdults"),
    NumberOfAnimals("numberOfAnimals"),
    PaidUntil("paidUntil"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    PreferredTerrainId("preferredTerrainId"),
    CustomerId("customerId"),
    ReservationGroupId("reservationGroupId"),
    LicensePlates("licensePlates"),
    CustomFields("customFields"),
    AllowOnlinePayments("allowOnlinePayments"),
    SendConfirmationEmails("sendConfirmationEmails"),
    Source("source"),
    BookingReference("bookingReference"),
    HoldExpiresAt("holdExpiresAt"),
    BookingSnapshot("bookingSnapshot"),
    InvoiceId("invoiceId"),
    PendingPaymentMailSentAt("pendingPaymentMailSentAt"),
    BalanceReminderSentAt("balanceReminderSentAt"),
    ArrivalReminderSentAt("arrivalReminderSentAt"),
    CheckoutFollowUpSentAt("checkoutFollowUpSentAt");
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
            case "displayId": return DisplayId;
            case "status": return Status;
            case "note": return Note;
            case "checkIn": return CheckIn;
            case "checkOut": return CheckOut;
            case "checkedInAt": return CheckedInAt;
            case "checkedOutAt": return CheckedOutAt;
            case "canceledAt": return CanceledAt;
            case "numberOfToddlers": return NumberOfToddlers;
            case "numberOfChildren": return NumberOfChildren;
            case "numberOfAdults": return NumberOfAdults;
            case "numberOfAnimals": return NumberOfAnimals;
            case "paidUntil": return PaidUntil;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "preferredTerrainId": return PreferredTerrainId;
            case "customerId": return CustomerId;
            case "reservationGroupId": return ReservationGroupId;
            case "licensePlates": return LicensePlates;
            case "customFields": return CustomFields;
            case "allowOnlinePayments": return AllowOnlinePayments;
            case "sendConfirmationEmails": return SendConfirmationEmails;
            case "source": return Source;
            case "bookingReference": return BookingReference;
            case "holdExpiresAt": return HoldExpiresAt;
            case "bookingSnapshot": return BookingSnapshot;
            case "invoiceId": return InvoiceId;
            case "pendingPaymentMailSentAt": return PendingPaymentMailSentAt;
            case "balanceReminderSentAt": return BalanceReminderSentAt;
            case "arrivalReminderSentAt": return ArrivalReminderSentAt;
            case "checkoutFollowUpSentAt": return CheckoutFollowUpSentAt;
            default: return null;
        }
    }
}
