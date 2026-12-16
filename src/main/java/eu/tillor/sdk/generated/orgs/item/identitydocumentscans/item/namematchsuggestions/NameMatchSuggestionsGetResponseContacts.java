package eu.tillor.sdk.generated.orgs.item.identitydocumentscans.item.namematchsuggestions;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NameMatchSuggestionsGetResponseContacts implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customer property
     */
    private NameMatchSuggestionsGetResponseContactsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The firstName property
     */
    private String firstName;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastName property
     */
    private String lastName;
    /**
     * The relation property
     */
    private NameMatchSuggestionsGetResponseContactsRelation relation;
    /**
     * The relationOther property
     */
    private String relationOther;
    /**
     * Instantiates a new {@link NameMatchSuggestionsGetResponseContacts} and sets the default values.
     */
    public NameMatchSuggestionsGetResponseContacts() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NameMatchSuggestionsGetResponseContacts}
     */
    @jakarta.annotation.Nonnull
    public static NameMatchSuggestionsGetResponseContacts createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NameMatchSuggestionsGetResponseContacts();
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
     * Gets the customer property value. The customer property
     * @return a {@link NameMatchSuggestionsGetResponseContactsCustomer}
     */
    @jakarta.annotation.Nullable
    public NameMatchSuggestionsGetResponseContactsCustomer getCustomer() {
        return this.customer;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(NameMatchSuggestionsGetResponseContactsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("firstName", (n) -> { this.setFirstName(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastName", (n) -> { this.setLastName(n.getStringValue()); });
        deserializerMap.put("relation", (n) -> { this.setRelation(n.getEnumValue(NameMatchSuggestionsGetResponseContactsRelation::forValue)); });
        deserializerMap.put("relationOther", (n) -> { this.setRelationOther(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the firstName property value. The firstName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFirstName() {
        return this.firstName;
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
     * Gets the lastName property value. The lastName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastName() {
        return this.lastName;
    }
    /**
     * Gets the relation property value. The relation property
     * @return a {@link NameMatchSuggestionsGetResponseContactsRelation}
     */
    @jakarta.annotation.Nullable
    public NameMatchSuggestionsGetResponseContactsRelation getRelation() {
        return this.relation;
    }
    /**
     * Gets the relationOther property value. The relationOther property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRelationOther() {
        return this.relationOther;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("firstName", this.getFirstName());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("lastName", this.getLastName());
        writer.writeEnumValue("relation", this.getRelation());
        writer.writeStringValue("relationOther", this.getRelationOther());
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
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final NameMatchSuggestionsGetResponseContactsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the firstName property value. The firstName property
     * @param value Value to set for the firstName property.
     */
    public void setFirstName(@jakarta.annotation.Nullable final String value) {
        this.firstName = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastName property value. The lastName property
     * @param value Value to set for the lastName property.
     */
    public void setLastName(@jakarta.annotation.Nullable final String value) {
        this.lastName = value;
    }
    /**
     * Sets the relation property value. The relation property
     * @param value Value to set for the relation property.
     */
    public void setRelation(@jakarta.annotation.Nullable final NameMatchSuggestionsGetResponseContactsRelation value) {
        this.relation = value;
    }
    /**
     * Sets the relationOther property value. The relationOther property
     * @param value Value to set for the relationOther property.
     */
    public void setRelationOther(@jakarta.annotation.Nullable final String value) {
        this.relationOther = value;
    }
}
