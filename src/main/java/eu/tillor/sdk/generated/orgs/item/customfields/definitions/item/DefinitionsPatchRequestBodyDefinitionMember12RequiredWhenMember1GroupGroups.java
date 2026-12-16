package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroups implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The id property
     */
    private String id;
    /**
     * The match property
     */
    private DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsMatch match;
    /**
     * The rules property
     */
    private java.util.List<DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRules> rules;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroups} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroups() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroups}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroups createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroups();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("match", (n) -> { this.setMatch(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsMatch::forValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRules::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the match property value. The match property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsMatch}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsMatch getMatch() {
        return this.match;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRules> getRules() {
        return this.rules;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("match", this.getMatch());
        writer.writeCollectionOfObjectValues("rules", this.getRules());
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the match property value. The match property
     * @param value Value to set for the match property.
     */
    public void setMatch(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsMatch value) {
        this.match = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<DefinitionsPatchRequestBodyDefinitionMember12RequiredWhenMember1GroupGroupsRules> value) {
        this.rules = value;
    }
}
