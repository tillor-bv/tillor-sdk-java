package eu.tillor.sdk.generated.orgs.item.printqueue.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Invoice("invoice"),
    PaymentReport("paymentReport"),
    AccessMethod("accessMethod"),
    IdentityDocumentScan("identityDocumentScan"),
    Task("task"),
    Document("document");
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
            case "invoice": return Invoice;
            case "paymentReport": return PaymentReport;
            case "accessMethod": return AccessMethod;
            case "identityDocumentScan": return IdentityDocumentScan;
            case "task": return Task;
            case "document": return Document;
            default: return null;
        }
    }
}
