package eu.tillor.sdk.generated.orgs.item.admisol.custopendocs;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustOpenDocsGetResponseADMISOL implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The DOC property
     */
    private java.util.List<CustOpenDocsGetResponseADMISOLDOC> dOC;
    /**
     * Instantiates a new {@link CustOpenDocsGetResponseADMISOL} and sets the default values.
     */
    public CustOpenDocsGetResponseADMISOL() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustOpenDocsGetResponseADMISOL}
     */
    @jakarta.annotation.Nonnull
    public static CustOpenDocsGetResponseADMISOL createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustOpenDocsGetResponseADMISOL();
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
     * Gets the DOC property value. The DOC property
     * @return a {@link java.util.List<CustOpenDocsGetResponseADMISOLDOC>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustOpenDocsGetResponseADMISOLDOC> getDOC() {
        return this.dOC;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("DOC", (n) -> { this.setDOC(n.getCollectionOfObjectValues(CustOpenDocsGetResponseADMISOLDOC::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("DOC", this.getDOC());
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
     * Sets the DOC property value. The DOC property
     * @param value Value to set for the DOC property.
     */
    public void setDOC(@jakarta.annotation.Nullable final java.util.List<CustOpenDocsGetResponseADMISOLDOC> value) {
        this.dOC = value;
    }
}
