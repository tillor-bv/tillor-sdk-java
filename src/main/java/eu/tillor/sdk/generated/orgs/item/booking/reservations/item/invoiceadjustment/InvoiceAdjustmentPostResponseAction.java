package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.invoiceadjustment;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum InvoiceAdjustmentPostResponseAction implements ValuedEnum {
    Debit("debit"),
    Credit("credit"),
    UpdateDraft("updateDraft");
    public final String value;
    InvoiceAdjustmentPostResponseAction(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static InvoiceAdjustmentPostResponseAction forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "debit": return Debit;
            case "credit": return Credit;
            case "updateDraft": return UpdateDraft;
            default: return null;
        }
    }
}
