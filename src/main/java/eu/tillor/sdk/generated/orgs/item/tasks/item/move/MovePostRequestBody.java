package eu.tillor.sdk.generated.orgs.item.tasks.item.move;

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
public class MovePostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The assigneeId property
     */
    private String assigneeId;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The fromGroupValue property
     */
    private MovePostRequestBodyFromGroupValue fromGroupValue;
    /**
     * The groupBy property
     */
    private MovePostRequestBodyGroupBy groupBy;
    /**
     * The groupValue property
     */
    private MovePostRequestBodyGroupValue groupValue;
    /**
     * The laneId property
     */
    private MovePostRequestBodyLaneId laneId;
    /**
     * The orderedIds property
     */
    private java.util.List<String> orderedIds;
    /**
     * The sortOrder property
     */
    private Integer sortOrder;
    /**
     * The viewId property
     */
    private String viewId;
    /**
     * Instantiates a new {@link MovePostRequestBody} and sets the default values.
     */
    public MovePostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setGroupBy(MovePostRequestBodyGroupBy.forValue("NONE"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MovePostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MovePostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MovePostRequestBody();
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
     * Gets the assigneeId property value. The assigneeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssigneeId() {
        return this.assigneeId;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("assigneeId", (n) -> { this.setAssigneeId(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("fromGroupValue", (n) -> { this.setFromGroupValue(n.getObjectValue(MovePostRequestBodyFromGroupValue::createFromDiscriminatorValue)); });
        deserializerMap.put("groupBy", (n) -> { this.setGroupBy(n.getEnumValue(MovePostRequestBodyGroupBy::forValue)); });
        deserializerMap.put("groupValue", (n) -> { this.setGroupValue(n.getObjectValue(MovePostRequestBodyGroupValue::createFromDiscriminatorValue)); });
        deserializerMap.put("laneId", (n) -> { this.setLaneId(n.getObjectValue(MovePostRequestBodyLaneId::createFromDiscriminatorValue)); });
        deserializerMap.put("orderedIds", (n) -> { this.setOrderedIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getIntegerValue()); });
        deserializerMap.put("viewId", (n) -> { this.setViewId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fromGroupValue property value. The fromGroupValue property
     * @return a {@link MovePostRequestBodyFromGroupValue}
     */
    @jakarta.annotation.Nullable
    public MovePostRequestBodyFromGroupValue getFromGroupValue() {
        return this.fromGroupValue;
    }
    /**
     * Gets the groupBy property value. The groupBy property
     * @return a {@link MovePostRequestBodyGroupBy}
     */
    @jakarta.annotation.Nullable
    public MovePostRequestBodyGroupBy getGroupBy() {
        return this.groupBy;
    }
    /**
     * Gets the groupValue property value. The groupValue property
     * @return a {@link MovePostRequestBodyGroupValue}
     */
    @jakarta.annotation.Nullable
    public MovePostRequestBodyGroupValue getGroupValue() {
        return this.groupValue;
    }
    /**
     * Gets the laneId property value. The laneId property
     * @return a {@link MovePostRequestBodyLaneId}
     */
    @jakarta.annotation.Nullable
    public MovePostRequestBodyLaneId getLaneId() {
        return this.laneId;
    }
    /**
     * Gets the orderedIds property value. The orderedIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getOrderedIds() {
        return this.orderedIds;
    }
    /**
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSortOrder() {
        return this.sortOrder;
    }
    /**
     * Gets the viewId property value. The viewId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getViewId() {
        return this.viewId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("assigneeId", this.getAssigneeId());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("fromGroupValue", this.getFromGroupValue());
        writer.writeEnumValue("groupBy", this.getGroupBy());
        writer.writeObjectValue("groupValue", this.getGroupValue());
        writer.writeObjectValue("laneId", this.getLaneId());
        writer.writeCollectionOfPrimitiveValues("orderedIds", this.getOrderedIds());
        writer.writeIntegerValue("sortOrder", this.getSortOrder());
        writer.writeStringValue("viewId", this.getViewId());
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
     * Sets the assigneeId property value. The assigneeId property
     * @param value Value to set for the assigneeId property.
     */
    public void setAssigneeId(@jakarta.annotation.Nullable final String value) {
        this.assigneeId = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the fromGroupValue property value. The fromGroupValue property
     * @param value Value to set for the fromGroupValue property.
     */
    public void setFromGroupValue(@jakarta.annotation.Nullable final MovePostRequestBodyFromGroupValue value) {
        this.fromGroupValue = value;
    }
    /**
     * Sets the groupBy property value. The groupBy property
     * @param value Value to set for the groupBy property.
     */
    public void setGroupBy(@jakarta.annotation.Nullable final MovePostRequestBodyGroupBy value) {
        this.groupBy = value;
    }
    /**
     * Sets the groupValue property value. The groupValue property
     * @param value Value to set for the groupValue property.
     */
    public void setGroupValue(@jakarta.annotation.Nullable final MovePostRequestBodyGroupValue value) {
        this.groupValue = value;
    }
    /**
     * Sets the laneId property value. The laneId property
     * @param value Value to set for the laneId property.
     */
    public void setLaneId(@jakarta.annotation.Nullable final MovePostRequestBodyLaneId value) {
        this.laneId = value;
    }
    /**
     * Sets the orderedIds property value. The orderedIds property
     * @param value Value to set for the orderedIds property.
     */
    public void setOrderedIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.orderedIds = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Integer value) {
        this.sortOrder = value;
    }
    /**
     * Sets the viewId property value. The viewId property
     * @param value Value to set for the viewId property.
     */
    public void setViewId(@jakarta.annotation.Nullable final String value) {
        this.viewId = value;
    }
    /**
     * Composed type wrapper for classes {@link MovePostRequestBodyFromGroupValueMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MovePostRequestBodyFromGroupValue implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MovePostRequestBodyFromGroupValueMember1}
         */
        private MovePostRequestBodyFromGroupValueMember1 movePostRequestBodyFromGroupValueMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MovePostRequestBodyFromGroupValue}
         */
        @jakarta.annotation.Nonnull
        public static MovePostRequestBodyFromGroupValue createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MovePostRequestBodyFromGroupValue result = new MovePostRequestBodyFromGroupValue();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMovePostRequestBodyFromGroupValueMember1(new MovePostRequestBodyFromGroupValueMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMovePostRequestBodyFromGroupValueMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMovePostRequestBodyFromGroupValueMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the movePostRequestBody_fromGroupValueMember1 property value. Composed type representation for type {@link MovePostRequestBodyFromGroupValueMember1}
         * @return a {@link MovePostRequestBodyFromGroupValueMember1}
         */
        @jakarta.annotation.Nullable
        public MovePostRequestBodyFromGroupValueMember1 getMovePostRequestBodyFromGroupValueMember1() {
            return this.movePostRequestBodyFromGroupValueMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getMovePostRequestBodyFromGroupValueMember1());
            }
        }
        /**
         * Sets the movePostRequestBody_fromGroupValueMember1 property value. Composed type representation for type {@link MovePostRequestBodyFromGroupValueMember1}
         * @param value Value to set for the movePostRequestBody_fromGroupValueMember1 property.
         */
        public void setMovePostRequestBodyFromGroupValueMember1(@jakarta.annotation.Nullable final MovePostRequestBodyFromGroupValueMember1 value) {
            this.movePostRequestBodyFromGroupValueMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link MovePostRequestBodyGroupValueMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MovePostRequestBodyGroupValue implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MovePostRequestBodyGroupValueMember1}
         */
        private MovePostRequestBodyGroupValueMember1 movePostRequestBodyGroupValueMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MovePostRequestBodyGroupValue}
         */
        @jakarta.annotation.Nonnull
        public static MovePostRequestBodyGroupValue createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MovePostRequestBodyGroupValue result = new MovePostRequestBodyGroupValue();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMovePostRequestBodyGroupValueMember1(new MovePostRequestBodyGroupValueMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMovePostRequestBodyGroupValueMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMovePostRequestBodyGroupValueMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the movePostRequestBody_groupValueMember1 property value. Composed type representation for type {@link MovePostRequestBodyGroupValueMember1}
         * @return a {@link MovePostRequestBodyGroupValueMember1}
         */
        @jakarta.annotation.Nullable
        public MovePostRequestBodyGroupValueMember1 getMovePostRequestBodyGroupValueMember1() {
            return this.movePostRequestBodyGroupValueMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getMovePostRequestBodyGroupValueMember1());
            }
        }
        /**
         * Sets the movePostRequestBody_groupValueMember1 property value. Composed type representation for type {@link MovePostRequestBodyGroupValueMember1}
         * @param value Value to set for the movePostRequestBody_groupValueMember1 property.
         */
        public void setMovePostRequestBodyGroupValueMember1(@jakarta.annotation.Nullable final MovePostRequestBodyGroupValueMember1 value) {
            this.movePostRequestBodyGroupValueMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link MovePostRequestBodyLaneIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MovePostRequestBodyLaneId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MovePostRequestBodyLaneIdMember1}
         */
        private MovePostRequestBodyLaneIdMember1 movePostRequestBodyLaneIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MovePostRequestBodyLaneId}
         */
        @jakarta.annotation.Nonnull
        public static MovePostRequestBodyLaneId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MovePostRequestBodyLaneId result = new MovePostRequestBodyLaneId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMovePostRequestBodyLaneIdMember1(new MovePostRequestBodyLaneIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMovePostRequestBodyLaneIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMovePostRequestBodyLaneIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the movePostRequestBody_laneIdMember1 property value. Composed type representation for type {@link MovePostRequestBodyLaneIdMember1}
         * @return a {@link MovePostRequestBodyLaneIdMember1}
         */
        @jakarta.annotation.Nullable
        public MovePostRequestBodyLaneIdMember1 getMovePostRequestBodyLaneIdMember1() {
            return this.movePostRequestBodyLaneIdMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getMovePostRequestBodyLaneIdMember1());
            }
        }
        /**
         * Sets the movePostRequestBody_laneIdMember1 property value. Composed type representation for type {@link MovePostRequestBodyLaneIdMember1}
         * @param value Value to set for the movePostRequestBody_laneIdMember1 property.
         */
        public void setMovePostRequestBodyLaneIdMember1(@jakarta.annotation.Nullable final MovePostRequestBodyLaneIdMember1 value) {
            this.movePostRequestBodyLaneIdMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
