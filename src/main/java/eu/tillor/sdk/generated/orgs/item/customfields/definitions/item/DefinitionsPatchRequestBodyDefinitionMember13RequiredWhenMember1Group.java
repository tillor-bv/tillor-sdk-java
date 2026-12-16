package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1Group implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The groups property
     */
    private java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupGroups> groups;
    /**
     * The match property
     */
    private DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupMatch match;
    /**
     * The rules property
     */
    private java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupRules> rules;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1Group} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1Group() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1Group}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1Group createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1Group();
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
        deserializerMap.put("groups", (n) -> { this.setGroups(n.getCollectionOfObjectValues(DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupGroups::createFromDiscriminatorValue)); });
        deserializerMap.put("match", (n) -> { this.setMatch(n.getEnumValue(DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupMatch::forValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupRules::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the groups property value. The groups property
     * @return a {@link java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupGroups>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupGroups> getGroups() {
        return this.groups;
    }
    /**
     * Gets the match property value. The match property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupMatch}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupMatch getMatch() {
        return this.match;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupRules> getRules() {
        return this.rules;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("groups", this.getGroups());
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
     * Sets the groups property value. The groups property
     * @param value Value to set for the groups property.
     */
    public void setGroups(@jakarta.annotation.Nullable final java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupGroups> value) {
        this.groups = value;
    }
    /**
     * Sets the match property value. The match property
     * @param value Value to set for the match property.
     */
    public void setMatch(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupMatch value) {
        this.match = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<DefinitionsPatchRequestBodyDefinitionMember13RequiredWhenMember1GroupRules> value) {
        this.rules = value;
    }
}
