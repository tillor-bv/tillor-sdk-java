package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device.checkout;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CheckoutPostRequestBodyMethod implements ValuedEnum {
    UNKNOWN("UNKNOWN"),
    ACH("ACH"),
    APPLE_PAY("APPLE_PAY"),
    BACS("BACS"),
    BANCONTACT("BANCONTACT"),
    BANK_TRANSFER("BANK_TRANSFER"),
    PONTO_BANK_TRANSFER("PONTO_BANK_TRANSFER"),
    ENABLE_BANKING_BANK_TRANSFER("ENABLE_BANKING_BANK_TRANSFER"),
    INTERNAL_TRANSFER("INTERNAL_TRANSFER"),
    CASH("CASH"),
    CREDITCARD("CREDITCARD"),
    EPS("EPS"),
    GIFT_CARD("GIFT_CARD"),
    GIROPAY("GIROPAY"),
    GOOGLE_PAY("GOOGLE_PAY"),
    IDEAL("IDEAL"),
    KLARNA("KLARNA"),
    MASTERCARD("MASTERCARD"),
    MEASTRO("MEASTRO"),
    PAYPAL("PAYPAL"),
    POINT_OF_SALE("POINT_OF_SALE"),
    SEPA("SEPA"),
    SOFORT("SOFORT"),
    SWIFT("SWIFT"),
    VISA("VISA"),
    VPAY("VPAY"),
    VOUCHER("VOUCHER"),
    PAY_BY_BANK("PAY_BY_BANK"),
    AMERICAN_EXPRESS("AMERICAN_EXPRESS"),
    CARTA_SI("CARTA_SI"),
    CARTE_BLEUE("CARTE_BLEUE"),
    DANKORT("DANKORT"),
    DINERS_CLUB("DINERS_CLUB"),
    DISCOVER("DISCOVER"),
    JCB("JCB"),
    LASER("LASER"),
    UNIONPAY("UNIONPAY"),
    ALMA("ALMA"),
    BANCOMATPAY("BANCOMATPAY"),
    BILLIE("BILLIE"),
    BILLINK("BILLINK"),
    BLIK("BLIK"),
    RIVERTY("RIVERTY"),
    SATISPAY("SATISPAY"),
    SWISH("SWISH"),
    TRUSTLY("TRUSTLY"),
    TWINT("TWINT"),
    MBWAY("MBWAY"),
    MULTIBANCO("MULTIBANCO"),
    PAYCONIQ("PAYCONIQ"),
    BIZUM("BIZUM"),
    KLARNA_SLICE_IT("KLARNA_SLICE_IT"),
    MOBILEPAY("MOBILEPAY"),
    VIPPS("VIPPS"),
    WERO("WERO"),
    PAYSAFECARD("PAYSAFECARD"),
    PRZELEWY24("PRZELEWY24"),
    CARTES_BANCAIRES("CARTES_BANCAIRES"),
    OTHERS("OTHERS");
    public final String value;
    CheckoutPostRequestBodyMethod(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CheckoutPostRequestBodyMethod forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "UNKNOWN": return UNKNOWN;
            case "ACH": return ACH;
            case "APPLE_PAY": return APPLE_PAY;
            case "BACS": return BACS;
            case "BANCONTACT": return BANCONTACT;
            case "BANK_TRANSFER": return BANK_TRANSFER;
            case "PONTO_BANK_TRANSFER": return PONTO_BANK_TRANSFER;
            case "ENABLE_BANKING_BANK_TRANSFER": return ENABLE_BANKING_BANK_TRANSFER;
            case "INTERNAL_TRANSFER": return INTERNAL_TRANSFER;
            case "CASH": return CASH;
            case "CREDITCARD": return CREDITCARD;
            case "EPS": return EPS;
            case "GIFT_CARD": return GIFT_CARD;
            case "GIROPAY": return GIROPAY;
            case "GOOGLE_PAY": return GOOGLE_PAY;
            case "IDEAL": return IDEAL;
            case "KLARNA": return KLARNA;
            case "MASTERCARD": return MASTERCARD;
            case "MEASTRO": return MEASTRO;
            case "PAYPAL": return PAYPAL;
            case "POINT_OF_SALE": return POINT_OF_SALE;
            case "SEPA": return SEPA;
            case "SOFORT": return SOFORT;
            case "SWIFT": return SWIFT;
            case "VISA": return VISA;
            case "VPAY": return VPAY;
            case "VOUCHER": return VOUCHER;
            case "PAY_BY_BANK": return PAY_BY_BANK;
            case "AMERICAN_EXPRESS": return AMERICAN_EXPRESS;
            case "CARTA_SI": return CARTA_SI;
            case "CARTE_BLEUE": return CARTE_BLEUE;
            case "DANKORT": return DANKORT;
            case "DINERS_CLUB": return DINERS_CLUB;
            case "DISCOVER": return DISCOVER;
            case "JCB": return JCB;
            case "LASER": return LASER;
            case "UNIONPAY": return UNIONPAY;
            case "ALMA": return ALMA;
            case "BANCOMATPAY": return BANCOMATPAY;
            case "BILLIE": return BILLIE;
            case "BILLINK": return BILLINK;
            case "BLIK": return BLIK;
            case "RIVERTY": return RIVERTY;
            case "SATISPAY": return SATISPAY;
            case "SWISH": return SWISH;
            case "TRUSTLY": return TRUSTLY;
            case "TWINT": return TWINT;
            case "MBWAY": return MBWAY;
            case "MULTIBANCO": return MULTIBANCO;
            case "PAYCONIQ": return PAYCONIQ;
            case "BIZUM": return BIZUM;
            case "KLARNA_SLICE_IT": return KLARNA_SLICE_IT;
            case "MOBILEPAY": return MOBILEPAY;
            case "VIPPS": return VIPPS;
            case "WERO": return WERO;
            case "PAYSAFECARD": return PAYSAFECARD;
            case "PRZELEWY24": return PRZELEWY24;
            case "CARTES_BANCAIRES": return CARTES_BANCAIRES;
            case "OTHERS": return OTHERS;
            default: return null;
        }
    }
}
