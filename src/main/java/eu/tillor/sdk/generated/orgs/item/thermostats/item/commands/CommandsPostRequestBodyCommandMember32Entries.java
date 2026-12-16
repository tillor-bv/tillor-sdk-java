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
public class CommandsPostRequestBodyCommandMember32Entries implements Parsable {
    /**
     * The action property
     */
    private CommandsPostRequestBodyCommandMember32EntriesAction action;
    /**
     * The code property
     */
    private String code;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The slot property
     */
    private Integer slot;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember32Entries}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember32Entries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember32Entries();
    }
    /**
     * Gets the action property value. The action property
     * @return a {@link CommandsPostRequestBodyCommandMember32EntriesAction}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember32EntriesAction getAction() {
        return this.action;
    }
    /**
     * Gets the code property value. The code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCode() {
        return this.code;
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
        deserializerMap.put("action", (n) -> { this.setAction(n.getObjectValue(CommandsPostRequestBodyCommandMember32EntriesAction::createFromDiscriminatorValue)); });
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("slot", (n) -> { this.setSlot(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the slot property value. The slot property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSlot() {
        return this.slot;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("action", this.getAction());
        writer.writeStringValue("code", this.getCode());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeIntegerValue("slot", this.getSlot());
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember32EntriesAction value) {
        this.action = value;
    }
    /**
     * Sets the code property value. The code property
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final String value) {
        this.code = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the slot property value. The slot property
     * @param value Value to set for the slot property.
     */
    public void setSlot(@jakarta.annotation.Nullable final Integer value) {
        this.slot = value;
    }
    /**
     * Composed type wrapper for classes {@link CommandsPostRequestBodyCommandMember32EntriesActionMember1}, {@link CommandsPostRequestBodyCommandMember32EntriesActionMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommandsPostRequestBodyCommandMember32EntriesAction implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember32EntriesActionMember1}
         */
        private CommandsPostRequestBodyCommandMember32EntriesActionMember1 commandsPostRequestBodyCommandMember32EntriesActionMember1;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember32EntriesActionMember2}
         */
        private CommandsPostRequestBodyCommandMember32EntriesActionMember2 commandsPostRequestBodyCommandMember32EntriesActionMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommandsPostRequestBodyCommandMember32EntriesAction}
         */
        @jakarta.annotation.Nonnull
        public static CommandsPostRequestBodyCommandMember32EntriesAction createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommandsPostRequestBodyCommandMember32EntriesAction result = new CommandsPostRequestBodyCommandMember32EntriesAction();
            result.setCommandsPostRequestBodyCommandMember32EntriesActionMember1(new CommandsPostRequestBodyCommandMember32EntriesActionMember1());
            result.setCommandsPostRequestBodyCommandMember32EntriesActionMember2(new CommandsPostRequestBodyCommandMember32EntriesActionMember2());
            return result;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember32_entries_actionMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember32EntriesActionMember1}
         * @return a {@link CommandsPostRequestBodyCommandMember32EntriesActionMember1}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember32EntriesActionMember1 getCommandsPostRequestBodyCommandMember32EntriesActionMember1() {
            return this.commandsPostRequestBodyCommandMember32EntriesActionMember1;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember32_entries_actionMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember32EntriesActionMember2}
         * @return a {@link CommandsPostRequestBodyCommandMember32EntriesActionMember2}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember32EntriesActionMember2 getCommandsPostRequestBodyCommandMember32EntriesActionMember2() {
            return this.commandsPostRequestBodyCommandMember32EntriesActionMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommandsPostRequestBodyCommandMember32EntriesActionMember1() != null || this.getCommandsPostRequestBodyCommandMember32EntriesActionMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommandsPostRequestBodyCommandMember32EntriesActionMember1(), this.getCommandsPostRequestBodyCommandMember32EntriesActionMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCommandsPostRequestBodyCommandMember32EntriesActionMember1(), this.getCommandsPostRequestBodyCommandMember32EntriesActionMember2());
        }
        /**
         * Sets the commandsPostRequestBody_commandMember32_entries_actionMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember32EntriesActionMember1}
         * @param value Value to set for the commandsPostRequestBody_commandMember32_entries_actionMember1 property.
         */
        public void setCommandsPostRequestBodyCommandMember32EntriesActionMember1(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember32EntriesActionMember1 value) {
            this.commandsPostRequestBodyCommandMember32EntriesActionMember1 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember32_entries_actionMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember32EntriesActionMember2}
         * @param value Value to set for the commandsPostRequestBody_commandMember32_entries_actionMember2 property.
         */
        public void setCommandsPostRequestBodyCommandMember32EntriesActionMember2(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember32EntriesActionMember2 value) {
            this.commandsPostRequestBodyCommandMember32EntriesActionMember2 = value;
        }
    }
}
