package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeleteWalletPassBackground implements AdditionalDataHolder, Parsable {
    /**
     * The accessPointLocation property
     */
    private Object accessPointLocation;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The allTasksViewDefinition property
     */
    private DeleteWalletPassBackgroundAllTasksViewDefinition allTasksViewDefinition;
    /**
     * The autoGenerateUtilityInvoicesMinimumAmount property
     */
    private Double autoGenerateUtilityInvoicesMinimumAmount;
    /**
     * The autoPrintIdentityDocumentScanOnLink property
     */
    private Boolean autoPrintIdentityDocumentScanOnLink;
    /**
     * The autoPrintInvoiceOnPaid property
     */
    private Boolean autoPrintInvoiceOnPaid;
    /**
     * The cashPaymentMaxAmount property
     */
    private Double cashPaymentMaxAmount;
    /**
     * The customerPortalEnabled property
     */
    private Boolean customerPortalEnabled;
    /**
     * The defaultCountry property
     */
    private String defaultCountry;
    /**
     * The defaultManualBankTransferReminder property
     */
    private Boolean defaultManualBankTransferReminder;
    /**
     * The emailFrom property
     */
    private String emailFrom;
    /**
     * The featureFlags property
     */
    private DeleteWalletPassBackgroundFeatureFlags featureFlags;
    /**
     * The headerColor property
     */
    private String headerColor;
    /**
     * The invoiceDueDateDays property
     */
    private Double invoiceDueDateDays;
    /**
     * The invoiceItemsPerPage property
     */
    private Double invoiceItemsPerPage;
    /**
     * The invoicePdfShowGeneralTerms property
     */
    private Boolean invoicePdfShowGeneralTerms;
    /**
     * The invoicePrintTimingByChannel property
     */
    private DeleteWalletPassBackgroundInvoicePrintTimingByChannel invoicePrintTimingByChannel;
    /**
     * The invoiceShowLineItemTaxDropdown property
     */
    private Boolean invoiceShowLineItemTaxDropdown;
    /**
     * The invoiceShowTaxTable property
     */
    private Boolean invoiceShowTaxTable;
    /**
     * The lprExitGraceDays property
     */
    private Double lprExitGraceDays;
    /**
     * The lprExitGraceEnabled property
     */
    private Boolean lprExitGraceEnabled;
    /**
     * The mapBearing property
     */
    private Double mapBearing;
    /**
     * The mapCenter property
     */
    private Object mapCenter;
    /**
     * The nativeDeviceSounds property
     */
    private DeleteWalletPassBackgroundNativeDeviceSounds nativeDeviceSounds;
    /**
     * The nfcTopUpProductId property
     */
    private String nfcTopUpProductId;
    /**
     * The occupationRentPeriods property
     */
    private java.util.List<DeleteWalletPassBackgroundOccupationRentPeriods> occupationRentPeriods;
    /**
     * The openingHoursSchedule property
     */
    private DeleteWalletPassBackgroundOpeningHoursSchedule openingHoursSchedule;
    /**
     * The pausePrintQueueDuringSchoolHolidays property
     */
    private Boolean pausePrintQueueDuringSchoolHolidays;
    /**
     * The pdfPrintingEnabled property
     */
    private Boolean pdfPrintingEnabled;
    /**
     * The posTopUpMaxAmount property
     */
    private Double posTopUpMaxAmount;
    /**
     * The primaryColor property
     */
    private String primaryColor;
    /**
     * The printCutoffSchedule property
     */
    private DeleteWalletPassBackgroundPrintCutoffSchedule printCutoffSchedule;
    /**
     * The printerIp property
     */
    private String printerIp;
    /**
     * The printingPausedUntil property
     */
    private OffsetDateTime printingPausedUntil;
    /**
     * The secondaryColor property
     */
    private String secondaryColor;
    /**
     * The showOthersPaymentMethod property
     */
    private Boolean showOthersPaymentMethod;
    /**
     * The storeIdentityDocumentScanConnectorPackage property
     */
    private Boolean storeIdentityDocumentScanConnectorPackage;
    /**
     * The terrainTariffFormula property
     */
    private String terrainTariffFormula;
    /**
     * The thermalPrinterIp property
     */
    private String thermalPrinterIp;
    /**
     * The thermalPrinterPaperWidthMm property
     */
    private Double thermalPrinterPaperWidthMm;
    /**
     * The timeZone property
     */
    private String timeZone;
    /**
     * The validTaxPercentages property
     */
    private java.util.List<Double> validTaxPercentages;
    /**
     * The walletPassBackgroundFocusX property
     */
    private Double walletPassBackgroundFocusX;
    /**
     * The walletPassBackgroundFocusY property
     */
    private Double walletPassBackgroundFocusY;
    /**
     * The walletPassBackgroundRevision property
     */
    private Double walletPassBackgroundRevision;
    /**
     * The walletPassBackgroundS3Bucket property
     */
    private String walletPassBackgroundS3Bucket;
    /**
     * The walletPassBackgroundS3Key property
     */
    private String walletPassBackgroundS3Key;
    /**
     * Instantiates a new {@link DeleteWalletPassBackground} and sets the default values.
     */
    public DeleteWalletPassBackground() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeleteWalletPassBackground}
     */
    @jakarta.annotation.Nonnull
    public static DeleteWalletPassBackground createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeleteWalletPassBackground();
    }
    /**
     * Gets the accessPointLocation property value. The accessPointLocation property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getAccessPointLocation() {
        return this.accessPointLocation;
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return eu.tillor.sdk.internal.Json.nativeValues(this.additionalData);
    }
    /**
     * Gets the allTasksViewDefinition property value. The allTasksViewDefinition property
     * @return a {@link DeleteWalletPassBackgroundAllTasksViewDefinition}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundAllTasksViewDefinition getAllTasksViewDefinition() {
        return this.allTasksViewDefinition;
    }
    /**
     * Gets the autoGenerateUtilityInvoicesMinimumAmount property value. The autoGenerateUtilityInvoicesMinimumAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoGenerateUtilityInvoicesMinimumAmount() {
        return this.autoGenerateUtilityInvoicesMinimumAmount;
    }
    /**
     * Gets the autoPrintIdentityDocumentScanOnLink property value. The autoPrintIdentityDocumentScanOnLink property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoPrintIdentityDocumentScanOnLink() {
        return this.autoPrintIdentityDocumentScanOnLink;
    }
    /**
     * Gets the autoPrintInvoiceOnPaid property value. The autoPrintInvoiceOnPaid property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoPrintInvoiceOnPaid() {
        return this.autoPrintInvoiceOnPaid;
    }
    /**
     * Gets the cashPaymentMaxAmount property value. The cashPaymentMaxAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCashPaymentMaxAmount() {
        return this.cashPaymentMaxAmount;
    }
    /**
     * Gets the customerPortalEnabled property value. The customerPortalEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCustomerPortalEnabled() {
        return this.customerPortalEnabled;
    }
    /**
     * Gets the defaultCountry property value. The defaultCountry property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDefaultCountry() {
        return this.defaultCountry;
    }
    /**
     * Gets the defaultManualBankTransferReminder property value. The defaultManualBankTransferReminder property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDefaultManualBankTransferReminder() {
        return this.defaultManualBankTransferReminder;
    }
    /**
     * Gets the emailFrom property value. The emailFrom property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmailFrom() {
        return this.emailFrom;
    }
    /**
     * Gets the featureFlags property value. The featureFlags property
     * @return a {@link DeleteWalletPassBackgroundFeatureFlags}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundFeatureFlags getFeatureFlags() {
        return this.featureFlags;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(46);
        deserializerMap.put("accessPointLocation", (n) -> { this.setAccessPointLocation(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("allTasksViewDefinition", (n) -> { this.setAllTasksViewDefinition(n.getObjectValue(DeleteWalletPassBackgroundAllTasksViewDefinition::createFromDiscriminatorValue)); });
        deserializerMap.put("autoGenerateUtilityInvoicesMinimumAmount", (n) -> { this.setAutoGenerateUtilityInvoicesMinimumAmount(n.getDoubleValue()); });
        deserializerMap.put("autoPrintIdentityDocumentScanOnLink", (n) -> { this.setAutoPrintIdentityDocumentScanOnLink(n.getBooleanValue()); });
        deserializerMap.put("autoPrintInvoiceOnPaid", (n) -> { this.setAutoPrintInvoiceOnPaid(n.getBooleanValue()); });
        deserializerMap.put("cashPaymentMaxAmount", (n) -> { this.setCashPaymentMaxAmount(n.getDoubleValue()); });
        deserializerMap.put("customerPortalEnabled", (n) -> { this.setCustomerPortalEnabled(n.getBooleanValue()); });
        deserializerMap.put("defaultCountry", (n) -> { this.setDefaultCountry(n.getStringValue()); });
        deserializerMap.put("defaultManualBankTransferReminder", (n) -> { this.setDefaultManualBankTransferReminder(n.getBooleanValue()); });
        deserializerMap.put("emailFrom", (n) -> { this.setEmailFrom(n.getStringValue()); });
        deserializerMap.put("featureFlags", (n) -> { this.setFeatureFlags(n.getObjectValue(DeleteWalletPassBackgroundFeatureFlags::createFromDiscriminatorValue)); });
        deserializerMap.put("headerColor", (n) -> { this.setHeaderColor(n.getStringValue()); });
        deserializerMap.put("invoiceDueDateDays", (n) -> { this.setInvoiceDueDateDays(n.getDoubleValue()); });
        deserializerMap.put("invoiceItemsPerPage", (n) -> { this.setInvoiceItemsPerPage(n.getDoubleValue()); });
        deserializerMap.put("invoicePdfShowGeneralTerms", (n) -> { this.setInvoicePdfShowGeneralTerms(n.getBooleanValue()); });
        deserializerMap.put("invoicePrintTimingByChannel", (n) -> { this.setInvoicePrintTimingByChannel(n.getObjectValue(DeleteWalletPassBackgroundInvoicePrintTimingByChannel::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceShowLineItemTaxDropdown", (n) -> { this.setInvoiceShowLineItemTaxDropdown(n.getBooleanValue()); });
        deserializerMap.put("invoiceShowTaxTable", (n) -> { this.setInvoiceShowTaxTable(n.getBooleanValue()); });
        deserializerMap.put("lprExitGraceDays", (n) -> { this.setLprExitGraceDays(n.getDoubleValue()); });
        deserializerMap.put("lprExitGraceEnabled", (n) -> { this.setLprExitGraceEnabled(n.getBooleanValue()); });
        deserializerMap.put("mapBearing", (n) -> { this.setMapBearing(n.getDoubleValue()); });
        deserializerMap.put("mapCenter", (n) -> { this.setMapCenter(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("nativeDeviceSounds", (n) -> { this.setNativeDeviceSounds(n.getObjectValue(DeleteWalletPassBackgroundNativeDeviceSounds::createFromDiscriminatorValue)); });
        deserializerMap.put("nfcTopUpProductId", (n) -> { this.setNfcTopUpProductId(n.getStringValue()); });
        deserializerMap.put("occupationRentPeriods", (n) -> { this.setOccupationRentPeriods(n.getCollectionOfObjectValues(DeleteWalletPassBackgroundOccupationRentPeriods::createFromDiscriminatorValue)); });
        deserializerMap.put("openingHoursSchedule", (n) -> { this.setOpeningHoursSchedule(n.getObjectValue(DeleteWalletPassBackgroundOpeningHoursSchedule::createFromDiscriminatorValue)); });
        deserializerMap.put("pausePrintQueueDuringSchoolHolidays", (n) -> { this.setPausePrintQueueDuringSchoolHolidays(n.getBooleanValue()); });
        deserializerMap.put("pdfPrintingEnabled", (n) -> { this.setPdfPrintingEnabled(n.getBooleanValue()); });
        deserializerMap.put("posTopUpMaxAmount", (n) -> { this.setPosTopUpMaxAmount(n.getDoubleValue()); });
        deserializerMap.put("primaryColor", (n) -> { this.setPrimaryColor(n.getStringValue()); });
        deserializerMap.put("printCutoffSchedule", (n) -> { this.setPrintCutoffSchedule(n.getObjectValue(DeleteWalletPassBackgroundPrintCutoffSchedule::createFromDiscriminatorValue)); });
        deserializerMap.put("printerIp", (n) -> { this.setPrinterIp(n.getStringValue()); });
        deserializerMap.put("printingPausedUntil", (n) -> { this.setPrintingPausedUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("secondaryColor", (n) -> { this.setSecondaryColor(n.getStringValue()); });
        deserializerMap.put("showOthersPaymentMethod", (n) -> { this.setShowOthersPaymentMethod(n.getBooleanValue()); });
        deserializerMap.put("storeIdentityDocumentScanConnectorPackage", (n) -> { this.setStoreIdentityDocumentScanConnectorPackage(n.getBooleanValue()); });
        deserializerMap.put("terrainTariffFormula", (n) -> { this.setTerrainTariffFormula(n.getStringValue()); });
        deserializerMap.put("thermalPrinterIp", (n) -> { this.setThermalPrinterIp(n.getStringValue()); });
        deserializerMap.put("thermalPrinterPaperWidthMm", (n) -> { this.setThermalPrinterPaperWidthMm(n.getDoubleValue()); });
        deserializerMap.put("timeZone", (n) -> { this.setTimeZone(n.getStringValue()); });
        deserializerMap.put("validTaxPercentages", (n) -> { this.setValidTaxPercentages(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("walletPassBackgroundFocusX", (n) -> { this.setWalletPassBackgroundFocusX(n.getDoubleValue()); });
        deserializerMap.put("walletPassBackgroundFocusY", (n) -> { this.setWalletPassBackgroundFocusY(n.getDoubleValue()); });
        deserializerMap.put("walletPassBackgroundRevision", (n) -> { this.setWalletPassBackgroundRevision(n.getDoubleValue()); });
        deserializerMap.put("walletPassBackgroundS3Bucket", (n) -> { this.setWalletPassBackgroundS3Bucket(n.getStringValue()); });
        deserializerMap.put("walletPassBackgroundS3Key", (n) -> { this.setWalletPassBackgroundS3Key(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the headerColor property value. The headerColor property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHeaderColor() {
        return this.headerColor;
    }
    /**
     * Gets the invoiceDueDateDays property value. The invoiceDueDateDays property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getInvoiceDueDateDays() {
        return this.invoiceDueDateDays;
    }
    /**
     * Gets the invoiceItemsPerPage property value. The invoiceItemsPerPage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getInvoiceItemsPerPage() {
        return this.invoiceItemsPerPage;
    }
    /**
     * Gets the invoicePdfShowGeneralTerms property value. The invoicePdfShowGeneralTerms property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getInvoicePdfShowGeneralTerms() {
        return this.invoicePdfShowGeneralTerms;
    }
    /**
     * Gets the invoicePrintTimingByChannel property value. The invoicePrintTimingByChannel property
     * @return a {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannel}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundInvoicePrintTimingByChannel getInvoicePrintTimingByChannel() {
        return this.invoicePrintTimingByChannel;
    }
    /**
     * Gets the invoiceShowLineItemTaxDropdown property value. The invoiceShowLineItemTaxDropdown property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getInvoiceShowLineItemTaxDropdown() {
        return this.invoiceShowLineItemTaxDropdown;
    }
    /**
     * Gets the invoiceShowTaxTable property value. The invoiceShowTaxTable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getInvoiceShowTaxTable() {
        return this.invoiceShowTaxTable;
    }
    /**
     * Gets the lprExitGraceDays property value. The lprExitGraceDays property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLprExitGraceDays() {
        return this.lprExitGraceDays;
    }
    /**
     * Gets the lprExitGraceEnabled property value. The lprExitGraceEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLprExitGraceEnabled() {
        return this.lprExitGraceEnabled;
    }
    /**
     * Gets the mapBearing property value. The mapBearing property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMapBearing() {
        return this.mapBearing;
    }
    /**
     * Gets the mapCenter property value. The mapCenter property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMapCenter() {
        return this.mapCenter;
    }
    /**
     * Gets the nativeDeviceSounds property value. The nativeDeviceSounds property
     * @return a {@link DeleteWalletPassBackgroundNativeDeviceSounds}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundNativeDeviceSounds getNativeDeviceSounds() {
        return this.nativeDeviceSounds;
    }
    /**
     * Gets the nfcTopUpProductId property value. The nfcTopUpProductId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcTopUpProductId() {
        return this.nfcTopUpProductId;
    }
    /**
     * Gets the occupationRentPeriods property value. The occupationRentPeriods property
     * @return a {@link java.util.List<DeleteWalletPassBackgroundOccupationRentPeriods>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DeleteWalletPassBackgroundOccupationRentPeriods> getOccupationRentPeriods() {
        return this.occupationRentPeriods;
    }
    /**
     * Gets the openingHoursSchedule property value. The openingHoursSchedule property
     * @return a {@link DeleteWalletPassBackgroundOpeningHoursSchedule}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundOpeningHoursSchedule getOpeningHoursSchedule() {
        return this.openingHoursSchedule;
    }
    /**
     * Gets the pausePrintQueueDuringSchoolHolidays property value. The pausePrintQueueDuringSchoolHolidays property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPausePrintQueueDuringSchoolHolidays() {
        return this.pausePrintQueueDuringSchoolHolidays;
    }
    /**
     * Gets the pdfPrintingEnabled property value. The pdfPrintingEnabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPdfPrintingEnabled() {
        return this.pdfPrintingEnabled;
    }
    /**
     * Gets the posTopUpMaxAmount property value. The posTopUpMaxAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPosTopUpMaxAmount() {
        return this.posTopUpMaxAmount;
    }
    /**
     * Gets the primaryColor property value. The primaryColor property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPrimaryColor() {
        return this.primaryColor;
    }
    /**
     * Gets the printCutoffSchedule property value. The printCutoffSchedule property
     * @return a {@link DeleteWalletPassBackgroundPrintCutoffSchedule}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundPrintCutoffSchedule getPrintCutoffSchedule() {
        return this.printCutoffSchedule;
    }
    /**
     * Gets the printerIp property value. The printerIp property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPrinterIp() {
        return this.printerIp;
    }
    /**
     * Gets the printingPausedUntil property value. The printingPausedUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPrintingPausedUntil() {
        return this.printingPausedUntil;
    }
    /**
     * Gets the secondaryColor property value. The secondaryColor property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSecondaryColor() {
        return this.secondaryColor;
    }
    /**
     * Gets the showOthersPaymentMethod property value. The showOthersPaymentMethod property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowOthersPaymentMethod() {
        return this.showOthersPaymentMethod;
    }
    /**
     * Gets the storeIdentityDocumentScanConnectorPackage property value. The storeIdentityDocumentScanConnectorPackage property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStoreIdentityDocumentScanConnectorPackage() {
        return this.storeIdentityDocumentScanConnectorPackage;
    }
    /**
     * Gets the terrainTariffFormula property value. The terrainTariffFormula property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTariffFormula() {
        return this.terrainTariffFormula;
    }
    /**
     * Gets the thermalPrinterIp property value. The thermalPrinterIp property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getThermalPrinterIp() {
        return this.thermalPrinterIp;
    }
    /**
     * Gets the thermalPrinterPaperWidthMm property value. The thermalPrinterPaperWidthMm property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getThermalPrinterPaperWidthMm() {
        return this.thermalPrinterPaperWidthMm;
    }
    /**
     * Gets the timeZone property value. The timeZone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTimeZone() {
        return this.timeZone;
    }
    /**
     * Gets the validTaxPercentages property value. The validTaxPercentages property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getValidTaxPercentages() {
        return this.validTaxPercentages;
    }
    /**
     * Gets the walletPassBackgroundFocusX property value. The walletPassBackgroundFocusX property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWalletPassBackgroundFocusX() {
        return this.walletPassBackgroundFocusX;
    }
    /**
     * Gets the walletPassBackgroundFocusY property value. The walletPassBackgroundFocusY property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWalletPassBackgroundFocusY() {
        return this.walletPassBackgroundFocusY;
    }
    /**
     * Gets the walletPassBackgroundRevision property value. The walletPassBackgroundRevision property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWalletPassBackgroundRevision() {
        return this.walletPassBackgroundRevision;
    }
    /**
     * Gets the walletPassBackgroundS3Bucket property value. The walletPassBackgroundS3Bucket property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWalletPassBackgroundS3Bucket() {
        return this.walletPassBackgroundS3Bucket;
    }
    /**
     * Gets the walletPassBackgroundS3Key property value. The walletPassBackgroundS3Key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWalletPassBackgroundS3Key() {
        return this.walletPassBackgroundS3Key;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accessPointLocation", eu.tillor.sdk.internal.Json.toNode(this.getAccessPointLocation()));
        writer.writeObjectValue("allTasksViewDefinition", this.getAllTasksViewDefinition());
        writer.writeDoubleValue("autoGenerateUtilityInvoicesMinimumAmount", this.getAutoGenerateUtilityInvoicesMinimumAmount());
        writer.writeBooleanValue("autoPrintIdentityDocumentScanOnLink", this.getAutoPrintIdentityDocumentScanOnLink());
        writer.writeBooleanValue("autoPrintInvoiceOnPaid", this.getAutoPrintInvoiceOnPaid());
        writer.writeDoubleValue("cashPaymentMaxAmount", this.getCashPaymentMaxAmount());
        writer.writeBooleanValue("customerPortalEnabled", this.getCustomerPortalEnabled());
        writer.writeStringValue("defaultCountry", this.getDefaultCountry());
        writer.writeBooleanValue("defaultManualBankTransferReminder", this.getDefaultManualBankTransferReminder());
        writer.writeStringValue("emailFrom", this.getEmailFrom());
        writer.writeObjectValue("featureFlags", this.getFeatureFlags());
        writer.writeStringValue("headerColor", this.getHeaderColor());
        writer.writeDoubleValue("invoiceDueDateDays", this.getInvoiceDueDateDays());
        writer.writeDoubleValue("invoiceItemsPerPage", this.getInvoiceItemsPerPage());
        writer.writeBooleanValue("invoicePdfShowGeneralTerms", this.getInvoicePdfShowGeneralTerms());
        writer.writeObjectValue("invoicePrintTimingByChannel", this.getInvoicePrintTimingByChannel());
        writer.writeBooleanValue("invoiceShowLineItemTaxDropdown", this.getInvoiceShowLineItemTaxDropdown());
        writer.writeBooleanValue("invoiceShowTaxTable", this.getInvoiceShowTaxTable());
        writer.writeDoubleValue("lprExitGraceDays", this.getLprExitGraceDays());
        writer.writeBooleanValue("lprExitGraceEnabled", this.getLprExitGraceEnabled());
        writer.writeDoubleValue("mapBearing", this.getMapBearing());
        writer.writeObjectValue("mapCenter", eu.tillor.sdk.internal.Json.toNode(this.getMapCenter()));
        writer.writeObjectValue("nativeDeviceSounds", this.getNativeDeviceSounds());
        writer.writeStringValue("nfcTopUpProductId", this.getNfcTopUpProductId());
        writer.writeCollectionOfObjectValues("occupationRentPeriods", this.getOccupationRentPeriods());
        writer.writeObjectValue("openingHoursSchedule", this.getOpeningHoursSchedule());
        writer.writeBooleanValue("pausePrintQueueDuringSchoolHolidays", this.getPausePrintQueueDuringSchoolHolidays());
        writer.writeBooleanValue("pdfPrintingEnabled", this.getPdfPrintingEnabled());
        writer.writeDoubleValue("posTopUpMaxAmount", this.getPosTopUpMaxAmount());
        writer.writeStringValue("primaryColor", this.getPrimaryColor());
        writer.writeObjectValue("printCutoffSchedule", this.getPrintCutoffSchedule());
        writer.writeStringValue("printerIp", this.getPrinterIp());
        writer.writeOffsetDateTimeValue("printingPausedUntil", this.getPrintingPausedUntil());
        writer.writeStringValue("secondaryColor", this.getSecondaryColor());
        writer.writeBooleanValue("showOthersPaymentMethod", this.getShowOthersPaymentMethod());
        writer.writeBooleanValue("storeIdentityDocumentScanConnectorPackage", this.getStoreIdentityDocumentScanConnectorPackage());
        writer.writeStringValue("terrainTariffFormula", this.getTerrainTariffFormula());
        writer.writeStringValue("thermalPrinterIp", this.getThermalPrinterIp());
        writer.writeDoubleValue("thermalPrinterPaperWidthMm", this.getThermalPrinterPaperWidthMm());
        writer.writeStringValue("timeZone", this.getTimeZone());
        writer.writeCollectionOfPrimitiveValues("validTaxPercentages", this.getValidTaxPercentages());
        writer.writeDoubleValue("walletPassBackgroundFocusX", this.getWalletPassBackgroundFocusX());
        writer.writeDoubleValue("walletPassBackgroundFocusY", this.getWalletPassBackgroundFocusY());
        writer.writeDoubleValue("walletPassBackgroundRevision", this.getWalletPassBackgroundRevision());
        writer.writeStringValue("walletPassBackgroundS3Bucket", this.getWalletPassBackgroundS3Bucket());
        writer.writeStringValue("walletPassBackgroundS3Key", this.getWalletPassBackgroundS3Key());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessPointLocation property value. The accessPointLocation property
     * @param value Value to set for the accessPointLocation property.
     */
    public void setAccessPointLocation(@jakarta.annotation.Nullable final Object value) {
        this.accessPointLocation = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the allTasksViewDefinition property value. The allTasksViewDefinition property
     * @param value Value to set for the allTasksViewDefinition property.
     */
    public void setAllTasksViewDefinition(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundAllTasksViewDefinition value) {
        this.allTasksViewDefinition = value;
    }
    /**
     * Sets the autoGenerateUtilityInvoicesMinimumAmount property value. The autoGenerateUtilityInvoicesMinimumAmount property
     * @param value Value to set for the autoGenerateUtilityInvoicesMinimumAmount property.
     */
    public void setAutoGenerateUtilityInvoicesMinimumAmount(@jakarta.annotation.Nullable final Double value) {
        this.autoGenerateUtilityInvoicesMinimumAmount = value;
    }
    /**
     * Sets the autoPrintIdentityDocumentScanOnLink property value. The autoPrintIdentityDocumentScanOnLink property
     * @param value Value to set for the autoPrintIdentityDocumentScanOnLink property.
     */
    public void setAutoPrintIdentityDocumentScanOnLink(@jakarta.annotation.Nullable final Boolean value) {
        this.autoPrintIdentityDocumentScanOnLink = value;
    }
    /**
     * Sets the autoPrintInvoiceOnPaid property value. The autoPrintInvoiceOnPaid property
     * @param value Value to set for the autoPrintInvoiceOnPaid property.
     */
    public void setAutoPrintInvoiceOnPaid(@jakarta.annotation.Nullable final Boolean value) {
        this.autoPrintInvoiceOnPaid = value;
    }
    /**
     * Sets the cashPaymentMaxAmount property value. The cashPaymentMaxAmount property
     * @param value Value to set for the cashPaymentMaxAmount property.
     */
    public void setCashPaymentMaxAmount(@jakarta.annotation.Nullable final Double value) {
        this.cashPaymentMaxAmount = value;
    }
    /**
     * Sets the customerPortalEnabled property value. The customerPortalEnabled property
     * @param value Value to set for the customerPortalEnabled property.
     */
    public void setCustomerPortalEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.customerPortalEnabled = value;
    }
    /**
     * Sets the defaultCountry property value. The defaultCountry property
     * @param value Value to set for the defaultCountry property.
     */
    public void setDefaultCountry(@jakarta.annotation.Nullable final String value) {
        this.defaultCountry = value;
    }
    /**
     * Sets the defaultManualBankTransferReminder property value. The defaultManualBankTransferReminder property
     * @param value Value to set for the defaultManualBankTransferReminder property.
     */
    public void setDefaultManualBankTransferReminder(@jakarta.annotation.Nullable final Boolean value) {
        this.defaultManualBankTransferReminder = value;
    }
    /**
     * Sets the emailFrom property value. The emailFrom property
     * @param value Value to set for the emailFrom property.
     */
    public void setEmailFrom(@jakarta.annotation.Nullable final String value) {
        this.emailFrom = value;
    }
    /**
     * Sets the featureFlags property value. The featureFlags property
     * @param value Value to set for the featureFlags property.
     */
    public void setFeatureFlags(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundFeatureFlags value) {
        this.featureFlags = value;
    }
    /**
     * Sets the headerColor property value. The headerColor property
     * @param value Value to set for the headerColor property.
     */
    public void setHeaderColor(@jakarta.annotation.Nullable final String value) {
        this.headerColor = value;
    }
    /**
     * Sets the invoiceDueDateDays property value. The invoiceDueDateDays property
     * @param value Value to set for the invoiceDueDateDays property.
     */
    public void setInvoiceDueDateDays(@jakarta.annotation.Nullable final Double value) {
        this.invoiceDueDateDays = value;
    }
    /**
     * Sets the invoiceItemsPerPage property value. The invoiceItemsPerPage property
     * @param value Value to set for the invoiceItemsPerPage property.
     */
    public void setInvoiceItemsPerPage(@jakarta.annotation.Nullable final Double value) {
        this.invoiceItemsPerPage = value;
    }
    /**
     * Sets the invoicePdfShowGeneralTerms property value. The invoicePdfShowGeneralTerms property
     * @param value Value to set for the invoicePdfShowGeneralTerms property.
     */
    public void setInvoicePdfShowGeneralTerms(@jakarta.annotation.Nullable final Boolean value) {
        this.invoicePdfShowGeneralTerms = value;
    }
    /**
     * Sets the invoicePrintTimingByChannel property value. The invoicePrintTimingByChannel property
     * @param value Value to set for the invoicePrintTimingByChannel property.
     */
    public void setInvoicePrintTimingByChannel(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundInvoicePrintTimingByChannel value) {
        this.invoicePrintTimingByChannel = value;
    }
    /**
     * Sets the invoiceShowLineItemTaxDropdown property value. The invoiceShowLineItemTaxDropdown property
     * @param value Value to set for the invoiceShowLineItemTaxDropdown property.
     */
    public void setInvoiceShowLineItemTaxDropdown(@jakarta.annotation.Nullable final Boolean value) {
        this.invoiceShowLineItemTaxDropdown = value;
    }
    /**
     * Sets the invoiceShowTaxTable property value. The invoiceShowTaxTable property
     * @param value Value to set for the invoiceShowTaxTable property.
     */
    public void setInvoiceShowTaxTable(@jakarta.annotation.Nullable final Boolean value) {
        this.invoiceShowTaxTable = value;
    }
    /**
     * Sets the lprExitGraceDays property value. The lprExitGraceDays property
     * @param value Value to set for the lprExitGraceDays property.
     */
    public void setLprExitGraceDays(@jakarta.annotation.Nullable final Double value) {
        this.lprExitGraceDays = value;
    }
    /**
     * Sets the lprExitGraceEnabled property value. The lprExitGraceEnabled property
     * @param value Value to set for the lprExitGraceEnabled property.
     */
    public void setLprExitGraceEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.lprExitGraceEnabled = value;
    }
    /**
     * Sets the mapBearing property value. The mapBearing property
     * @param value Value to set for the mapBearing property.
     */
    public void setMapBearing(@jakarta.annotation.Nullable final Double value) {
        this.mapBearing = value;
    }
    /**
     * Sets the mapCenter property value. The mapCenter property
     * @param value Value to set for the mapCenter property.
     */
    public void setMapCenter(@jakarta.annotation.Nullable final Object value) {
        this.mapCenter = value;
    }
    /**
     * Sets the nativeDeviceSounds property value. The nativeDeviceSounds property
     * @param value Value to set for the nativeDeviceSounds property.
     */
    public void setNativeDeviceSounds(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundNativeDeviceSounds value) {
        this.nativeDeviceSounds = value;
    }
    /**
     * Sets the nfcTopUpProductId property value. The nfcTopUpProductId property
     * @param value Value to set for the nfcTopUpProductId property.
     */
    public void setNfcTopUpProductId(@jakarta.annotation.Nullable final String value) {
        this.nfcTopUpProductId = value;
    }
    /**
     * Sets the occupationRentPeriods property value. The occupationRentPeriods property
     * @param value Value to set for the occupationRentPeriods property.
     */
    public void setOccupationRentPeriods(@jakarta.annotation.Nullable final java.util.List<DeleteWalletPassBackgroundOccupationRentPeriods> value) {
        this.occupationRentPeriods = value;
    }
    /**
     * Sets the openingHoursSchedule property value. The openingHoursSchedule property
     * @param value Value to set for the openingHoursSchedule property.
     */
    public void setOpeningHoursSchedule(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundOpeningHoursSchedule value) {
        this.openingHoursSchedule = value;
    }
    /**
     * Sets the pausePrintQueueDuringSchoolHolidays property value. The pausePrintQueueDuringSchoolHolidays property
     * @param value Value to set for the pausePrintQueueDuringSchoolHolidays property.
     */
    public void setPausePrintQueueDuringSchoolHolidays(@jakarta.annotation.Nullable final Boolean value) {
        this.pausePrintQueueDuringSchoolHolidays = value;
    }
    /**
     * Sets the pdfPrintingEnabled property value. The pdfPrintingEnabled property
     * @param value Value to set for the pdfPrintingEnabled property.
     */
    public void setPdfPrintingEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.pdfPrintingEnabled = value;
    }
    /**
     * Sets the posTopUpMaxAmount property value. The posTopUpMaxAmount property
     * @param value Value to set for the posTopUpMaxAmount property.
     */
    public void setPosTopUpMaxAmount(@jakarta.annotation.Nullable final Double value) {
        this.posTopUpMaxAmount = value;
    }
    /**
     * Sets the primaryColor property value. The primaryColor property
     * @param value Value to set for the primaryColor property.
     */
    public void setPrimaryColor(@jakarta.annotation.Nullable final String value) {
        this.primaryColor = value;
    }
    /**
     * Sets the printCutoffSchedule property value. The printCutoffSchedule property
     * @param value Value to set for the printCutoffSchedule property.
     */
    public void setPrintCutoffSchedule(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundPrintCutoffSchedule value) {
        this.printCutoffSchedule = value;
    }
    /**
     * Sets the printerIp property value. The printerIp property
     * @param value Value to set for the printerIp property.
     */
    public void setPrinterIp(@jakarta.annotation.Nullable final String value) {
        this.printerIp = value;
    }
    /**
     * Sets the printingPausedUntil property value. The printingPausedUntil property
     * @param value Value to set for the printingPausedUntil property.
     */
    public void setPrintingPausedUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.printingPausedUntil = value;
    }
    /**
     * Sets the secondaryColor property value. The secondaryColor property
     * @param value Value to set for the secondaryColor property.
     */
    public void setSecondaryColor(@jakarta.annotation.Nullable final String value) {
        this.secondaryColor = value;
    }
    /**
     * Sets the showOthersPaymentMethod property value. The showOthersPaymentMethod property
     * @param value Value to set for the showOthersPaymentMethod property.
     */
    public void setShowOthersPaymentMethod(@jakarta.annotation.Nullable final Boolean value) {
        this.showOthersPaymentMethod = value;
    }
    /**
     * Sets the storeIdentityDocumentScanConnectorPackage property value. The storeIdentityDocumentScanConnectorPackage property
     * @param value Value to set for the storeIdentityDocumentScanConnectorPackage property.
     */
    public void setStoreIdentityDocumentScanConnectorPackage(@jakarta.annotation.Nullable final Boolean value) {
        this.storeIdentityDocumentScanConnectorPackage = value;
    }
    /**
     * Sets the terrainTariffFormula property value. The terrainTariffFormula property
     * @param value Value to set for the terrainTariffFormula property.
     */
    public void setTerrainTariffFormula(@jakarta.annotation.Nullable final String value) {
        this.terrainTariffFormula = value;
    }
    /**
     * Sets the thermalPrinterIp property value. The thermalPrinterIp property
     * @param value Value to set for the thermalPrinterIp property.
     */
    public void setThermalPrinterIp(@jakarta.annotation.Nullable final String value) {
        this.thermalPrinterIp = value;
    }
    /**
     * Sets the thermalPrinterPaperWidthMm property value. The thermalPrinterPaperWidthMm property
     * @param value Value to set for the thermalPrinterPaperWidthMm property.
     */
    public void setThermalPrinterPaperWidthMm(@jakarta.annotation.Nullable final Double value) {
        this.thermalPrinterPaperWidthMm = value;
    }
    /**
     * Sets the timeZone property value. The timeZone property
     * @param value Value to set for the timeZone property.
     */
    public void setTimeZone(@jakarta.annotation.Nullable final String value) {
        this.timeZone = value;
    }
    /**
     * Sets the validTaxPercentages property value. The validTaxPercentages property
     * @param value Value to set for the validTaxPercentages property.
     */
    public void setValidTaxPercentages(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.validTaxPercentages = value;
    }
    /**
     * Sets the walletPassBackgroundFocusX property value. The walletPassBackgroundFocusX property
     * @param value Value to set for the walletPassBackgroundFocusX property.
     */
    public void setWalletPassBackgroundFocusX(@jakarta.annotation.Nullable final Double value) {
        this.walletPassBackgroundFocusX = value;
    }
    /**
     * Sets the walletPassBackgroundFocusY property value. The walletPassBackgroundFocusY property
     * @param value Value to set for the walletPassBackgroundFocusY property.
     */
    public void setWalletPassBackgroundFocusY(@jakarta.annotation.Nullable final Double value) {
        this.walletPassBackgroundFocusY = value;
    }
    /**
     * Sets the walletPassBackgroundRevision property value. The walletPassBackgroundRevision property
     * @param value Value to set for the walletPassBackgroundRevision property.
     */
    public void setWalletPassBackgroundRevision(@jakarta.annotation.Nullable final Double value) {
        this.walletPassBackgroundRevision = value;
    }
    /**
     * Sets the walletPassBackgroundS3Bucket property value. The walletPassBackgroundS3Bucket property
     * @param value Value to set for the walletPassBackgroundS3Bucket property.
     */
    public void setWalletPassBackgroundS3Bucket(@jakarta.annotation.Nullable final String value) {
        this.walletPassBackgroundS3Bucket = value;
    }
    /**
     * Sets the walletPassBackgroundS3Key property value. The walletPassBackgroundS3Key property
     * @param value Value to set for the walletPassBackgroundS3Key property.
     */
    public void setWalletPassBackgroundS3Key(@jakarta.annotation.Nullable final String value) {
        this.walletPassBackgroundS3Key = value;
    }
}
