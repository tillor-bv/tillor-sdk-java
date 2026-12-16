package eu.tillor.sdk.generated.orgs.item.customers.item.mandates;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandatesPostResponseMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The agreementId property
     */
    private String agreementId;
    /**
     * The authorizationUrl property
     */
    private Object authorizationUrl;
    /**
     * Instantiates a new {@link MandatesPostResponseMember2} and sets the default values.
     */
    public MandatesPostResponseMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MandatesPostResponseMember2}
     */
    @jakarta.annotation.Nonnull
    public static MandatesPostResponseMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MandatesPostResponseMember2();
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
     * Gets the agreementId property value. The agreementId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAgreementId() {
        return this.agreementId;
    }
    /**
     * Gets the authorizationUrl property value. The authorizationUrl property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getAuthorizationUrl() {
        return this.authorizationUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("agreementId", (n) -> { this.setAgreementId(n.getStringValue()); });
        deserializerMap.put("authorizationUrl", (n) -> { this.setAuthorizationUrl(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("agreementId", this.getAgreementId());
        writer.writeObjectValue("authorizationUrl", eu.tillor.sdk.internal.Json.toNode(this.getAuthorizationUrl()));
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
     * Sets the agreementId property value. The agreementId property
     * @param value Value to set for the agreementId property.
     */
    public void setAgreementId(@jakarta.annotation.Nullable final String value) {
        this.agreementId = value;
    }
    /**
     * Sets the authorizationUrl property value. The authorizationUrl property
     * @param value Value to set for the authorizationUrl property.
     */
    public void setAuthorizationUrl(@jakarta.annotation.Nullable final Object value) {
        this.authorizationUrl = value;
    }
}
