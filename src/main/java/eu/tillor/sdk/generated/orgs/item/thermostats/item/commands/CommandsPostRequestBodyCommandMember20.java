package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsPostRequestBodyCommandMember20 implements Parsable {
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The tolerance property
     */
    private CommandsPostRequestBodyCommandMember20Tolerance tolerance;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember20}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember20 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember20();
    }
    /**
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("tolerance", (n) -> { this.setTolerance(n.getObjectValue(CommandsPostRequestBodyCommandMember20Tolerance::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the tolerance property value. The tolerance property
     * @return a {@link CommandsPostRequestBodyCommandMember20Tolerance}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember20Tolerance getTolerance() {
        return this.tolerance;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeObjectValue("tolerance", this.getTolerance());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the tolerance property value. The tolerance property
     * @param value Value to set for the tolerance property.
     */
    public void setTolerance(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember20Tolerance value) {
        this.tolerance = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link CommandsPostRequestBodyCommandMember20ToleranceMember1}, {@link Double}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommandsPostRequestBodyCommandMember20Tolerance implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember20ToleranceMember1}
         */
        private CommandsPostRequestBodyCommandMember20ToleranceMember1 commandsPostRequestBodyCommandMember20ToleranceMember1;
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommandsPostRequestBodyCommandMember20Tolerance}
         */
        @jakarta.annotation.Nonnull
        public static CommandsPostRequestBodyCommandMember20Tolerance createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommandsPostRequestBodyCommandMember20Tolerance result = new CommandsPostRequestBodyCommandMember20Tolerance();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setCommandsPostRequestBodyCommandMember20ToleranceMember1(new CommandsPostRequestBodyCommandMember20ToleranceMember1());
            }
            return result;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember20_toleranceMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember20ToleranceMember1}
         * @return a {@link CommandsPostRequestBodyCommandMember20ToleranceMember1}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember20ToleranceMember1 getCommandsPostRequestBodyCommandMember20ToleranceMember1() {
            return this.commandsPostRequestBodyCommandMember20ToleranceMember1;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommandsPostRequestBodyCommandMember20ToleranceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommandsPostRequestBodyCommandMember20ToleranceMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else {
                writer.writeObjectValue(null, this.getCommandsPostRequestBodyCommandMember20ToleranceMember1());
            }
        }
        /**
         * Sets the commandsPostRequestBody_commandMember20_toleranceMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember20ToleranceMember1}
         * @param value Value to set for the commandsPostRequestBody_commandMember20_toleranceMember1 property.
         */
        public void setCommandsPostRequestBodyCommandMember20ToleranceMember1(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember20ToleranceMember1 value) {
            this.commandsPostRequestBodyCommandMember20ToleranceMember1 = value;
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
    }
}
