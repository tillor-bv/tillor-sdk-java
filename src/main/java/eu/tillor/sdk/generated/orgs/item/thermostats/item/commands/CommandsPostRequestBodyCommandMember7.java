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
public class CommandsPostRequestBodyCommandMember7 implements Parsable {
    /**
     * The rule property
     */
    private CommandsPostRequestBodyCommandMember7Rule rule;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember7}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember7 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember7();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("rule", (n) -> { this.setRule(n.getObjectValue(CommandsPostRequestBodyCommandMember7Rule::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the rule property value. The rule property
     * @return a {@link CommandsPostRequestBodyCommandMember7Rule}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember7Rule getRule() {
        return this.rule;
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
        writer.writeObjectValue("rule", this.getRule());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the rule property value. The rule property
     * @param value Value to set for the rule property.
     */
    public void setRule(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember7Rule value) {
        this.rule = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link CommandsPostRequestBodyCommandMember7RuleMember1}, {@link CommandsPostRequestBodyCommandMember7RuleMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommandsPostRequestBodyCommandMember7Rule implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember7RuleMember1}
         */
        private CommandsPostRequestBodyCommandMember7RuleMember1 commandsPostRequestBodyCommandMember7RuleMember1;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember7RuleMember2}
         */
        private CommandsPostRequestBodyCommandMember7RuleMember2 commandsPostRequestBodyCommandMember7RuleMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommandsPostRequestBodyCommandMember7Rule}
         */
        @jakarta.annotation.Nonnull
        public static CommandsPostRequestBodyCommandMember7Rule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommandsPostRequestBodyCommandMember7Rule result = new CommandsPostRequestBodyCommandMember7Rule();
            result.setCommandsPostRequestBodyCommandMember7RuleMember1(new CommandsPostRequestBodyCommandMember7RuleMember1());
            result.setCommandsPostRequestBodyCommandMember7RuleMember2(new CommandsPostRequestBodyCommandMember7RuleMember2());
            return result;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember7_ruleMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember7RuleMember1}
         * @return a {@link CommandsPostRequestBodyCommandMember7RuleMember1}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember7RuleMember1 getCommandsPostRequestBodyCommandMember7RuleMember1() {
            return this.commandsPostRequestBodyCommandMember7RuleMember1;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember7_ruleMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember7RuleMember2}
         * @return a {@link CommandsPostRequestBodyCommandMember7RuleMember2}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember7RuleMember2 getCommandsPostRequestBodyCommandMember7RuleMember2() {
            return this.commandsPostRequestBodyCommandMember7RuleMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommandsPostRequestBodyCommandMember7RuleMember1() != null || this.getCommandsPostRequestBodyCommandMember7RuleMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommandsPostRequestBodyCommandMember7RuleMember1(), this.getCommandsPostRequestBodyCommandMember7RuleMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCommandsPostRequestBodyCommandMember7RuleMember1(), this.getCommandsPostRequestBodyCommandMember7RuleMember2());
        }
        /**
         * Sets the commandsPostRequestBody_commandMember7_ruleMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember7RuleMember1}
         * @param value Value to set for the commandsPostRequestBody_commandMember7_ruleMember1 property.
         */
        public void setCommandsPostRequestBodyCommandMember7RuleMember1(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember7RuleMember1 value) {
            this.commandsPostRequestBodyCommandMember7RuleMember1 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember7_ruleMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember7RuleMember2}
         * @param value Value to set for the commandsPostRequestBody_commandMember7_ruleMember2 property.
         */
        public void setCommandsPostRequestBodyCommandMember7RuleMember2(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember7RuleMember2 value) {
            this.commandsPostRequestBodyCommandMember7RuleMember2 = value;
        }
    }
}
