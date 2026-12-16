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
public class CommandsPostRequestBodyCommandMember21 implements Parsable {
    /**
     * The minutes property
     */
    private CommandsPostRequestBodyCommandMember21Minutes minutes;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBodyCommandMember21}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBodyCommandMember21 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBodyCommandMember21();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("minutes", (n) -> { this.setMinutes(n.getObjectValue(CommandsPostRequestBodyCommandMember21Minutes::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the minutes property value. The minutes property
     * @return a {@link CommandsPostRequestBodyCommandMember21Minutes}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommandMember21Minutes getMinutes() {
        return this.minutes;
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
        writer.writeObjectValue("minutes", this.getMinutes());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the minutes property value. The minutes property
     * @param value Value to set for the minutes property.
     */
    public void setMinutes(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember21Minutes value) {
        this.minutes = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Composed type wrapper for classes {@link CommandsPostRequestBodyCommandMember21MinutesMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommandsPostRequestBodyCommandMember21Minutes implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember21MinutesMember1}
         */
        private CommandsPostRequestBodyCommandMember21MinutesMember1 commandsPostRequestBodyCommandMember21MinutesMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommandsPostRequestBodyCommandMember21Minutes}
         */
        @jakarta.annotation.Nonnull
        public static CommandsPostRequestBodyCommandMember21Minutes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommandsPostRequestBodyCommandMember21Minutes result = new CommandsPostRequestBodyCommandMember21Minutes();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setCommandsPostRequestBodyCommandMember21MinutesMember1(new CommandsPostRequestBodyCommandMember21MinutesMember1());
            }
            return result;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember21_minutesMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember21MinutesMember1}
         * @return a {@link CommandsPostRequestBodyCommandMember21MinutesMember1}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember21MinutesMember1 getCommandsPostRequestBodyCommandMember21MinutesMember1() {
            return this.commandsPostRequestBodyCommandMember21MinutesMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommandsPostRequestBodyCommandMember21MinutesMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommandsPostRequestBodyCommandMember21MinutesMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.integer;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getCommandsPostRequestBodyCommandMember21MinutesMember1());
            }
        }
        /**
         * Sets the commandsPostRequestBody_commandMember21_minutesMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember21MinutesMember1}
         * @param value Value to set for the commandsPostRequestBody_commandMember21_minutesMember1 property.
         */
        public void setCommandsPostRequestBodyCommandMember21MinutesMember1(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember21MinutesMember1 value) {
            this.commandsPostRequestBodyCommandMember21MinutesMember1 = value;
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
    }
}
