package eu.tillor.sdk.generated.orgs.item.identitydocumentscans;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Provider("provider"),
    DocumentKind("documentKind"),
    FileCount("fileCount"),
    CustomerId("customerId"),
    ContactId("contactId"),
    MatchingCustomerId("matchingCustomerId"),
    MatchingByPersonalNumber("matchingByPersonalNumber"),
    CreatedAt("createdAt");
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
            case "provider": return Provider;
            case "documentKind": return DocumentKind;
            case "fileCount": return FileCount;
            case "customerId": return CustomerId;
            case "contactId": return ContactId;
            case "matchingCustomerId": return MatchingCustomerId;
            case "matchingByPersonalNumber": return MatchingByPersonalNumber;
            case "createdAt": return CreatedAt;
            default: return null;
        }
    }
}
