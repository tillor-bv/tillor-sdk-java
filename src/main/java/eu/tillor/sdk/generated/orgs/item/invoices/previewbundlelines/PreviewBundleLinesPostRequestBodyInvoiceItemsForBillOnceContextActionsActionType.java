package eu.tillor.sdk.generated.orgs.item.invoices.previewbundlelines;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType implements ValuedEnum {
    TOP_UP_NFC_TAG("TOP_UP_NFC_TAG"),
    PERIOD("PERIOD"),
    EXTEND_ACCESS_METHOD("EXTEND_ACCESS_METHOD"),
    EXTEND_OCCUPATION_PERIOD("EXTEND_OCCUPATION_PERIOD"),
    PREVENT_BOOKING("PREVENT_BOOKING"),
    PRINT_THERMAL("PRINT_THERMAL"),
    PRINT_A4("PRINT_A4"),
    METER_CONSUMPTION("METER_CONSUMPTION"),
    REQUEST_CONTACT_DETAILS("REQUEST_CONTACT_DETAILS"),
    CREATE_ACCESS_METHOD("CREATE_ACCESS_METHOD"),
    SHOW_ALERT("SHOW_ALERT");
    public final String value;
    PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "TOP_UP_NFC_TAG": return TOP_UP_NFC_TAG;
            case "PERIOD": return PERIOD;
            case "EXTEND_ACCESS_METHOD": return EXTEND_ACCESS_METHOD;
            case "EXTEND_OCCUPATION_PERIOD": return EXTEND_OCCUPATION_PERIOD;
            case "PREVENT_BOOKING": return PREVENT_BOOKING;
            case "PRINT_THERMAL": return PRINT_THERMAL;
            case "PRINT_A4": return PRINT_A4;
            case "METER_CONSUMPTION": return METER_CONSUMPTION;
            case "REQUEST_CONTACT_DETAILS": return REQUEST_CONTACT_DETAILS;
            case "CREATE_ACCESS_METHOD": return CREATE_ACCESS_METHOD;
            case "SHOW_ALERT": return SHOW_ALERT;
            default: return null;
        }
    }
}
