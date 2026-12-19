package eu.tillor.sdk.generated.orgs.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.accesscontrollers.AccessControllersRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accesslogs.AccessLogsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accessmethods.AccessMethodsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accessoperations.AccessOperationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accesspoints.AccessPointsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.accesspointstateevents.AccessPointStateEventsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.addresses.AddressesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.admisol.AdmisolRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.attachments.AttachmentsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.audit.AuditRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automationhooks.AutomationHooksRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automationruns.AutomationRunsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automations.AutomationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.bankaccounts.BankAccountsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.banktransactions.BankTransactionsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.booking.BookingRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.calls.CallsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.comments.CommentsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.connector.ConnectorRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.connectordevicekeyrequests.ConnectorDeviceKeyRequestsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.connectordevicekeys.ConnectorDeviceKeysRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.connectors.ConnectorsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.consumption.ConsumptionRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.contacts.ContactsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.controllergroups.ControllerGroupsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.controllerpaymentpoints.ControllerPaymentPointsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.controllers.ControllersRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.controllershortlinks.ControllerShortLinksRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.controllerstarts.ControllerStartsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.controllertariffplans.ControllerTariffPlansRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.CustomersRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customfields.CustomFieldsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.documents.DocumentsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.emailnotificationdeliveries.EmailNotificationDeliveriesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.holidays.HolidaysRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentreader.IdentityDocumentReaderRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.identitydocumentscans.IdentityDocumentScansRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.InboxRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.integrationalarms.IntegrationAlarmsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.integrations.IntegrationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoiceitems.InvoiceItemsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.InvoicesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.LedgerOpeningBalancesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.MandateAgreementsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandates.MandatesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.metercabinets.MeterCabinetsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.meters.MetersRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.misc.MiscRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mqtt.MqttRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nativedevices.NativeDevicesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nativedevicesounds.NativeDeviceSoundsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.NfcTagsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctagtransactions.NfcTagTransactionsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.notificationinbox.NotificationInboxRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.notifications.NotificationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.occupations.OccupationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.organization.OrganizationRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.organizationsettings.OrganizationSettingsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.paymentgroups.PaymentGroupsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.paymentreports.PaymentReportsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.PaymentsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.peppol.PeppolRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.post.PostRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.postnotificationdeliveries.PostNotificationDeliveriesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.printer.PrinterRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.printqueue.PrintQueueRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.products.ProductsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.pushnotificationdeliveries.PushNotificationDeliveriesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.realtime.RealtimeRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.reservationgroups.ReservationGroupsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.reservations.ReservationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.scim.ScimRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.search.SearchRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.signaturerequests.SignatureRequestsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.smsnotificationdeliveries.SmsNotificationDeliveriesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.staffgroups.StaffGroupsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasklabels.TaskLabelsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasklinks.TaskLinksRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.tasks.TasksRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.taskshares.TaskSharesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.taskviews.TaskViewsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.terminals.TerminalsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.terrains.TerrainsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.terraintypes.TerrainTypesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.thermostats.ThermostatsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.vehiclepresences.VehiclePresencesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.vies.ViesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.walletpass.WalletPassRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.weather.WeatherRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.webhooks.WebhooksRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.whatsappnotificationdeliveries.WhatsappNotificationDeliveriesRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithOrganizationItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The accessControllers property
     * @return a {@link AccessControllersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessControllersRequestBuilder accessControllers() {
        return new AccessControllersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The accessLogs property
     * @return a {@link AccessLogsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessLogsRequestBuilder accessLogs() {
        return new AccessLogsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The accessMethods property
     * @return a {@link AccessMethodsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessMethodsRequestBuilder accessMethods() {
        return new AccessMethodsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The accessOperations property
     * @return a {@link AccessOperationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessOperationsRequestBuilder accessOperations() {
        return new AccessOperationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The accessPoints property
     * @return a {@link AccessPointsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessPointsRequestBuilder accessPoints() {
        return new AccessPointsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The accessPointStateEvents property
     * @return a {@link AccessPointStateEventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccessPointStateEventsRequestBuilder accessPointStateEvents() {
        return new AccessPointStateEventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The addresses property
     * @return a {@link AddressesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AddressesRequestBuilder addresses() {
        return new AddressesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The admisol property
     * @return a {@link AdmisolRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AdmisolRequestBuilder admisol() {
        return new AdmisolRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The attachments property
     * @return a {@link AttachmentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AttachmentsRequestBuilder attachments() {
        return new AttachmentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The audit property
     * @return a {@link AuditRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AuditRequestBuilder audit() {
        return new AuditRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The automationHooks property
     * @return a {@link AutomationHooksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationHooksRequestBuilder automationHooks() {
        return new AutomationHooksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The automationRuns property
     * @return a {@link AutomationRunsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationRunsRequestBuilder automationRuns() {
        return new AutomationRunsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The automations property
     * @return a {@link AutomationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationsRequestBuilder automations() {
        return new AutomationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The bankAccounts property
     * @return a {@link BankAccountsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BankAccountsRequestBuilder bankAccounts() {
        return new BankAccountsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The bankTransactions property
     * @return a {@link BankTransactionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BankTransactionsRequestBuilder bankTransactions() {
        return new BankTransactionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The booking property
     * @return a {@link BookingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BookingRequestBuilder booking() {
        return new BookingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The calls property
     * @return a {@link CallsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CallsRequestBuilder calls() {
        return new CallsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The comments property
     * @return a {@link CommentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CommentsRequestBuilder comments() {
        return new CommentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The connector property
     * @return a {@link ConnectorRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConnectorRequestBuilder connector() {
        return new ConnectorRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The connectorDeviceKeyRequests property
     * @return a {@link ConnectorDeviceKeyRequestsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConnectorDeviceKeyRequestsRequestBuilder connectorDeviceKeyRequests() {
        return new ConnectorDeviceKeyRequestsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The connectorDeviceKeys property
     * @return a {@link ConnectorDeviceKeysRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConnectorDeviceKeysRequestBuilder connectorDeviceKeys() {
        return new ConnectorDeviceKeysRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The connectors property
     * @return a {@link ConnectorsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConnectorsRequestBuilder connectors() {
        return new ConnectorsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The consumption property
     * @return a {@link ConsumptionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConsumptionRequestBuilder consumption() {
        return new ConsumptionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The contacts property
     * @return a {@link ContactsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ContactsRequestBuilder contacts() {
        return new ContactsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The controllerGroups property
     * @return a {@link ControllerGroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllerGroupsRequestBuilder controllerGroups() {
        return new ControllerGroupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The controllerPaymentPoints property
     * @return a {@link ControllerPaymentPointsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllerPaymentPointsRequestBuilder controllerPaymentPoints() {
        return new ControllerPaymentPointsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The controllers property
     * @return a {@link ControllersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllersRequestBuilder controllers() {
        return new ControllersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The controllerShortLinks property
     * @return a {@link ControllerShortLinksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllerShortLinksRequestBuilder controllerShortLinks() {
        return new ControllerShortLinksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The controllerStarts property
     * @return a {@link ControllerStartsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllerStartsRequestBuilder controllerStarts() {
        return new ControllerStartsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The controllerTariffPlans property
     * @return a {@link ControllerTariffPlansRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ControllerTariffPlansRequestBuilder controllerTariffPlans() {
        return new ControllerTariffPlansRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The customers property
     * @return a {@link CustomersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CustomersRequestBuilder customers() {
        return new CustomersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The customFields property
     * @return a {@link CustomFieldsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CustomFieldsRequestBuilder customFields() {
        return new CustomFieldsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The documents property
     * @return a {@link DocumentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentsRequestBuilder documents() {
        return new DocumentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The emailNotificationDeliveries property
     * @return a {@link EmailNotificationDeliveriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EmailNotificationDeliveriesRequestBuilder emailNotificationDeliveries() {
        return new EmailNotificationDeliveriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The holidays property
     * @return a {@link HolidaysRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public HolidaysRequestBuilder holidays() {
        return new HolidaysRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The identityDocumentReader property
     * @return a {@link IdentityDocumentReaderRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IdentityDocumentReaderRequestBuilder identityDocumentReader() {
        return new IdentityDocumentReaderRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The identityDocumentScans property
     * @return a {@link IdentityDocumentScansRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IdentityDocumentScansRequestBuilder identityDocumentScans() {
        return new IdentityDocumentScansRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The inbox property
     * @return a {@link InboxRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InboxRequestBuilder inbox() {
        return new InboxRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The integrationAlarms property
     * @return a {@link IntegrationAlarmsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntegrationAlarmsRequestBuilder integrationAlarms() {
        return new IntegrationAlarmsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The integrations property
     * @return a {@link IntegrationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntegrationsRequestBuilder integrations() {
        return new IntegrationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invoiceItems property
     * @return a {@link InvoiceItemsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceItemsRequestBuilder invoiceItems() {
        return new InvoiceItemsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invoices property
     * @return a {@link InvoicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoicesRequestBuilder invoices() {
        return new InvoicesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The ledgerOpeningBalances property
     * @return a {@link LedgerOpeningBalancesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LedgerOpeningBalancesRequestBuilder ledgerOpeningBalances() {
        return new LedgerOpeningBalancesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The mandateAgreements property
     * @return a {@link MandateAgreementsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MandateAgreementsRequestBuilder mandateAgreements() {
        return new MandateAgreementsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The mandates property
     * @return a {@link MandatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MandatesRequestBuilder mandates() {
        return new MandatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The meterCabinets property
     * @return a {@link MeterCabinetsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MeterCabinetsRequestBuilder meterCabinets() {
        return new MeterCabinetsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The meters property
     * @return a {@link MetersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MetersRequestBuilder meters() {
        return new MetersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The misc property
     * @return a {@link MiscRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MiscRequestBuilder misc() {
        return new MiscRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The mqtt property
     * @return a {@link MqttRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MqttRequestBuilder mqtt() {
        return new MqttRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nativeDevices property
     * @return a {@link NativeDevicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NativeDevicesRequestBuilder nativeDevices() {
        return new NativeDevicesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nativeDeviceSounds property
     * @return a {@link NativeDeviceSoundsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NativeDeviceSoundsRequestBuilder nativeDeviceSounds() {
        return new NativeDeviceSoundsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nfcTags property
     * @return a {@link NfcTagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagsRequestBuilder nfcTags() {
        return new NfcTagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nfcTagTransactions property
     * @return a {@link NfcTagTransactionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagTransactionsRequestBuilder nfcTagTransactions() {
        return new NfcTagTransactionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The notificationInbox property
     * @return a {@link NotificationInboxRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NotificationInboxRequestBuilder notificationInbox() {
        return new NotificationInboxRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The notifications property
     * @return a {@link NotificationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NotificationsRequestBuilder notifications() {
        return new NotificationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The occupations property
     * @return a {@link OccupationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OccupationsRequestBuilder occupations() {
        return new OccupationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The organization property
     * @return a {@link OrganizationRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OrganizationRequestBuilder organization() {
        return new OrganizationRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The organizationSettings property
     * @return a {@link OrganizationSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OrganizationSettingsRequestBuilder organizationSettings() {
        return new OrganizationSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The paymentGroups property
     * @return a {@link PaymentGroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentGroupsRequestBuilder paymentGroups() {
        return new PaymentGroupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The paymentReports property
     * @return a {@link PaymentReportsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentReportsRequestBuilder paymentReports() {
        return new PaymentReportsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The payments property
     * @return a {@link PaymentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentsRequestBuilder payments() {
        return new PaymentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The peppol property
     * @return a {@link PeppolRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PeppolRequestBuilder peppol() {
        return new PeppolRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The postNotificationDeliveries property
     * @return a {@link PostNotificationDeliveriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PostNotificationDeliveriesRequestBuilder postNotificationDeliveries() {
        return new PostNotificationDeliveriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The postPath property
     * @return a {@link PostRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PostRequestBuilder postPath() {
        return new PostRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The printer property
     * @return a {@link PrinterRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrinterRequestBuilder printer() {
        return new PrinterRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The printQueue property
     * @return a {@link PrintQueueRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrintQueueRequestBuilder printQueue() {
        return new PrintQueueRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The products property
     * @return a {@link ProductsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProductsRequestBuilder products() {
        return new ProductsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The pushNotificationDeliveries property
     * @return a {@link PushNotificationDeliveriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PushNotificationDeliveriesRequestBuilder pushNotificationDeliveries() {
        return new PushNotificationDeliveriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The realtime property
     * @return a {@link RealtimeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RealtimeRequestBuilder realtime() {
        return new RealtimeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reservationGroups property
     * @return a {@link ReservationGroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReservationGroupsRequestBuilder reservationGroups() {
        return new ReservationGroupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reservations property
     * @return a {@link ReservationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReservationsRequestBuilder reservations() {
        return new ReservationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The scim property
     * @return a {@link ScimRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ScimRequestBuilder scim() {
        return new ScimRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The search property
     * @return a {@link SearchRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SearchRequestBuilder search() {
        return new SearchRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The signatureRequests property
     * @return a {@link SignatureRequestsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SignatureRequestsRequestBuilder signatureRequests() {
        return new SignatureRequestsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The smsNotificationDeliveries property
     * @return a {@link SmsNotificationDeliveriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SmsNotificationDeliveriesRequestBuilder smsNotificationDeliveries() {
        return new SmsNotificationDeliveriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The staffGroups property
     * @return a {@link StaffGroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StaffGroupsRequestBuilder staffGroups() {
        return new StaffGroupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The taskLabels property
     * @return a {@link TaskLabelsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TaskLabelsRequestBuilder taskLabels() {
        return new TaskLabelsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The taskLinks property
     * @return a {@link TaskLinksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TaskLinksRequestBuilder taskLinks() {
        return new TaskLinksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tasks property
     * @return a {@link TasksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TasksRequestBuilder tasks() {
        return new TasksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The taskShares property
     * @return a {@link TaskSharesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TaskSharesRequestBuilder taskShares() {
        return new TaskSharesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The taskViews property
     * @return a {@link TaskViewsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TaskViewsRequestBuilder taskViews() {
        return new TaskViewsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The terminals property
     * @return a {@link TerminalsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerminalsRequestBuilder terminals() {
        return new TerminalsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The terrains property
     * @return a {@link TerrainsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerrainsRequestBuilder terrains() {
        return new TerrainsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The terrainTypes property
     * @return a {@link TerrainTypesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerrainTypesRequestBuilder terrainTypes() {
        return new TerrainTypesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The thermostats property
     * @return a {@link ThermostatsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ThermostatsRequestBuilder thermostats() {
        return new ThermostatsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The vehiclePresences property
     * @return a {@link VehiclePresencesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public VehiclePresencesRequestBuilder vehiclePresences() {
        return new VehiclePresencesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The vies property
     * @return a {@link ViesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ViesRequestBuilder vies() {
        return new ViesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The walletPass property
     * @return a {@link WalletPassRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WalletPassRequestBuilder walletPass() {
        return new WalletPassRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The weather property
     * @return a {@link WeatherRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WeatherRequestBuilder weather() {
        return new WeatherRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The webhooks property
     * @return a {@link WebhooksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebhooksRequestBuilder webhooks() {
        return new WebhooksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The whatsappNotificationDeliveries property
     * @return a {@link WhatsappNotificationDeliveriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WhatsappNotificationDeliveriesRequestBuilder whatsappNotificationDeliveries() {
        return new WhatsappNotificationDeliveriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithOrganizationItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithOrganizationItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithOrganizationItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithOrganizationItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}", rawUrl);
    }
    /**
     * Returns an organization by ID if the user has access. Same result as `GET /organizations/{id}`.
     * @return a {@link WithOrganizationGetResponse}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public WithOrganizationGetResponse get() {
        return get(null);
    }
    /**
     * Returns an organization by ID if the user has access. Same result as `GET /organizations/{id}`.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link WithOrganizationGetResponse}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public WithOrganizationGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", TillorError::createFromDiscriminatorValue);
        errorMapping.put("401", TillorError::createFromDiscriminatorValue);
        errorMapping.put("403", TillorError::createFromDiscriminatorValue);
        errorMapping.put("404", TillorError::createFromDiscriminatorValue);
        errorMapping.put("409", ConflictError::createFromDiscriminatorValue);
        errorMapping.put("410", TillorError::createFromDiscriminatorValue);
        errorMapping.put("416", TillorError::createFromDiscriminatorValue);
        errorMapping.put("422", UnprocessableContentError::createFromDiscriminatorValue);
        errorMapping.put("429", TooManyRequestsError::createFromDiscriminatorValue);
        errorMapping.put("500", TillorError::createFromDiscriminatorValue);
        errorMapping.put("503", TillorError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, WithOrganizationGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Returns an organization by ID if the user has access. Same result as `GET /organizations/{id}`.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns an organization by ID if the user has access. Same result as `GET /organizations/{id}`.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link WithOrganizationItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithOrganizationItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new WithOrganizationItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
    }
}
