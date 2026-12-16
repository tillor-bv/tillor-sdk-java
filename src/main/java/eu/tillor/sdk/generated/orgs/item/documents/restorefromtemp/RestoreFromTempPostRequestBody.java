package eu.tillor.sdk.generated.orgs.item.documents.restorefromtemp;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RestoreFromTempPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The archive property
     */
    private Boolean archive;
    /**
     * The contentType property
     */
    private String contentType;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The filename property
     */
    private String filename;
    /**
     * The name property
     */
    private String name;
    /**
     * The restoredFromDocumentId property
     */
    private String restoredFromDocumentId;
    /**
     * The source property
     */
    private String source;
    /**
     * The tempKey property
     */
    private String tempKey;
    /**
     * The userMetadata property
     */
    private RestoreFromTempPostRequestBodyUserMetadata userMetadata;
    /**
     * Instantiates a new {@link RestoreFromTempPostRequestBody} and sets the default values.
     */
    public RestoreFromTempPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RestoreFromTempPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static RestoreFromTempPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RestoreFromTempPostRequestBody();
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
     * Gets the archive property value. The archive property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getArchive() {
        return this.archive;
    }
    /**
     * Gets the contentType property value. The contentType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContentType() {
        return this.contentType;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("archive", (n) -> { this.setArchive(n.getBooleanValue()); });
        deserializerMap.put("contentType", (n) -> { this.setContentType(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("filename", (n) -> { this.setFilename(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("restoredFromDocumentId", (n) -> { this.setRestoredFromDocumentId(n.getStringValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getStringValue()); });
        deserializerMap.put("tempKey", (n) -> { this.setTempKey(n.getStringValue()); });
        deserializerMap.put("userMetadata", (n) -> { this.setUserMetadata(n.getObjectValue(RestoreFromTempPostRequestBodyUserMetadata::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the filename property value. The filename property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFilename() {
        return this.filename;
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
     * Gets the restoredFromDocumentId property value. The restoredFromDocumentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRestoredFromDocumentId() {
        return this.restoredFromDocumentId;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSource() {
        return this.source;
    }
    /**
     * Gets the tempKey property value. The tempKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTempKey() {
        return this.tempKey;
    }
    /**
     * Gets the userMetadata property value. The userMetadata property
     * @return a {@link RestoreFromTempPostRequestBodyUserMetadata}
     */
    @jakarta.annotation.Nullable
    public RestoreFromTempPostRequestBodyUserMetadata getUserMetadata() {
        return this.userMetadata;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("archive", this.getArchive());
        writer.writeStringValue("contentType", this.getContentType());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("filename", this.getFilename());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("restoredFromDocumentId", this.getRestoredFromDocumentId());
        writer.writeStringValue("source", this.getSource());
        writer.writeStringValue("tempKey", this.getTempKey());
        writer.writeObjectValue("userMetadata", this.getUserMetadata());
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
     * Sets the archive property value. The archive property
     * @param value Value to set for the archive property.
     */
    public void setArchive(@jakarta.annotation.Nullable final Boolean value) {
        this.archive = value;
    }
    /**
     * Sets the contentType property value. The contentType property
     * @param value Value to set for the contentType property.
     */
    public void setContentType(@jakarta.annotation.Nullable final String value) {
        this.contentType = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the filename property value. The filename property
     * @param value Value to set for the filename property.
     */
    public void setFilename(@jakarta.annotation.Nullable final String value) {
        this.filename = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the restoredFromDocumentId property value. The restoredFromDocumentId property
     * @param value Value to set for the restoredFromDocumentId property.
     */
    public void setRestoredFromDocumentId(@jakarta.annotation.Nullable final String value) {
        this.restoredFromDocumentId = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final String value) {
        this.source = value;
    }
    /**
     * Sets the tempKey property value. The tempKey property
     * @param value Value to set for the tempKey property.
     */
    public void setTempKey(@jakarta.annotation.Nullable final String value) {
        this.tempKey = value;
    }
    /**
     * Sets the userMetadata property value. The userMetadata property
     * @param value Value to set for the userMetadata property.
     */
    public void setUserMetadata(@jakarta.annotation.Nullable final RestoreFromTempPostRequestBodyUserMetadata value) {
        this.userMetadata = value;
    }
}
