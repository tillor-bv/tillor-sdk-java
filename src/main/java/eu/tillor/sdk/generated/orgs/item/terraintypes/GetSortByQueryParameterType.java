package eu.tillor.sdk.generated.orgs.item.terraintypes;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetSortByQueryParameterType implements ValuedEnum {
    Id("id"),
    Name("name"),
    Description("description"),
    Color("color"),
    CreatedAt("createdAt"),
    UpdatedAt("updatedAt"),
    BookableOnline("bookableOnline"),
    PublicDescription("publicDescription"),
    MaxPersons("maxPersons"),
    IncludedPersons("includedPersons"),
    BasePricePerNight("basePricePerNight"),
    PricePerAdultPerNight("pricePerAdultPerNight"),
    PricePerChildPerNight("pricePerChildPerNight"),
    PricePerAnimalPerNight("pricePerAnimalPerNight"),
    MinNights("minNights"),
    MaxNights("maxNights"),
    TaxPercentage("taxPercentage"),
    ImageUrls("imageUrls"),
    Amenities("amenities"),
    SortOrder("sortOrder");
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
            case "name": return Name;
            case "description": return Description;
            case "color": return Color;
            case "createdAt": return CreatedAt;
            case "updatedAt": return UpdatedAt;
            case "bookableOnline": return BookableOnline;
            case "publicDescription": return PublicDescription;
            case "maxPersons": return MaxPersons;
            case "includedPersons": return IncludedPersons;
            case "basePricePerNight": return BasePricePerNight;
            case "pricePerAdultPerNight": return PricePerAdultPerNight;
            case "pricePerChildPerNight": return PricePerChildPerNight;
            case "pricePerAnimalPerNight": return PricePerAnimalPerNight;
            case "minNights": return MinNights;
            case "maxNights": return MaxNights;
            case "taxPercentage": return TaxPercentage;
            case "imageUrls": return ImageUrls;
            case "amenities": return Amenities;
            case "sortOrder": return SortOrder;
            default: return null;
        }
    }
}
