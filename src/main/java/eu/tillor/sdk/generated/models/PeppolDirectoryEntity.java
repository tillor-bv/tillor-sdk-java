package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PeppolDirectoryEntity implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The additionalInfo property
     */
    private String additionalInfo;
    /**
     * The countryCode property
     */
    private String countryCode;
    /**
     * The geoInfo property
     */
    private String geoInfo;
    /**
     * The identifiers property
     */
    private java.util.List<PeppolDirectoryEntityIdentifiers> identifiers;
    /**
     * The name property
     */
    private java.util.List<PeppolDirectoryEntityName> name;
    /**
     * The regDate property
     */
    private String regDate;
    /**
     * The websites property
     */
    private java.util.List<String> websites;
    /**
     * Instantiates a new {@link PeppolDirectoryEntity} and sets the default values.
     */
    public PeppolDirectoryEntity() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PeppolDirectoryEntity}
     */
    @jakarta.annotation.Nonnull
    public static PeppolDirectoryEntity createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PeppolDirectoryEntity();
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
     * Gets the additionalInfo property value. The additionalInfo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAdditionalInfo() {
        return this.additionalInfo;
    }
    /**
     * Gets the countryCode property value. The countryCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountryCode() {
        return this.countryCode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("additionalInfo", (n) -> { this.setAdditionalInfo(n.getStringValue()); });
        deserializerMap.put("countryCode", (n) -> { this.setCountryCode(n.getStringValue()); });
        deserializerMap.put("geoInfo", (n) -> { this.setGeoInfo(n.getStringValue()); });
        deserializerMap.put("identifiers", (n) -> { this.setIdentifiers(n.getCollectionOfObjectValues(PeppolDirectoryEntityIdentifiers::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getCollectionOfObjectValues(PeppolDirectoryEntityName::createFromDiscriminatorValue)); });
        deserializerMap.put("regDate", (n) -> { this.setRegDate(n.getStringValue()); });
        deserializerMap.put("websites", (n) -> { this.setWebsites(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the geoInfo property value. The geoInfo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGeoInfo() {
        return this.geoInfo;
    }
    /**
     * Gets the identifiers property value. The identifiers property
     * @return a {@link java.util.List<PeppolDirectoryEntityIdentifiers>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PeppolDirectoryEntityIdentifiers> getIdentifiers() {
        return this.identifiers;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link java.util.List<PeppolDirectoryEntityName>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PeppolDirectoryEntityName> getName() {
        return this.name;
    }
    /**
     * Gets the regDate property value. The regDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRegDate() {
        return this.regDate;
    }
    /**
     * Gets the websites property value. The websites property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getWebsites() {
        return this.websites;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("additionalInfo", this.getAdditionalInfo());
        writer.writeStringValue("countryCode", this.getCountryCode());
        writer.writeStringValue("geoInfo", this.getGeoInfo());
        writer.writeCollectionOfObjectValues("identifiers", this.getIdentifiers());
        writer.writeCollectionOfObjectValues("name", this.getName());
        writer.writeStringValue("regDate", this.getRegDate());
        writer.writeCollectionOfPrimitiveValues("websites", this.getWebsites());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the additionalInfo property value. The additionalInfo property
     * @param value Value to set for the additionalInfo property.
     */
    public void setAdditionalInfo(@jakarta.annotation.Nullable final String value) {
        this.additionalInfo = value;
    }
    /**
     * Sets the countryCode property value. The countryCode property
     * @param value Value to set for the countryCode property.
     */
    public void setCountryCode(@jakarta.annotation.Nullable final String value) {
        this.countryCode = value;
    }
    /**
     * Sets the geoInfo property value. The geoInfo property
     * @param value Value to set for the geoInfo property.
     */
    public void setGeoInfo(@jakarta.annotation.Nullable final String value) {
        this.geoInfo = value;
    }
    /**
     * Sets the identifiers property value. The identifiers property
     * @param value Value to set for the identifiers property.
     */
    public void setIdentifiers(@jakarta.annotation.Nullable final java.util.List<PeppolDirectoryEntityIdentifiers> value) {
        this.identifiers = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final java.util.List<PeppolDirectoryEntityName> value) {
        this.name = value;
    }
    /**
     * Sets the regDate property value. The regDate property
     * @param value Value to set for the regDate property.
     */
    public void setRegDate(@jakarta.annotation.Nullable final String value) {
        this.regDate = value;
    }
    /**
     * Sets the websites property value. The websites property
     * @param value Value to set for the websites property.
     */
    public void setWebsites(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.websites = value;
    }
}
