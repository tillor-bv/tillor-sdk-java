package eu.tillor.sdk.generated.orgs.item.customers.item.reservations;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Customer("customer"),
    PreferredTerrain("preferredTerrain"),
    Occupations("occupations"),
    GuestSegments("guestSegments"),
    Extras("extras"),
    AccessMethods("accessMethods"),
    InvoiceItems("invoiceItems"),
    PromoCodeRedemption("promoCodeRedemption"),
    ReservationGroup("reservationGroup"),
    Comments("comments"),
    Tasks("tasks"),
    EventLogs("eventLogs"),
    AuditLogs("auditLogs"),
    Invoice("invoice");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "customer": return Customer;
            case "preferredTerrain": return PreferredTerrain;
            case "occupations": return Occupations;
            case "guestSegments": return GuestSegments;
            case "extras": return Extras;
            case "accessMethods": return AccessMethods;
            case "invoiceItems": return InvoiceItems;
            case "promoCodeRedemption": return PromoCodeRedemption;
            case "reservationGroup": return ReservationGroup;
            case "comments": return Comments;
            case "tasks": return Tasks;
            case "eventLogs": return EventLogs;
            case "auditLogs": return AuditLogs;
            case "invoice": return Invoice;
            default: return null;
        }
    }
}
