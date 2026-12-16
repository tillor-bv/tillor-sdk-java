package eu.tillor.sdk.generated.orgs.item.admisol.custopendocs;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustOpenDocsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ADMISOL property
     */
    private CustOpenDocsGetResponseADMISOL aDMISOL;
    /**
     * The Xml property
     */
    private String xml;
    /**
     * Instantiates a new {@link CustOpenDocsGetResponse} and sets the default values.
     */
    public CustOpenDocsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustOpenDocsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CustOpenDocsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustOpenDocsGetResponse();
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
     * Gets the ADMISOL property value. The ADMISOL property
     * @return a {@link CustOpenDocsGetResponseADMISOL}
     */
    @jakarta.annotation.Nullable
    public CustOpenDocsGetResponseADMISOL getADMISOL() {
        return this.aDMISOL;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("ADMISOL", (n) -> { this.setADMISOL(n.getObjectValue(CustOpenDocsGetResponseADMISOL::createFromDiscriminatorValue)); });
        deserializerMap.put("?xml", (n) -> { this.setXml(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ?xml property value. The Xml property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getXml() {
        return this.xml;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("ADMISOL", this.getADMISOL());
        writer.writeStringValue("?xml", this.getXml());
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
     * Sets the ADMISOL property value. The ADMISOL property
     * @param value Value to set for the ADMISOL property.
     */
    public void setADMISOL(@jakarta.annotation.Nullable final CustOpenDocsGetResponseADMISOL value) {
        this.aDMISOL = value;
    }
    /**
     * Sets the ?xml property value. The Xml property
     * @param value Value to set for the ?xml property.
     */
    public void setXml(@jakarta.annotation.Nullable final String value) {
        this.xml = value;
    }
}
