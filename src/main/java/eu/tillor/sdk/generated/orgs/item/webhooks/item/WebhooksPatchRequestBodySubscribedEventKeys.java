package eu.tillor.sdk.generated.orgs.item.webhooks.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum WebhooksPatchRequestBodySubscribedEventKeys implements ValuedEnum {
    Asterisk("*"),
    AccessLogEntryCoupled("accessLogEntry:coupled"),
    AccessLogEntryProcessed("accessLogEntry:processed"),
    AccessMethodCreated("accessMethod:created"),
    AccessMethodDeleted("accessMethod:deleted"),
    AccessMethodUpdated("accessMethod:updated"),
    AccessMethodOperationCreated("accessMethodOperation:created"),
    AccessMethodOperationUpdated("accessMethodOperation:updated"),
    AccessPointCreated("accessPoint:created"),
    AccessPointDeleted("accessPoint:deleted"),
    AccessPointOpenTooLong("accessPoint:openTooLong"),
    AccessPointPhysicalStateChanged("accessPoint:physicalStateChanged"),
    AccessPointUpdated("accessPoint:updated"),
    BankAccountTransactionImported("bankAccountTransaction:imported"),
    BookingCancellationRequestDeclined("booking:cancellationRequestDeclined"),
    BookingCancellationRequested("booking:cancellationRequested"),
    BookingConfirmed("booking:confirmed"),
    BookingDeclined("booking:declined"),
    BookingExpired("booking:expired"),
    BookingPaymentPending("booking:paymentPending"),
    BookingRequested("booking:requested"),
    CallCreated("call:created"),
    CallUpdated("call:updated"),
    CommentCreated("comment:created"),
    CommentDeleted("comment:deleted"),
    CommentMentioned("comment:mentioned"),
    CommentPinned("comment:pinned"),
    CommentResolved("comment:resolved"),
    CommentUnresolved("comment:unresolved"),
    CommentUpdated("comment:updated"),
    ControllerAdoptionApproved("controller:adoption:approved"),
    ControllerAdoptionRejected("controller:adoption:rejected"),
    ControllerAdoptionRequested("controller:adoption:requested"),
    ControllerCreated("controller:created"),
    ControllerDeleted("controller:deleted"),
    ControllerHardwareReplaced("controller:hardware:replaced"),
    ControllerInputChanged("controller:input:changed"),
    ControllerIoChanged("controller:io:changed"),
    ControllerLogsSubmitted("controller:logs:submitted"),
    ControllerSeen("controller:seen"),
    ControllerUpdated("controller:updated"),
    ControllerPaymentPointCreated("controllerPaymentPoint:created"),
    ControllerPaymentPointDeleted("controllerPaymentPoint:deleted"),
    ControllerPaymentPointUpdated("controllerPaymentPoint:updated"),
    ControllerTariffPlanCreated("controllerTariffPlan:created"),
    ControllerTariffPlanDeleted("controllerTariffPlan:deleted"),
    ControllerTariffPlanUpdated("controllerTariffPlan:updated"),
    CustomEnumCreated("customEnum:created"),
    CustomEnumDeleted("customEnum:deleted"),
    CustomEnumUpdated("customEnum:updated"),
    CustomFieldDefinitionCreated("customFieldDefinition:created"),
    CustomFieldDefinitionDeleted("customFieldDefinition:deleted"),
    CustomFieldDefinitionUpdated("customFieldDefinition:updated"),
    CustomerContactCreated("customer:contact:created"),
    CustomerContactDeleted("customer:contact:deleted"),
    CustomerContactUpdated("customer:contact:updated"),
    CustomerCreated("customer:created"),
    CustomerDeleted("customer:deleted"),
    CustomerUpdated("customer:updated"),
    DocumentCreated("document:created"),
    DocumentDeleted("document:deleted"),
    DocumentUpdated("document:updated"),
    EventLogCreated("event-log:created"),
    IdentityDocumentScanCompleted("identityDocumentScan:completed"),
    IdentityDocumentScanDeleted("identityDocumentScan:deleted"),
    IdentityDocumentScanLinked("identityDocumentScan:linked"),
    IdentityDocumentScanPendingQueueChanged("identityDocumentScan:pendingQueueChanged"),
    IdentityDocumentScanUnlinked("identityDocumentScan:unlinked"),
    ImgClearTablet("img:clear-tablet"),
    ImgToTablet("img:to-tablet"),
    InboxMessageCreated("inbox:message-created"),
    InboxParticipantReaction("inbox:participant-reaction"),
    InboxThreadUpdated("inbox:thread-updated"),
    InboxTypingChanged("inbox:typing-changed"),
    InboxUrgentHandoff("inbox:urgent-handoff"),
    IntegrationAlarmCreated("integration-alarm:created"),
    IntegrationAlarmResolved("integration-alarm:resolved"),
    InvoiceCreated("invoice:created"),
    InvoiceDeleted("invoice:deleted"),
    InvoiceMovedToCustomer("invoice:moved-to-customer"),
    InvoicePaid("invoice:paid"),
    InvoiceUpdated("invoice:updated"),
    LedgerOpeningBalanceCreated("ledgerOpeningBalance:created"),
    LedgerOpeningBalanceDeleted("ledgerOpeningBalance:deleted"),
    LedgerOpeningBalanceUpdated("ledgerOpeningBalance:updated"),
    MandateAgreementActivated("mandate-agreement:activated"),
    MandateAgreementExpired("mandate-agreement:expired"),
    MandateAgreementFailed("mandate-agreement:failed"),
    MandateAgreementSigned("mandate-agreement:signed"),
    MandateAgreementUpdated("mandate-agreement:updated"),
    MandateCreated("mandate:created"),
    MandateDeleted("mandate:deleted"),
    MandateUpdated("mandate:updated"),
    MeterCreated("meter:created"),
    MeterUpdated("meter:updated"),
    MeterAnomalyDetected("meterAnomaly:detected"),
    MeterAnomalyResolved("meterAnomaly:resolved"),
    MeterConsumptionBatchCreated("meterConsumptionBatch:created"),
    MeterConsumptionBatchUpdated("meterConsumptionBatch:updated"),
    MeterReadingCreated("meterReading:created"),
    MeterReadingDeleted("meterReading:deleted"),
    MeterReadingSynced("meterReading:synced"),
    MeterReadingUpdated("meterReading:updated"),
    NativeDeviceActionRun("nativeDevice:actionRun"),
    NativeDeviceCommand("nativeDevice:command"),
    NativeDeviceConfig("nativeDevice:config"),
    NativeDeviceDeleted("nativeDevice:deleted"),
    NfcTagTransactionChanged("nfc-tag-transaction:changed"),
    NfcTagBlocked("nfc-tag:blocked"),
    NfcTagPresented("nfc-tag:presented"),
    NfcTagUnblocked("nfc-tag:unblocked"),
    NfcTagUpdated("nfc-tag:updated"),
    NotificationDeliveryDeleted("notification-delivery:deleted"),
    NotificationDeliveryUpdated("notification-delivery:updated"),
    NotificationInboxCreated("notificationInbox:created"),
    NotificationInboxRead("notificationInbox:read"),
    OccupationEnded("occupation:ended"),
    OrganizationSettingsUpdated("organizationSettings:updated"),
    PaymentGroupAssignedToInvoice("payment-group:assigned-to-invoice"),
    PaymentGroupCreated("payment-group:created"),
    PaymentGroupDeleted("payment-group:deleted"),
    PaymentGroupPaymentsAdded("payment-group:payments-added"),
    PaymentGroupPaymentsRemoved("payment-group:payments-removed"),
    PaymentGroupUnassignedFromInvoice("payment-group:unassigned-from-invoice"),
    PaymentGroupUpdated("payment-group:updated"),
    PaymentReportCreated("payment-report:created"),
    PaymentReportUpdated("payment-report:updated"),
    PaymentCreated("payment:created"),
    PaymentDeleted("payment:deleted"),
    PaymentUpdated("payment:updated"),
    PdfClearTablet("pdf:clear-tablet"),
    PdfToTablet("pdf:to-tablet"),
    PrintQueueJobUpdated("print-queue-job:updated"),
    ProductCreated("product:created"),
    ProductDeleted("product:deleted"),
    ProductUpdated("product:updated"),
    ProductPriceChangeApplied("productPriceChange:applied"),
    ProductPriceChangeCreated("productPriceChange:created"),
    ProductPriceChangeDeleted("productPriceChange:deleted"),
    ReservationCanceled("reservation:canceled"),
    ReservationCheckedOut("reservation:checkedOut"),
    ReservationCreated("reservation:created"),
    ReservationUpdated("reservation:updated"),
    SignClearTablet("sign:clear-tablet"),
    SignToTablet("sign:to-tablet"),
    SignatureRequestCompleted("signatureRequest:completed"),
    SignatureRequestDeleted("signatureRequest:deleted"),
    SignatureRequestUpdated("signatureRequest:updated"),
    TaskTimeTrackerChanged("task-time-tracker:changed"),
    TaskViewCreated("task-view:created"),
    TaskViewDeleted("task-view:deleted"),
    TaskViewMembershipChanged("task-view:membership-changed"),
    TaskViewUpdated("task-view:updated"),
    TaskActionChosen("task:action-chosen"),
    TaskAssigned("task:assigned"),
    TaskCreated("task:created"),
    TaskDeleted("task:deleted"),
    TaskStatusChanged("task:status-changed"),
    TaskUnassigned("task:unassigned"),
    TaskUpdated("task:updated"),
    TerrainUpdated("terrain:updated"),
    ThermostatCommandChanged("thermostat:commandChanged"),
    ThermostatCreated("thermostat:created"),
    ThermostatDeleted("thermostat:deleted"),
    ThermostatStateReported("thermostat:stateReported"),
    ThermostatUpdated("thermostat:updated"),
    TillieKnowledgeSourceDeleted("tillieKnowledgeSource:deleted"),
    TillieKnowledgeSourceUpdated("tillieKnowledgeSource:updated"),
    VehiclePresenceUpdated("vehiclePresence:updated");
    public final String value;
    WebhooksPatchRequestBodySubscribedEventKeys(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static WebhooksPatchRequestBodySubscribedEventKeys forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "*": return Asterisk;
            case "accessLogEntry:coupled": return AccessLogEntryCoupled;
            case "accessLogEntry:processed": return AccessLogEntryProcessed;
            case "accessMethod:created": return AccessMethodCreated;
            case "accessMethod:deleted": return AccessMethodDeleted;
            case "accessMethod:updated": return AccessMethodUpdated;
            case "accessMethodOperation:created": return AccessMethodOperationCreated;
            case "accessMethodOperation:updated": return AccessMethodOperationUpdated;
            case "accessPoint:created": return AccessPointCreated;
            case "accessPoint:deleted": return AccessPointDeleted;
            case "accessPoint:openTooLong": return AccessPointOpenTooLong;
            case "accessPoint:physicalStateChanged": return AccessPointPhysicalStateChanged;
            case "accessPoint:updated": return AccessPointUpdated;
            case "bankAccountTransaction:imported": return BankAccountTransactionImported;
            case "booking:cancellationRequestDeclined": return BookingCancellationRequestDeclined;
            case "booking:cancellationRequested": return BookingCancellationRequested;
            case "booking:confirmed": return BookingConfirmed;
            case "booking:declined": return BookingDeclined;
            case "booking:expired": return BookingExpired;
            case "booking:paymentPending": return BookingPaymentPending;
            case "booking:requested": return BookingRequested;
            case "call:created": return CallCreated;
            case "call:updated": return CallUpdated;
            case "comment:created": return CommentCreated;
            case "comment:deleted": return CommentDeleted;
            case "comment:mentioned": return CommentMentioned;
            case "comment:pinned": return CommentPinned;
            case "comment:resolved": return CommentResolved;
            case "comment:unresolved": return CommentUnresolved;
            case "comment:updated": return CommentUpdated;
            case "controller:adoption:approved": return ControllerAdoptionApproved;
            case "controller:adoption:rejected": return ControllerAdoptionRejected;
            case "controller:adoption:requested": return ControllerAdoptionRequested;
            case "controller:created": return ControllerCreated;
            case "controller:deleted": return ControllerDeleted;
            case "controller:hardware:replaced": return ControllerHardwareReplaced;
            case "controller:input:changed": return ControllerInputChanged;
            case "controller:io:changed": return ControllerIoChanged;
            case "controller:logs:submitted": return ControllerLogsSubmitted;
            case "controller:seen": return ControllerSeen;
            case "controller:updated": return ControllerUpdated;
            case "controllerPaymentPoint:created": return ControllerPaymentPointCreated;
            case "controllerPaymentPoint:deleted": return ControllerPaymentPointDeleted;
            case "controllerPaymentPoint:updated": return ControllerPaymentPointUpdated;
            case "controllerTariffPlan:created": return ControllerTariffPlanCreated;
            case "controllerTariffPlan:deleted": return ControllerTariffPlanDeleted;
            case "controllerTariffPlan:updated": return ControllerTariffPlanUpdated;
            case "customEnum:created": return CustomEnumCreated;
            case "customEnum:deleted": return CustomEnumDeleted;
            case "customEnum:updated": return CustomEnumUpdated;
            case "customFieldDefinition:created": return CustomFieldDefinitionCreated;
            case "customFieldDefinition:deleted": return CustomFieldDefinitionDeleted;
            case "customFieldDefinition:updated": return CustomFieldDefinitionUpdated;
            case "customer:contact:created": return CustomerContactCreated;
            case "customer:contact:deleted": return CustomerContactDeleted;
            case "customer:contact:updated": return CustomerContactUpdated;
            case "customer:created": return CustomerCreated;
            case "customer:deleted": return CustomerDeleted;
            case "customer:updated": return CustomerUpdated;
            case "document:created": return DocumentCreated;
            case "document:deleted": return DocumentDeleted;
            case "document:updated": return DocumentUpdated;
            case "event-log:created": return EventLogCreated;
            case "identityDocumentScan:completed": return IdentityDocumentScanCompleted;
            case "identityDocumentScan:deleted": return IdentityDocumentScanDeleted;
            case "identityDocumentScan:linked": return IdentityDocumentScanLinked;
            case "identityDocumentScan:pendingQueueChanged": return IdentityDocumentScanPendingQueueChanged;
            case "identityDocumentScan:unlinked": return IdentityDocumentScanUnlinked;
            case "img:clear-tablet": return ImgClearTablet;
            case "img:to-tablet": return ImgToTablet;
            case "inbox:message-created": return InboxMessageCreated;
            case "inbox:participant-reaction": return InboxParticipantReaction;
            case "inbox:thread-updated": return InboxThreadUpdated;
            case "inbox:typing-changed": return InboxTypingChanged;
            case "inbox:urgent-handoff": return InboxUrgentHandoff;
            case "integration-alarm:created": return IntegrationAlarmCreated;
            case "integration-alarm:resolved": return IntegrationAlarmResolved;
            case "invoice:created": return InvoiceCreated;
            case "invoice:deleted": return InvoiceDeleted;
            case "invoice:moved-to-customer": return InvoiceMovedToCustomer;
            case "invoice:paid": return InvoicePaid;
            case "invoice:updated": return InvoiceUpdated;
            case "ledgerOpeningBalance:created": return LedgerOpeningBalanceCreated;
            case "ledgerOpeningBalance:deleted": return LedgerOpeningBalanceDeleted;
            case "ledgerOpeningBalance:updated": return LedgerOpeningBalanceUpdated;
            case "mandate-agreement:activated": return MandateAgreementActivated;
            case "mandate-agreement:expired": return MandateAgreementExpired;
            case "mandate-agreement:failed": return MandateAgreementFailed;
            case "mandate-agreement:signed": return MandateAgreementSigned;
            case "mandate-agreement:updated": return MandateAgreementUpdated;
            case "mandate:created": return MandateCreated;
            case "mandate:deleted": return MandateDeleted;
            case "mandate:updated": return MandateUpdated;
            case "meter:created": return MeterCreated;
            case "meter:updated": return MeterUpdated;
            case "meterAnomaly:detected": return MeterAnomalyDetected;
            case "meterAnomaly:resolved": return MeterAnomalyResolved;
            case "meterConsumptionBatch:created": return MeterConsumptionBatchCreated;
            case "meterConsumptionBatch:updated": return MeterConsumptionBatchUpdated;
            case "meterReading:created": return MeterReadingCreated;
            case "meterReading:deleted": return MeterReadingDeleted;
            case "meterReading:synced": return MeterReadingSynced;
            case "meterReading:updated": return MeterReadingUpdated;
            case "nativeDevice:actionRun": return NativeDeviceActionRun;
            case "nativeDevice:command": return NativeDeviceCommand;
            case "nativeDevice:config": return NativeDeviceConfig;
            case "nativeDevice:deleted": return NativeDeviceDeleted;
            case "nfc-tag-transaction:changed": return NfcTagTransactionChanged;
            case "nfc-tag:blocked": return NfcTagBlocked;
            case "nfc-tag:presented": return NfcTagPresented;
            case "nfc-tag:unblocked": return NfcTagUnblocked;
            case "nfc-tag:updated": return NfcTagUpdated;
            case "notification-delivery:deleted": return NotificationDeliveryDeleted;
            case "notification-delivery:updated": return NotificationDeliveryUpdated;
            case "notificationInbox:created": return NotificationInboxCreated;
            case "notificationInbox:read": return NotificationInboxRead;
            case "occupation:ended": return OccupationEnded;
            case "organizationSettings:updated": return OrganizationSettingsUpdated;
            case "payment-group:assigned-to-invoice": return PaymentGroupAssignedToInvoice;
            case "payment-group:created": return PaymentGroupCreated;
            case "payment-group:deleted": return PaymentGroupDeleted;
            case "payment-group:payments-added": return PaymentGroupPaymentsAdded;
            case "payment-group:payments-removed": return PaymentGroupPaymentsRemoved;
            case "payment-group:unassigned-from-invoice": return PaymentGroupUnassignedFromInvoice;
            case "payment-group:updated": return PaymentGroupUpdated;
            case "payment-report:created": return PaymentReportCreated;
            case "payment-report:updated": return PaymentReportUpdated;
            case "payment:created": return PaymentCreated;
            case "payment:deleted": return PaymentDeleted;
            case "payment:updated": return PaymentUpdated;
            case "pdf:clear-tablet": return PdfClearTablet;
            case "pdf:to-tablet": return PdfToTablet;
            case "print-queue-job:updated": return PrintQueueJobUpdated;
            case "product:created": return ProductCreated;
            case "product:deleted": return ProductDeleted;
            case "product:updated": return ProductUpdated;
            case "productPriceChange:applied": return ProductPriceChangeApplied;
            case "productPriceChange:created": return ProductPriceChangeCreated;
            case "productPriceChange:deleted": return ProductPriceChangeDeleted;
            case "reservation:canceled": return ReservationCanceled;
            case "reservation:checkedOut": return ReservationCheckedOut;
            case "reservation:created": return ReservationCreated;
            case "reservation:updated": return ReservationUpdated;
            case "sign:clear-tablet": return SignClearTablet;
            case "sign:to-tablet": return SignToTablet;
            case "signatureRequest:completed": return SignatureRequestCompleted;
            case "signatureRequest:deleted": return SignatureRequestDeleted;
            case "signatureRequest:updated": return SignatureRequestUpdated;
            case "task-time-tracker:changed": return TaskTimeTrackerChanged;
            case "task-view:created": return TaskViewCreated;
            case "task-view:deleted": return TaskViewDeleted;
            case "task-view:membership-changed": return TaskViewMembershipChanged;
            case "task-view:updated": return TaskViewUpdated;
            case "task:action-chosen": return TaskActionChosen;
            case "task:assigned": return TaskAssigned;
            case "task:created": return TaskCreated;
            case "task:deleted": return TaskDeleted;
            case "task:status-changed": return TaskStatusChanged;
            case "task:unassigned": return TaskUnassigned;
            case "task:updated": return TaskUpdated;
            case "terrain:updated": return TerrainUpdated;
            case "thermostat:commandChanged": return ThermostatCommandChanged;
            case "thermostat:created": return ThermostatCreated;
            case "thermostat:deleted": return ThermostatDeleted;
            case "thermostat:stateReported": return ThermostatStateReported;
            case "thermostat:updated": return ThermostatUpdated;
            case "tillieKnowledgeSource:deleted": return TillieKnowledgeSourceDeleted;
            case "tillieKnowledgeSource:updated": return TillieKnowledgeSourceUpdated;
            case "vehiclePresence:updated": return VehiclePresenceUpdated;
            default: return null;
        }
    }
}
