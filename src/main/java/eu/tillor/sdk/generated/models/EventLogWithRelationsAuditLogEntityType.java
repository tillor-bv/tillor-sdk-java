package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EventLogWithRelationsAuditLogEntityType implements ValuedEnum {
    ACCESS_CONTROLLER("ACCESS_CONTROLLER"),
    ACCESS_METHOD("ACCESS_METHOD"),
    ACCESS_POINT("ACCESS_POINT"),
    API_KEY("API_KEY"),
    AUTOMATION("AUTOMATION"),
    BOOKING_CLOSURE("BOOKING_CLOSURE"),
    BOOKING_EXTRA("BOOKING_EXTRA"),
    BOOKING_PROMO_CODE("BOOKING_PROMO_CODE"),
    BOOKING_RATE("BOOKING_RATE"),
    COMMENT("COMMENT"),
    CONTACT("CONTACT"),
    CONTROLLER("CONTROLLER"),
    CONTROLLER_GROUP("CONTROLLER_GROUP"),
    CONTROLLER_PAYMENT_POINT("CONTROLLER_PAYMENT_POINT"),
    CONTROLLER_TARIFF_PLAN("CONTROLLER_TARIFF_PLAN"),
    CUSTOMER("CUSTOMER"),
    CUSTOMER_COMMUNICATION_SETTINGS("CUSTOMER_COMMUNICATION_SETTINGS"),
    CUSTOMER_INVOICING_SETTINGS("CUSTOMER_INVOICING_SETTINGS"),
    CUSTOMER_LEDGER_OPENING_BALANCE("CUSTOMER_LEDGER_OPENING_BALANCE"),
    CUSTOM_ENUM("CUSTOM_ENUM"),
    CUSTOM_FIELD_DEFINITION("CUSTOM_FIELD_DEFINITION"),
    DOCUMENT("DOCUMENT"),
    IDENTITY_DOCUMENT_SCAN("IDENTITY_DOCUMENT_SCAN"),
    INBOX_TAG("INBOX_TAG"),
    INTEGRATION_INSTALLATION("INTEGRATION_INSTALLATION"),
    INVOICE("INVOICE"),
    MANDATE("MANDATE"),
    METER("METER"),
    METER_CABINET("METER_CABINET"),
    METER_READING("METER_READING"),
    NATIVE_DEVICE("NATIVE_DEVICE"),
    NFC_TAG("NFC_TAG"),
    NFC_TAG_DISPLAY_NAME("NFC_TAG_DISPLAY_NAME"),
    OAUTH_CLIENT("OAUTH_CLIENT"),
    OAUTH_CONSENT("OAUTH_CONSENT"),
    OCCUPATION("OCCUPATION"),
    ORGANIZATION("ORGANIZATION"),
    ORGANIZATION_INVITATION("ORGANIZATION_INVITATION"),
    ORGANIZATION_MEMBERSHIP("ORGANIZATION_MEMBERSHIP"),
    ORGANIZATION_SETTINGS("ORGANIZATION_SETTINGS"),
    PAYMENT("PAYMENT"),
    PAYMENT_GROUP("PAYMENT_GROUP"),
    PRODUCT("PRODUCT"),
    RESERVATION("RESERVATION"),
    SIGNATURE_REQUEST("SIGNATURE_REQUEST"),
    STAFF_GROUP("STAFF_GROUP"),
    TASK("TASK"),
    TASK_LABEL("TASK_LABEL"),
    TASK_VIEW("TASK_VIEW"),
    TERRAIN("TERRAIN"),
    TERRAIN_TYPE("TERRAIN_TYPE"),
    THERMOSTAT("THERMOSTAT"),
    TILLIE_INSTRUCTION("TILLIE_INSTRUCTION"),
    TILLIE_KNOWLEDGE_SOURCE("TILLIE_KNOWLEDGE_SOURCE"),
    TILLIE_MCP_SERVER("TILLIE_MCP_SERVER"),
    WEBHOOK("WEBHOOK");
    public final String value;
    EventLogWithRelationsAuditLogEntityType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EventLogWithRelationsAuditLogEntityType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "ACCESS_CONTROLLER": return ACCESS_CONTROLLER;
            case "ACCESS_METHOD": return ACCESS_METHOD;
            case "ACCESS_POINT": return ACCESS_POINT;
            case "API_KEY": return API_KEY;
            case "AUTOMATION": return AUTOMATION;
            case "BOOKING_CLOSURE": return BOOKING_CLOSURE;
            case "BOOKING_EXTRA": return BOOKING_EXTRA;
            case "BOOKING_PROMO_CODE": return BOOKING_PROMO_CODE;
            case "BOOKING_RATE": return BOOKING_RATE;
            case "COMMENT": return COMMENT;
            case "CONTACT": return CONTACT;
            case "CONTROLLER": return CONTROLLER;
            case "CONTROLLER_GROUP": return CONTROLLER_GROUP;
            case "CONTROLLER_PAYMENT_POINT": return CONTROLLER_PAYMENT_POINT;
            case "CONTROLLER_TARIFF_PLAN": return CONTROLLER_TARIFF_PLAN;
            case "CUSTOMER": return CUSTOMER;
            case "CUSTOMER_COMMUNICATION_SETTINGS": return CUSTOMER_COMMUNICATION_SETTINGS;
            case "CUSTOMER_INVOICING_SETTINGS": return CUSTOMER_INVOICING_SETTINGS;
            case "CUSTOMER_LEDGER_OPENING_BALANCE": return CUSTOMER_LEDGER_OPENING_BALANCE;
            case "CUSTOM_ENUM": return CUSTOM_ENUM;
            case "CUSTOM_FIELD_DEFINITION": return CUSTOM_FIELD_DEFINITION;
            case "DOCUMENT": return DOCUMENT;
            case "IDENTITY_DOCUMENT_SCAN": return IDENTITY_DOCUMENT_SCAN;
            case "INBOX_TAG": return INBOX_TAG;
            case "INTEGRATION_INSTALLATION": return INTEGRATION_INSTALLATION;
            case "INVOICE": return INVOICE;
            case "MANDATE": return MANDATE;
            case "METER": return METER;
            case "METER_CABINET": return METER_CABINET;
            case "METER_READING": return METER_READING;
            case "NATIVE_DEVICE": return NATIVE_DEVICE;
            case "NFC_TAG": return NFC_TAG;
            case "NFC_TAG_DISPLAY_NAME": return NFC_TAG_DISPLAY_NAME;
            case "OAUTH_CLIENT": return OAUTH_CLIENT;
            case "OAUTH_CONSENT": return OAUTH_CONSENT;
            case "OCCUPATION": return OCCUPATION;
            case "ORGANIZATION": return ORGANIZATION;
            case "ORGANIZATION_INVITATION": return ORGANIZATION_INVITATION;
            case "ORGANIZATION_MEMBERSHIP": return ORGANIZATION_MEMBERSHIP;
            case "ORGANIZATION_SETTINGS": return ORGANIZATION_SETTINGS;
            case "PAYMENT": return PAYMENT;
            case "PAYMENT_GROUP": return PAYMENT_GROUP;
            case "PRODUCT": return PRODUCT;
            case "RESERVATION": return RESERVATION;
            case "SIGNATURE_REQUEST": return SIGNATURE_REQUEST;
            case "STAFF_GROUP": return STAFF_GROUP;
            case "TASK": return TASK;
            case "TASK_LABEL": return TASK_LABEL;
            case "TASK_VIEW": return TASK_VIEW;
            case "TERRAIN": return TERRAIN;
            case "TERRAIN_TYPE": return TERRAIN_TYPE;
            case "THERMOSTAT": return THERMOSTAT;
            case "TILLIE_INSTRUCTION": return TILLIE_INSTRUCTION;
            case "TILLIE_KNOWLEDGE_SOURCE": return TILLIE_KNOWLEDGE_SOURCE;
            case "TILLIE_MCP_SERVER": return TILLIE_MCP_SERVER;
            case "WEBHOOK": return WEBHOOK;
            default: return null;
        }
    }
}
