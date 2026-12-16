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
public class CommandsPostRequestBodyCommandMember25 implements Parsable {
    /**
     * The action property
     */
    private CommandsPostRequestBodyCommandMember25Action action;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The inverted property
     */
    private Boolean inverted;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember25}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember25 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember25();
    }
    /**
     * Gets the action property value. The action property
     * @return a {@link CommandsPostRequestBodyCommandMember25Action}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember25Action getAction() {
        return this.action;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("action", (n) -> { this.setAction(n.getObjectValue(CommandsPostRequestBodyCommandMember25Action::createFromDiscriminatorValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("inverted", (n) -> { this.setInverted(n.getBooleanValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the inverted property value. The inverted property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getInverted() {
        return this.inverted;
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
        writer.writeObjectValue("action", this.getAction());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeBooleanValue("inverted", this.getInverted());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember25Action value) {
        this.action = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the inverted property value. The inverted property
     * @param value Value to set for the inverted property.
     */
    public void setInverted(@jakarta.annotation.Nullable final Boolean value) {
        this.inverted = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link CommandsPostRequestBodyCommandMember25ActionMember1}, {@link CommandsPostRequestBodyCommandMember25ActionMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommandsPostRequestBodyCommandMember25Action implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember25ActionMember1}
         */
        private CommandsPostRequestBodyCommandMember25ActionMember1 commandsPostRequestBodyCommandMember25ActionMember1;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember25ActionMember2}
         */
        private CommandsPostRequestBodyCommandMember25ActionMember2 commandsPostRequestBodyCommandMember25ActionMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommandsPostRequestBodyCommandMember25Action}
         */
        @jakarta.annotation.Nonnull
        public static CommandsPostRequestBodyCommandMember25Action createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommandsPostRequestBodyCommandMember25Action result = new CommandsPostRequestBodyCommandMember25Action();
            result.setCommandsPostRequestBodyCommandMember25ActionMember1(new CommandsPostRequestBodyCommandMember25ActionMember1());
            result.setCommandsPostRequestBodyCommandMember25ActionMember2(new CommandsPostRequestBodyCommandMember25ActionMember2());
            return result;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember25_actionMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember25ActionMember1}
         * @return a {@link CommandsPostRequestBodyCommandMember25ActionMember1}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember25ActionMember1 getCommandsPostRequestBodyCommandMember25ActionMember1() {
            return this.commandsPostRequestBodyCommandMember25ActionMember1;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember25_actionMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember25ActionMember2}
         * @return a {@link CommandsPostRequestBodyCommandMember25ActionMember2}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember25ActionMember2 getCommandsPostRequestBodyCommandMember25ActionMember2() {
            return this.commandsPostRequestBodyCommandMember25ActionMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommandsPostRequestBodyCommandMember25ActionMember1() != null || this.getCommandsPostRequestBodyCommandMember25ActionMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommandsPostRequestBodyCommandMember25ActionMember1(), this.getCommandsPostRequestBodyCommandMember25ActionMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCommandsPostRequestBodyCommandMember25ActionMember1(), this.getCommandsPostRequestBodyCommandMember25ActionMember2());
        }
        /**
         * Sets the commandsPostRequestBody_commandMember25_actionMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember25ActionMember1}
         * @param value Value to set for the commandsPostRequestBody_commandMember25_actionMember1 property.
         */
        public void setCommandsPostRequestBodyCommandMember25ActionMember1(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember25ActionMember1 value) {
            this.commandsPostRequestBodyCommandMember25ActionMember1 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember25_actionMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember25ActionMember2}
         * @param value Value to set for the commandsPostRequestBody_commandMember25_actionMember2 property.
         */
        public void setCommandsPostRequestBodyCommandMember25ActionMember2(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember25ActionMember2 value) {
            this.commandsPostRequestBodyCommandMember25ActionMember2 = value;
        }
    }
}
