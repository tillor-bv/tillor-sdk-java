package eu.tillor.sdk.generated.orgs.item.scim.groups.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GroupsPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The target property
     */
    private GroupsPatchRequestBodyTarget target;
    /**
     * Instantiates a new {@link GroupsPatchRequestBody} and sets the default values.
     */
    public GroupsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GroupsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static GroupsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GroupsPatchRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("target", (n) -> { this.setTarget(n.getObjectValue(GroupsPatchRequestBodyTarget::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the target property value. The target property
     * @return a {@link GroupsPatchRequestBodyTarget}
     */
    @jakarta.annotation.Nullable
    public GroupsPatchRequestBodyTarget getTarget() {
        return this.target;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("target", this.getTarget());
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
     * Sets the target property value. The target property
     * @param value Value to set for the target property.
     */
    public void setTarget(@jakarta.annotation.Nullable final GroupsPatchRequestBodyTarget value) {
        this.target = value;
    }
    /**
     * Composed type wrapper for classes {@link GroupsPatchRequestBodyTargetMember1}, {@link GroupsPatchRequestBodyTargetMember2}, {@link GroupsPatchRequestBodyTargetMember3}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class GroupsPatchRequestBodyTarget implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link GroupsPatchRequestBodyTargetMember1}
         */
        private GroupsPatchRequestBodyTargetMember1 groupsPatchRequestBodyTargetMember1;
        /**
         * Composed type representation for type {@link GroupsPatchRequestBodyTargetMember2}
         */
        private GroupsPatchRequestBodyTargetMember2 groupsPatchRequestBodyTargetMember2;
        /**
         * Composed type representation for type {@link GroupsPatchRequestBodyTargetMember3}
         */
        private GroupsPatchRequestBodyTargetMember3 groupsPatchRequestBodyTargetMember3;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link GroupsPatchRequestBodyTarget}
         */
        @jakarta.annotation.Nonnull
        public static GroupsPatchRequestBodyTarget createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final GroupsPatchRequestBodyTarget result = new GroupsPatchRequestBodyTarget();
            result.setGroupsPatchRequestBodyTargetMember1(new GroupsPatchRequestBodyTargetMember1());
            result.setGroupsPatchRequestBodyTargetMember2(new GroupsPatchRequestBodyTargetMember2());
            result.setGroupsPatchRequestBodyTargetMember3(new GroupsPatchRequestBodyTargetMember3());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getGroupsPatchRequestBodyTargetMember1() != null || this.getGroupsPatchRequestBodyTargetMember2() != null || this.getGroupsPatchRequestBodyTargetMember3() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getGroupsPatchRequestBodyTargetMember1(), this.getGroupsPatchRequestBodyTargetMember2(), this.getGroupsPatchRequestBodyTargetMember3());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the GroupsPatchRequestBody_targetMember1 property value. Composed type representation for type {@link GroupsPatchRequestBodyTargetMember1}
         * @return a {@link GroupsPatchRequestBodyTargetMember1}
         */
        @jakarta.annotation.Nullable
        public GroupsPatchRequestBodyTargetMember1 getGroupsPatchRequestBodyTargetMember1() {
            return this.groupsPatchRequestBodyTargetMember1;
        }
        /**
         * Gets the GroupsPatchRequestBody_targetMember2 property value. Composed type representation for type {@link GroupsPatchRequestBodyTargetMember2}
         * @return a {@link GroupsPatchRequestBodyTargetMember2}
         */
        @jakarta.annotation.Nullable
        public GroupsPatchRequestBodyTargetMember2 getGroupsPatchRequestBodyTargetMember2() {
            return this.groupsPatchRequestBodyTargetMember2;
        }
        /**
         * Gets the GroupsPatchRequestBody_targetMember3 property value. Composed type representation for type {@link GroupsPatchRequestBodyTargetMember3}
         * @return a {@link GroupsPatchRequestBodyTargetMember3}
         */
        @jakarta.annotation.Nullable
        public GroupsPatchRequestBodyTargetMember3 getGroupsPatchRequestBodyTargetMember3() {
            return this.groupsPatchRequestBodyTargetMember3;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getGroupsPatchRequestBodyTargetMember1(), this.getGroupsPatchRequestBodyTargetMember2(), this.getGroupsPatchRequestBodyTargetMember3());
        }
        /**
         * Sets the GroupsPatchRequestBody_targetMember1 property value. Composed type representation for type {@link GroupsPatchRequestBodyTargetMember1}
         * @param value Value to set for the GroupsPatchRequestBody_targetMember1 property.
         */
        public void setGroupsPatchRequestBodyTargetMember1(@jakarta.annotation.Nullable final GroupsPatchRequestBodyTargetMember1 value) {
            this.groupsPatchRequestBodyTargetMember1 = value;
        }
        /**
         * Sets the GroupsPatchRequestBody_targetMember2 property value. Composed type representation for type {@link GroupsPatchRequestBodyTargetMember2}
         * @param value Value to set for the GroupsPatchRequestBody_targetMember2 property.
         */
        public void setGroupsPatchRequestBodyTargetMember2(@jakarta.annotation.Nullable final GroupsPatchRequestBodyTargetMember2 value) {
            this.groupsPatchRequestBodyTargetMember2 = value;
        }
        /**
         * Sets the GroupsPatchRequestBody_targetMember3 property value. Composed type representation for type {@link GroupsPatchRequestBodyTargetMember3}
         * @param value Value to set for the GroupsPatchRequestBody_targetMember3 property.
         */
        public void setGroupsPatchRequestBodyTargetMember3(@jakarta.annotation.Nullable final GroupsPatchRequestBodyTargetMember3 value) {
            this.groupsPatchRequestBodyTargetMember3 = value;
        }
    }
}
