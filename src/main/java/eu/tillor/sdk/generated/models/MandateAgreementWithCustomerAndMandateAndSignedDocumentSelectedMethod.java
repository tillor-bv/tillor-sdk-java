package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod implements ValuedEnum {
    ACH("ACH"),
    ALMA("ALMA"),
    AMERICAN_EXPRESS("AMERICAN_EXPRESS"),
    APPLE_PAY("APPLE_PAY"),
    BACS("BACS"),
    BANCOMATPAY("BANCOMATPAY"),
    BANCONTACT("BANCONTACT"),
    BANK_TRANSFER("BANK_TRANSFER"),
    BILLIE("BILLIE"),
    BILLINK("BILLINK"),
    BIZUM("BIZUM"),
    BLIK("BLIK"),
    CARTA_SI("CARTA_SI"),
    CARTES_BANCAIRES("CARTES_BANCAIRES"),
    CARTE_BLEUE("CARTE_BLEUE"),
    CASH("CASH"),
    CREDITCARD("CREDITCARD"),
    DANKORT("DANKORT"),
    DINERS_CLUB("DINERS_CLUB"),
    DISCOVER("DISCOVER"),
    ENABLE_BANKING_BANK_TRANSFER("ENABLE_BANKING_BANK_TRANSFER"),
    EPS("EPS"),
    GIFT_CARD("GIFT_CARD"),
    GIROPAY("GIROPAY"),
    GOOGLE_PAY("GOOGLE_PAY"),
    IDEAL("IDEAL"),
    INTERNAL_TRANSFER("INTERNAL_TRANSFER"),
    JCB("JCB"),
    KLARNA("KLARNA"),
    KLARNA_SLICE_IT("KLARNA_SLICE_IT"),
    LASER("LASER"),
    MASTERCARD("MASTERCARD"),
    MBWAY("MBWAY"),
    MEASTRO("MEASTRO"),
    MOBILEPAY("MOBILEPAY"),
    MULTIBANCO("MULTIBANCO"),
    OTHERS("OTHERS"),
    PAYCONIQ("PAYCONIQ"),
    PAYPAL("PAYPAL"),
    PAYSAFECARD("PAYSAFECARD"),
    PAY_BY_BANK("PAY_BY_BANK"),
    POINT_OF_SALE("POINT_OF_SALE"),
    PONTO_BANK_TRANSFER("PONTO_BANK_TRANSFER"),
    PRZELEWY24("PRZELEWY24"),
    RIVERTY("RIVERTY"),
    SATISPAY("SATISPAY"),
    SEPA("SEPA"),
    SOFORT("SOFORT"),
    SWIFT("SWIFT"),
    SWISH("SWISH"),
    TRUSTLY("TRUSTLY"),
    TWINT("TWINT"),
    UNIONPAY("UNIONPAY"),
    UNKNOWN("UNKNOWN"),
    VIPPS("VIPPS"),
    VISA("VISA"),
    VOUCHER("VOUCHER"),
    VPAY("VPAY"),
    WERO("WERO"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static MandateAgreementWithCustomerAndMandateAndSignedDocumentSelectedMethod forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACH": return ACH;
            case "ALMA": return ALMA;
            case "AMERICAN_EXPRESS": return AMERICAN_EXPRESS;
            case "APPLE_PAY": return APPLE_PAY;
            case "BACS": return BACS;
            case "BANCOMATPAY": return BANCOMATPAY;
            case "BANCONTACT": return BANCONTACT;
            case "BANK_TRANSFER": return BANK_TRANSFER;
            case "BILLIE": return BILLIE;
            case "BILLINK": return BILLINK;
            case "BIZUM": return BIZUM;
            case "BLIK": return BLIK;
            case "CARTA_SI": return CARTA_SI;
            case "CARTES_BANCAIRES": return CARTES_BANCAIRES;
            case "CARTE_BLEUE": return CARTE_BLEUE;
            case "CASH": return CASH;
            case "CREDITCARD": return CREDITCARD;
            case "DANKORT": return DANKORT;
            case "DINERS_CLUB": return DINERS_CLUB;
            case "DISCOVER": return DISCOVER;
            case "ENABLE_BANKING_BANK_TRANSFER": return ENABLE_BANKING_BANK_TRANSFER;
            case "EPS": return EPS;
            case "GIFT_CARD": return GIFT_CARD;
            case "GIROPAY": return GIROPAY;
            case "GOOGLE_PAY": return GOOGLE_PAY;
            case "IDEAL": return IDEAL;
            case "INTERNAL_TRANSFER": return INTERNAL_TRANSFER;
            case "JCB": return JCB;
            case "KLARNA": return KLARNA;
            case "KLARNA_SLICE_IT": return KLARNA_SLICE_IT;
            case "LASER": return LASER;
            case "MASTERCARD": return MASTERCARD;
            case "MBWAY": return MBWAY;
            case "MEASTRO": return MEASTRO;
            case "MOBILEPAY": return MOBILEPAY;
            case "MULTIBANCO": return MULTIBANCO;
            case "OTHERS": return OTHERS;
            case "PAYCONIQ": return PAYCONIQ;
            case "PAYPAL": return PAYPAL;
            case "PAYSAFECARD": return PAYSAFECARD;
            case "PAY_BY_BANK": return PAY_BY_BANK;
            case "POINT_OF_SALE": return POINT_OF_SALE;
            case "PONTO_BANK_TRANSFER": return PONTO_BANK_TRANSFER;
            case "PRZELEWY24": return PRZELEWY24;
            case "RIVERTY": return RIVERTY;
            case "SATISPAY": return SATISPAY;
            case "SEPA": return SEPA;
            case "SOFORT": return SOFORT;
            case "SWIFT": return SWIFT;
            case "SWISH": return SWISH;
            case "TRUSTLY": return TRUSTLY;
            case "TWINT": return TWINT;
            case "UNIONPAY": return UNIONPAY;
            case "UNKNOWN": return UNKNOWN;
            case "VIPPS": return VIPPS;
            case "VISA": return VISA;
            case "VOUCHER": return VOUCHER;
            case "VPAY": return VPAY;
            case "WERO": return WERO;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
