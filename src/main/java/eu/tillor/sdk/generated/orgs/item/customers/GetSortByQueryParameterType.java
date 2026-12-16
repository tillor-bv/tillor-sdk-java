package eu.tillor.sdk.generated.orgs.item.customers;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    DisplayId("displayId"),
    FirstName("firstName"),
    LastName("lastName"),
    Email("email"),
    Phone("phone"),
    Address("address"),
    City("city"),
    State("state"),
    ZipCode("zipCode"),
    Country("country"),
    VatNumber("vatNumber"),
    Notes("notes"),
    Birthday("birthday"),
    CustomerType("customerType"),
    Status("status"),
    Metadata("metadata"),
    CustomFields("customFields"),
    Locale("locale"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    ConsentToCommunications("consentToCommunications"),
    ConsentToMarketing("consentToMarketing");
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
            case "firstName": return FirstName;
            case "lastName": return LastName;
            case "email": return Email;
            case "phone": return Phone;
            case "address": return Address;
            case "city": return City;
            case "state": return State;
            case "zipCode": return ZipCode;
            case "country": return Country;
            case "vatNumber": return VatNumber;
            case "notes": return Notes;
            case "birthday": return Birthday;
            case "customerType": return CustomerType;
            case "status": return Status;
            case "metadata": return Metadata;
            case "customFields": return CustomFields;
            case "locale": return Locale;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "consentToCommunications": return ConsentToCommunications;
            case "consentToMarketing": return ConsentToMarketing;
            default: return null;
        }
    }
}
