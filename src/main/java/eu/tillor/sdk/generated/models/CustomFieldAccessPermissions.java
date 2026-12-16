package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomFieldAccessPermissions implements ValuedEnum {
    AccessControlAccessPointOpenAlert("access-control:access-point-open:alert"),
    AccessControlExport("access-control:export"),
    AccessControlOperate("access-control:operate"),
    AccessControlRead("access-control:read"),
    AccessControlWrite("access-control:write"),
    AccountingSendToSoftware("accounting:send-to-software"),
    AuditLogsRead("audit-logs:read"),
    AutomationsRead("automations:read"),
    AutomationsWrite("automations:write"),
    BankTransactionsRead("bank-transactions:read"),
    BankTransactionsSync("bank-transactions:sync"),
    CallsRead("calls:read"),
    CallsRecordings("calls:recordings"),
    CallsWrite("calls:write"),
    CommentsRead("comments:read"),
    CommentsWrite("comments:write"),
    ConnectorSync("connector:sync"),
    ControllersLogs("controllers:logs"),
    ControllersOperate("controllers:operate"),
    ControllersRead("controllers:read"),
    ControllersWrite("controllers:write"),
    CustomFieldsManage("custom-fields:manage"),
    CustomersExport("customers:export"),
    CustomersRead("customers:read"),
    CustomersWrite("customers:write"),
    DisplaysSend("displays:send"),
    DocumentsRead("documents:read"),
    DocumentsWrite("documents:write"),
    IdentityDocumentScansRead("identity-document-scans:read"),
    IdentityDocumentScansWrite("identity-document-scans:write"),
    InboxMessagesEditAi("inbox:messages:edit-ai"),
    InboxMessagesManageOthers("inbox:messages:manage-others"),
    InboxNotifications("inbox:notifications"),
    InboxRead("inbox:read"),
    InboxWrite("inbox:write"),
    InvoicesBook("invoices:book"),
    InvoicesRead("invoices:read"),
    InvoicesSend("invoices:send"),
    InvoicesWrite("invoices:write"),
    InvoicingCorrect("invoicing:correct"),
    InvoicingManageOpeningBalances("invoicing:manage-opening-balances"),
    InvoicingOverrideLedgerBalance("invoicing:override-ledger-balance"),
    InvoicingSendPeppol("invoicing:send-peppol"),
    MetersAlarmsNotifications("meters:alarms:notifications"),
    MetersControl("meters:control"),
    MetersRead("meters:read"),
    MetersUpdate("meters:update"),
    MetersWrite("meters:write"),
    MqttRead("mqtt:read"),
    MqttWrite("mqtt:write"),
    NativeDevicesAlerts("native-devices:alerts"),
    NativeDevicesRead("native-devices:read"),
    NativeDevicesWrite("native-devices:write"),
    NfcTagTransactionsRead("nfc-tag-transactions:read"),
    NfcTagsPosCharge("nfc-tags:pos:charge"),
    NfcTagsPosProvision("nfc-tags:pos:provision"),
    NfcTagsPosTopUp("nfc-tags:pos:top-up"),
    NfcTagsRead("nfc-tags:read"),
    NfcTagsWrite("nfc-tags:write"),
    NotificationsDeliveriesRead("notifications:deliveries:read"),
    NotificationsDeliveriesWrite("notifications:deliveries:write"),
    NotificationsExternalManageOthers("notifications:external:manage-others"),
    NotificationsExternalWrite("notifications:external:write"),
    OauthConsent("oauth:consent"),
    OrganizationIntegrationsRead("organization:integrations:read"),
    OrganizationIntegrationsWrite("organization:integrations:write"),
    OrganizationMembershipsWrite("organization:memberships:write"),
    OrganizationSettingsRead("organization:settings:read"),
    OrganizationSettingsWrite("organization:settings:write"),
    PaymentReportsExport("payment-reports:export"),
    PaymentReportsRead("payment-reports:read"),
    PaymentReportsWrite("payment-reports:write"),
    PaymentsAssignToInvoice("payments:assign-to-invoice"),
    PaymentsCharge("payments:charge"),
    PaymentsRead("payments:read"),
    PaymentsWrite("payments:write"),
    PrintingRead("printing:read"),
    PrintingWrite("printing:write"),
    ProductsRead("products:read"),
    ProductsUpdate("products:update"),
    ReservationsOnlineBookingNotifications("reservations:online-booking:notifications"),
    ReservationsRead("reservations:read"),
    ReservationsWrite("reservations:write"),
    SecurityAlerts("security:alerts"),
    SignatureRequestsManage("signature-requests:manage"),
    SignatureRequestsRead("signature-requests:read"),
    StaffGroupsManage("staff-groups:manage"),
    TasksDelete("tasks:delete"),
    TasksManage("tasks:manage"),
    TasksRead("tasks:read"),
    TasksWrite("tasks:write"),
    TerrainTariffWrite("terrain-tariff:write"),
    TerrainsRead("terrains:read"),
    TerrainsWrite("terrains:write"),
    ThermostatsControl("thermostats:control"),
    ThermostatsRead("thermostats:read"),
    ThermostatsWrite("thermostats:write"),
    WeatherRead("weather:read"),
    WebhooksRead("webhooks:read"),
    WebhooksWrite("webhooks:write");
    public final String value;
    CustomFieldAccessPermissions(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomFieldAccessPermissions forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "access-control:access-point-open:alert": return AccessControlAccessPointOpenAlert;
            case "access-control:export": return AccessControlExport;
            case "access-control:operate": return AccessControlOperate;
            case "access-control:read": return AccessControlRead;
            case "access-control:write": return AccessControlWrite;
            case "accounting:send-to-software": return AccountingSendToSoftware;
            case "audit-logs:read": return AuditLogsRead;
            case "automations:read": return AutomationsRead;
            case "automations:write": return AutomationsWrite;
            case "bank-transactions:read": return BankTransactionsRead;
            case "bank-transactions:sync": return BankTransactionsSync;
            case "calls:read": return CallsRead;
            case "calls:recordings": return CallsRecordings;
            case "calls:write": return CallsWrite;
            case "comments:read": return CommentsRead;
            case "comments:write": return CommentsWrite;
            case "connector:sync": return ConnectorSync;
            case "controllers:logs": return ControllersLogs;
            case "controllers:operate": return ControllersOperate;
            case "controllers:read": return ControllersRead;
            case "controllers:write": return ControllersWrite;
            case "custom-fields:manage": return CustomFieldsManage;
            case "customers:export": return CustomersExport;
            case "customers:read": return CustomersRead;
            case "customers:write": return CustomersWrite;
            case "displays:send": return DisplaysSend;
            case "documents:read": return DocumentsRead;
            case "documents:write": return DocumentsWrite;
            case "identity-document-scans:read": return IdentityDocumentScansRead;
            case "identity-document-scans:write": return IdentityDocumentScansWrite;
            case "inbox:messages:edit-ai": return InboxMessagesEditAi;
            case "inbox:messages:manage-others": return InboxMessagesManageOthers;
            case "inbox:notifications": return InboxNotifications;
            case "inbox:read": return InboxRead;
            case "inbox:write": return InboxWrite;
            case "invoices:book": return InvoicesBook;
            case "invoices:read": return InvoicesRead;
            case "invoices:send": return InvoicesSend;
            case "invoices:write": return InvoicesWrite;
            case "invoicing:correct": return InvoicingCorrect;
            case "invoicing:manage-opening-balances": return InvoicingManageOpeningBalances;
            case "invoicing:override-ledger-balance": return InvoicingOverrideLedgerBalance;
            case "invoicing:send-peppol": return InvoicingSendPeppol;
            case "meters:alarms:notifications": return MetersAlarmsNotifications;
            case "meters:control": return MetersControl;
            case "meters:read": return MetersRead;
            case "meters:update": return MetersUpdate;
            case "meters:write": return MetersWrite;
            case "mqtt:read": return MqttRead;
            case "mqtt:write": return MqttWrite;
            case "native-devices:alerts": return NativeDevicesAlerts;
            case "native-devices:read": return NativeDevicesRead;
            case "native-devices:write": return NativeDevicesWrite;
            case "nfc-tag-transactions:read": return NfcTagTransactionsRead;
            case "nfc-tags:pos:charge": return NfcTagsPosCharge;
            case "nfc-tags:pos:provision": return NfcTagsPosProvision;
            case "nfc-tags:pos:top-up": return NfcTagsPosTopUp;
            case "nfc-tags:read": return NfcTagsRead;
            case "nfc-tags:write": return NfcTagsWrite;
            case "notifications:deliveries:read": return NotificationsDeliveriesRead;
            case "notifications:deliveries:write": return NotificationsDeliveriesWrite;
            case "notifications:external:manage-others": return NotificationsExternalManageOthers;
            case "notifications:external:write": return NotificationsExternalWrite;
            case "oauth:consent": return OauthConsent;
            case "organization:integrations:read": return OrganizationIntegrationsRead;
            case "organization:integrations:write": return OrganizationIntegrationsWrite;
            case "organization:memberships:write": return OrganizationMembershipsWrite;
            case "organization:settings:read": return OrganizationSettingsRead;
            case "organization:settings:write": return OrganizationSettingsWrite;
            case "payment-reports:export": return PaymentReportsExport;
            case "payment-reports:read": return PaymentReportsRead;
            case "payment-reports:write": return PaymentReportsWrite;
            case "payments:assign-to-invoice": return PaymentsAssignToInvoice;
            case "payments:charge": return PaymentsCharge;
            case "payments:read": return PaymentsRead;
            case "payments:write": return PaymentsWrite;
            case "printing:read": return PrintingRead;
            case "printing:write": return PrintingWrite;
            case "products:read": return ProductsRead;
            case "products:update": return ProductsUpdate;
            case "reservations:online-booking:notifications": return ReservationsOnlineBookingNotifications;
            case "reservations:read": return ReservationsRead;
            case "reservations:write": return ReservationsWrite;
            case "security:alerts": return SecurityAlerts;
            case "signature-requests:manage": return SignatureRequestsManage;
            case "signature-requests:read": return SignatureRequestsRead;
            case "staff-groups:manage": return StaffGroupsManage;
            case "tasks:delete": return TasksDelete;
            case "tasks:manage": return TasksManage;
            case "tasks:read": return TasksRead;
            case "tasks:write": return TasksWrite;
            case "terrain-tariff:write": return TerrainTariffWrite;
            case "terrains:read": return TerrainsRead;
            case "terrains:write": return TerrainsWrite;
            case "thermostats:control": return ThermostatsControl;
            case "thermostats:read": return ThermostatsRead;
            case "thermostats:write": return ThermostatsWrite;
            case "weather:read": return WeatherRead;
            case "webhooks:read": return WebhooksRead;
            case "webhooks:write": return WebhooksWrite;
            default: return null;
        }
    }
}
