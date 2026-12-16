package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PromoCodeDeleteResponseQuoteLinesKind implements ValuedEnum {
    Stay("stay"),
    Adults("adults"),
    Children("children"),
    Animals("animals"),
    Extra("extra"),
    TouristTax("touristTax"),
    Discount("discount");
    public final String value;
    PromoCodeDeleteResponseQuoteLinesKind(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PromoCodeDeleteResponseQuoteLinesKind forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "stay": return Stay;
            case "adults": return Adults;
            case "children": return Children;
            case "animals": return Animals;
            case "extra": return Extra;
            case "touristTax": return TouristTax;
            case "discount": return Discount;
            default: return null;
        }
    }
}
