package eu.tillor.sdk.generated.orgs.item.invoices;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    DisplayId("displayId"),
    Status("status"),
    Type("type"),
    PaymentStatus("paymentStatus"),
    InvoiceDate("invoiceDate"),
    DueDate("dueDate"),
    PaidDate("paidDate"),
    AmountSubtotal("amountSubtotal"),
    AmountTax("amountTax"),
    AmountPaid("amountPaid"),
    AmountTotal("amountTotal"),
    AmountOutstanding("amountOutstanding"),
    Note("note"),
    InternalNote("internalNote"),
    Currency("currency"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    CustomerId("customerId"),
    StructuredCommunication("structuredCommunication"),
    OriginalDisplayId("originalDisplayId"),
    ReversedFromInvoiceId("reversedFromInvoiceId"),
    BookedById("bookedById"),
    MandateId("mandateId"),
    MandateCollectionScheduledAt("mandateCollectionScheduledAt"),
    ExcludeFromAutomatedReminders("excludeFromAutomatedReminders"),
    ExcludeFromAutomatedRemindersUntil("excludeFromAutomatedRemindersUntil"),
    PeppolProvider("peppolProvider"),
    PeppolDocumentId("peppolDocumentId"),
    PeppolUblFolder("peppolUblFolder"),
    PeppolUblKey("peppolUblKey");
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
            case "type": return Type;
            case "paymentStatus": return PaymentStatus;
            case "invoiceDate": return InvoiceDate;
            case "dueDate": return DueDate;
            case "paidDate": return PaidDate;
            case "amountSubtotal": return AmountSubtotal;
            case "amountTax": return AmountTax;
            case "amountPaid": return AmountPaid;
            case "amountTotal": return AmountTotal;
            case "amountOutstanding": return AmountOutstanding;
            case "note": return Note;
            case "internalNote": return InternalNote;
            case "currency": return Currency;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "customerId": return CustomerId;
            case "structuredCommunication": return StructuredCommunication;
            case "originalDisplayId": return OriginalDisplayId;
            case "reversedFromInvoiceId": return ReversedFromInvoiceId;
            case "bookedById": return BookedById;
            case "mandateId": return MandateId;
            case "mandateCollectionScheduledAt": return MandateCollectionScheduledAt;
            case "excludeFromAutomatedReminders": return ExcludeFromAutomatedReminders;
            case "excludeFromAutomatedRemindersUntil": return ExcludeFromAutomatedRemindersUntil;
            case "peppolProvider": return PeppolProvider;
            case "peppolDocumentId": return PeppolDocumentId;
            case "peppolUblFolder": return PeppolUblFolder;
            case "peppolUblKey": return PeppolUblKey;
            default: return null;
        }
    }
}
