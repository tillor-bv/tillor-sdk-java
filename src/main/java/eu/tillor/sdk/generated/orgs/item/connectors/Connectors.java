package eu.tillor.sdk.generated.orgs.item.connectors;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Connectors implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The lanIngressAvailable property
     */
    private ConnectorsLanIngressAvailable lanIngressAvailable;
    /**
     * The lastHeartbeatAt property
     */
    private ConnectorsLastHeartbeatAt lastHeartbeatAt;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link Connectors} and sets the default values.
     */
    public Connectors() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Connectors}
     */
    @jakarta.annotation.Nonnull
    public static Connectors createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Connectors();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lanIngressAvailable", (n) -> { this.setLanIngressAvailable(n.getObjectValue(ConnectorsLanIngressAvailable::createFromDiscriminatorValue)); });
        deserializerMap.put("lastHeartbeatAt", (n) -> { this.setLastHeartbeatAt(n.getObjectValue(ConnectorsLastHeartbeatAt::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the lanIngressAvailable property value. The lanIngressAvailable property
     * @return a {@link ConnectorsLanIngressAvailable}
     */
    @jakarta.annotation.Nullable
    public ConnectorsLanIngressAvailable getLanIngressAvailable() {
        return this.lanIngressAvailable;
    }
    /**
     * Gets the lastHeartbeatAt property value. The lastHeartbeatAt property
     * @return a {@link ConnectorsLastHeartbeatAt}
     */
    @jakarta.annotation.Nullable
    public ConnectorsLastHeartbeatAt getLastHeartbeatAt() {
        return this.lastHeartbeatAt;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("lanIngressAvailable", this.getLanIngressAvailable());
        writer.writeObjectValue("lastHeartbeatAt", this.getLastHeartbeatAt());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lanIngressAvailable property value. The lanIngressAvailable property
     * @param value Value to set for the lanIngressAvailable property.
     */
    public void setLanIngressAvailable(@jakarta.annotation.Nullable final ConnectorsLanIngressAvailable value) {
        this.lanIngressAvailable = value;
    }
    /**
     * Sets the lastHeartbeatAt property value. The lastHeartbeatAt property
     * @param value Value to set for the lastHeartbeatAt property.
     */
    public void setLastHeartbeatAt(@jakarta.annotation.Nullable final ConnectorsLastHeartbeatAt value) {
        this.lastHeartbeatAt = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link Boolean}, {@link ConnectorsLanIngressAvailableMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ConnectorsLanIngressAvailable implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Boolean}
         */
        private Boolean booleanEscaped;
        /**
         * Composed type representation for type {@link ConnectorsLanIngressAvailableMember1}
         */
        private ConnectorsLanIngressAvailableMember1 connectorsLanIngressAvailableMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ConnectorsLanIngressAvailable}
         */
        @jakarta.annotation.Nonnull
        public static ConnectorsLanIngressAvailable createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ConnectorsLanIngressAvailable result = new ConnectorsLanIngressAvailable();
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else {
                result.setConnectorsLanIngressAvailableMember1(new ConnectorsLanIngressAvailableMember1());
            }
            return result;
        }
        /**
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.booleanEscaped;
        }
        /**
         * Gets the connectors_lanIngressAvailableMember1 property value. Composed type representation for type {@link ConnectorsLanIngressAvailableMember1}
         * @return a {@link ConnectorsLanIngressAvailableMember1}
         */
        @jakarta.annotation.Nullable
        public ConnectorsLanIngressAvailableMember1 getConnectorsLanIngressAvailableMember1() {
            return this.connectorsLanIngressAvailableMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getConnectorsLanIngressAvailableMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getConnectorsLanIngressAvailableMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else {
                writer.writeObjectValue(null, this.getConnectorsLanIngressAvailableMember1());
            }
        }
        /**
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.booleanEscaped = value;
        }
        /**
         * Sets the connectors_lanIngressAvailableMember1 property value. Composed type representation for type {@link ConnectorsLanIngressAvailableMember1}
         * @param value Value to set for the connectors_lanIngressAvailableMember1 property.
         */
        public void setConnectorsLanIngressAvailableMember1(@jakarta.annotation.Nullable final ConnectorsLanIngressAvailableMember1 value) {
            this.connectorsLanIngressAvailableMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ConnectorsLastHeartbeatAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ConnectorsLastHeartbeatAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ConnectorsLastHeartbeatAtMember1}
         */
        private ConnectorsLastHeartbeatAtMember1 connectorsLastHeartbeatAtMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ConnectorsLastHeartbeatAt}
         */
        @jakarta.annotation.Nonnull
        public static ConnectorsLastHeartbeatAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ConnectorsLastHeartbeatAt result = new ConnectorsLastHeartbeatAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setConnectorsLastHeartbeatAtMember1(new ConnectorsLastHeartbeatAtMember1());
            }
            return result;
        }
        /**
         * Gets the connectors_lastHeartbeatAtMember1 property value. Composed type representation for type {@link ConnectorsLastHeartbeatAtMember1}
         * @return a {@link ConnectorsLastHeartbeatAtMember1}
         */
        @jakarta.annotation.Nullable
        public ConnectorsLastHeartbeatAtMember1 getConnectorsLastHeartbeatAtMember1() {
            return this.connectorsLastHeartbeatAtMember1;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getConnectorsLastHeartbeatAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getConnectorsLastHeartbeatAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getConnectorsLastHeartbeatAtMember1());
            }
        }
        /**
         * Sets the connectors_lastHeartbeatAtMember1 property value. Composed type representation for type {@link ConnectorsLastHeartbeatAtMember1}
         * @param value Value to set for the connectors_lastHeartbeatAtMember1 property.
         */
        public void setConnectorsLastHeartbeatAtMember1(@jakarta.annotation.Nullable final ConnectorsLastHeartbeatAtMember1 value) {
            this.connectorsLastHeartbeatAtMember1 = value;
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
    }
}
