package eu.tillor.sdk.generated.orgs.item.organization.memberships;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=organization`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MembershipsGetResponseItemsOrganization implements AdditionalDataHolder, Parsable {
    /**
     * The accountantEmails property
     */
    private java.util.List<String> accountantEmails;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The address property
     */
    private String address;
    /**
     * The autoAssignToOrganization property
     */
    private Boolean autoAssignToOrganization;
    /**
     * The backgroundImage property
     */
    private String backgroundImage;
    /**
     * The bic property
     */
    private String bic;
    /**
     * The city property
     */
    private String city;
    /**
     * The country property
     */
    private String country;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The email property
     */
    private String email;
    /**
     * The iban property
     */
    private String iban;
    /**
     * The id property
     */
    private String id;
    /**
     * The isDemo property
     */
    private Boolean isDemo;
    /**
     * The legalForm property
     */
    private String legalForm;
    /**
     * The legalName property
     */
    private String legalName;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The logo property
     */
    private String logo;
    /**
     * The maintenanceMode property
     */
    private Boolean maintenanceMode;
    /**
     * The name property
     */
    private String name;
    /**
     * The phone property
     */
    private String phone;
    /**
     * The supportEmail property
     */
    private String supportEmail;
    /**
     * The tenantIds property
     */
    private java.util.List<String> tenantIds;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The vatNumber property
     */
    private String vatNumber;
    /**
     * The website property
     */
    private String website;
    /**
     * The zipCode property
     */
    private String zipCode;
    /**
     * Instantiates a new {@link MembershipsGetResponseItemsOrganization} and sets the default values.
     */
    public MembershipsGetResponseItemsOrganization() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MembershipsGetResponseItemsOrganization}
     */
    @jakarta.annotation.Nonnull
    public static MembershipsGetResponseItemsOrganization createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MembershipsGetResponseItemsOrganization();
    }
    /**
     * Gets the accountantEmails property value. The accountantEmails property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAccountantEmails() {
        return this.accountantEmails;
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
     * Gets the address property value. The address property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAddress() {
        return this.address;
    }
    /**
     * Gets the autoAssignToOrganization property value. The autoAssignToOrganization property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoAssignToOrganization() {
        return this.autoAssignToOrganization;
    }
    /**
     * Gets the backgroundImage property value. The backgroundImage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBackgroundImage() {
        return this.backgroundImage;
    }
    /**
     * Gets the bic property value. The bic property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBic() {
        return this.bic;
    }
    /**
     * Gets the city property value. The city property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCity() {
        return this.city;
    }
    /**
     * Gets the country property value. The country property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountry() {
        return this.country;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(26);
        deserializerMap.put("accountantEmails", (n) -> { this.setAccountantEmails(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("address", (n) -> { this.setAddress(n.getStringValue()); });
        deserializerMap.put("autoAssignToOrganization", (n) -> { this.setAutoAssignToOrganization(n.getBooleanValue()); });
        deserializerMap.put("backgroundImage", (n) -> { this.setBackgroundImage(n.getStringValue()); });
        deserializerMap.put("bic", (n) -> { this.setBic(n.getStringValue()); });
        deserializerMap.put("city", (n) -> { this.setCity(n.getStringValue()); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDemo", (n) -> { this.setIsDemo(n.getBooleanValue()); });
        deserializerMap.put("legalForm", (n) -> { this.setLegalForm(n.getStringValue()); });
        deserializerMap.put("legalName", (n) -> { this.setLegalName(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("logo", (n) -> { this.setLogo(n.getStringValue()); });
        deserializerMap.put("maintenanceMode", (n) -> { this.setMaintenanceMode(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("supportEmail", (n) -> { this.setSupportEmail(n.getStringValue()); });
        deserializerMap.put("tenantIds", (n) -> { this.setTenantIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("vatNumber", (n) -> { this.setVatNumber(n.getStringValue()); });
        deserializerMap.put("website", (n) -> { this.setWebsite(n.getStringValue()); });
        deserializerMap.put("zipCode", (n) -> { this.setZipCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIban() {
        return this.iban;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the isDemo property value. The isDemo property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsDemo() {
        return this.isDemo;
    }
    /**
     * Gets the legalForm property value. The legalForm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLegalForm() {
        return this.legalForm;
    }
    /**
     * Gets the legalName property value. The legalName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLegalName() {
        return this.legalName;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocale() {
        return this.locale;
    }
    /**
     * Gets the logo property value. The logo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLogo() {
        return this.logo;
    }
    /**
     * Gets the maintenanceMode property value. The maintenanceMode property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMaintenanceMode() {
        return this.maintenanceMode;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the supportEmail property value. The supportEmail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSupportEmail() {
        return this.supportEmail;
    }
    /**
     * Gets the tenantIds property value. The tenantIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTenantIds() {
        return this.tenantIds;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the vatNumber property value. The vatNumber property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVatNumber() {
        return this.vatNumber;
    }
    /**
     * Gets the website property value. The website property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getWebsite() {
        return this.website;
    }
    /**
     * Gets the zipCode property value. The zipCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getZipCode() {
        return this.zipCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("accountantEmails", this.getAccountantEmails());
        writer.writeStringValue("address", this.getAddress());
        writer.writeBooleanValue("autoAssignToOrganization", this.getAutoAssignToOrganization());
        writer.writeStringValue("backgroundImage", this.getBackgroundImage());
        writer.writeStringValue("bic", this.getBic());
        writer.writeStringValue("city", this.getCity());
        writer.writeStringValue("country", this.getCountry());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("email", this.getEmail());
        writer.writeStringValue("iban", this.getIban());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDemo", this.getIsDemo());
        writer.writeStringValue("legalForm", this.getLegalForm());
        writer.writeStringValue("legalName", this.getLegalName());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeStringValue("logo", this.getLogo());
        writer.writeBooleanValue("maintenanceMode", this.getMaintenanceMode());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("phone", this.getPhone());
        writer.writeStringValue("supportEmail", this.getSupportEmail());
        writer.writeCollectionOfPrimitiveValues("tenantIds", this.getTenantIds());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("vatNumber", this.getVatNumber());
        writer.writeStringValue("website", this.getWebsite());
        writer.writeStringValue("zipCode", this.getZipCode());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accountantEmails property value. The accountantEmails property
     * @param value Value to set for the accountantEmails property.
     */
    public void setAccountantEmails(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.accountantEmails = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the address property value. The address property
     * @param value Value to set for the address property.
     */
    public void setAddress(@jakarta.annotation.Nullable final String value) {
        this.address = value;
    }
    /**
     * Sets the autoAssignToOrganization property value. The autoAssignToOrganization property
     * @param value Value to set for the autoAssignToOrganization property.
     */
    public void setAutoAssignToOrganization(@jakarta.annotation.Nullable final Boolean value) {
        this.autoAssignToOrganization = value;
    }
    /**
     * Sets the backgroundImage property value. The backgroundImage property
     * @param value Value to set for the backgroundImage property.
     */
    public void setBackgroundImage(@jakarta.annotation.Nullable final String value) {
        this.backgroundImage = value;
    }
    /**
     * Sets the bic property value. The bic property
     * @param value Value to set for the bic property.
     */
    public void setBic(@jakarta.annotation.Nullable final String value) {
        this.bic = value;
    }
    /**
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final String value) {
        this.city = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
        this.country = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final String value) {
        this.iban = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isDemo property value. The isDemo property
     * @param value Value to set for the isDemo property.
     */
    public void setIsDemo(@jakarta.annotation.Nullable final Boolean value) {
        this.isDemo = value;
    }
    /**
     * Sets the legalForm property value. The legalForm property
     * @param value Value to set for the legalForm property.
     */
    public void setLegalForm(@jakarta.annotation.Nullable final String value) {
        this.legalForm = value;
    }
    /**
     * Sets the legalName property value. The legalName property
     * @param value Value to set for the legalName property.
     */
    public void setLegalName(@jakarta.annotation.Nullable final String value) {
        this.legalName = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the logo property value. The logo property
     * @param value Value to set for the logo property.
     */
    public void setLogo(@jakarta.annotation.Nullable final String value) {
        this.logo = value;
    }
    /**
     * Sets the maintenanceMode property value. The maintenanceMode property
     * @param value Value to set for the maintenanceMode property.
     */
    public void setMaintenanceMode(@jakarta.annotation.Nullable final Boolean value) {
        this.maintenanceMode = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the supportEmail property value. The supportEmail property
     * @param value Value to set for the supportEmail property.
     */
    public void setSupportEmail(@jakarta.annotation.Nullable final String value) {
        this.supportEmail = value;
    }
    /**
     * Sets the tenantIds property value. The tenantIds property
     * @param value Value to set for the tenantIds property.
     */
    public void setTenantIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.tenantIds = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the vatNumber property value. The vatNumber property
     * @param value Value to set for the vatNumber property.
     */
    public void setVatNumber(@jakarta.annotation.Nullable final String value) {
        this.vatNumber = value;
    }
    /**
     * Sets the website property value. The website property
     * @param value Value to set for the website property.
     */
    public void setWebsite(@jakarta.annotation.Nullable final String value) {
        this.website = value;
    }
    /**
     * Sets the zipCode property value. The zipCode property
     * @param value Value to set for the zipCode property.
     */
    public void setZipCode(@jakarta.annotation.Nullable final String value) {
        this.zipCode = value;
    }
}
