package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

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
public class CommandsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The command property
     */
    private CommandsPostRequestBodyCommand command;
    /**
     * Instantiates a new {@link CommandsPostRequestBody} and sets the default values.
     */
    public CommandsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static CommandsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsPostRequestBody();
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
     * Gets the command property value. The command property
     * @return a {@link CommandsPostRequestBodyCommand}
     */
    @jakarta.annotation.Nullable
    public CommandsPostRequestBodyCommand getCommand() {
        return this.command;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("command", (n) -> { this.setCommand(n.getObjectValue(CommandsPostRequestBodyCommand::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("command", this.getCommand());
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
     * Sets the command property value. The command property
     * @param value Value to set for the command property.
     */
    public void setCommand(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommand value) {
        this.command = value;
    }
    /**
     * Composed type wrapper for classes {@link CommandsPostRequestBodyCommandMember10}, {@link CommandsPostRequestBodyCommandMember11}, {@link CommandsPostRequestBodyCommandMember12}, {@link CommandsPostRequestBodyCommandMember13}, {@link CommandsPostRequestBodyCommandMember14}, {@link CommandsPostRequestBodyCommandMember15}, {@link CommandsPostRequestBodyCommandMember16}, {@link CommandsPostRequestBodyCommandMember17}, {@link CommandsPostRequestBodyCommandMember18}, {@link CommandsPostRequestBodyCommandMember19}, {@link CommandsPostRequestBodyCommandMember1}, {@link CommandsPostRequestBodyCommandMember20}, {@link CommandsPostRequestBodyCommandMember21}, {@link CommandsPostRequestBodyCommandMember22}, {@link CommandsPostRequestBodyCommandMember23}, {@link CommandsPostRequestBodyCommandMember24}, {@link CommandsPostRequestBodyCommandMember25}, {@link CommandsPostRequestBodyCommandMember26}, {@link CommandsPostRequestBodyCommandMember27}, {@link CommandsPostRequestBodyCommandMember28}, {@link CommandsPostRequestBodyCommandMember29}, {@link CommandsPostRequestBodyCommandMember2}, {@link CommandsPostRequestBodyCommandMember30}, {@link CommandsPostRequestBodyCommandMember31}, {@link CommandsPostRequestBodyCommandMember32}, {@link CommandsPostRequestBodyCommandMember33}, {@link CommandsPostRequestBodyCommandMember34}, {@link CommandsPostRequestBodyCommandMember35}, {@link CommandsPostRequestBodyCommandMember36}, {@link CommandsPostRequestBodyCommandMember37}, {@link CommandsPostRequestBodyCommandMember38}, {@link CommandsPostRequestBodyCommandMember39}, {@link CommandsPostRequestBodyCommandMember3}, {@link CommandsPostRequestBodyCommandMember40}, {@link CommandsPostRequestBodyCommandMember41}, {@link CommandsPostRequestBodyCommandMember42}, {@link CommandsPostRequestBodyCommandMember43}, {@link CommandsPostRequestBodyCommandMember44}, {@link CommandsPostRequestBodyCommandMember45}, {@link CommandsPostRequestBodyCommandMember46}, {@link CommandsPostRequestBodyCommandMember47}, {@link CommandsPostRequestBodyCommandMember4}, {@link CommandsPostRequestBodyCommandMember5}, {@link CommandsPostRequestBodyCommandMember6}, {@link CommandsPostRequestBodyCommandMember7}, {@link CommandsPostRequestBodyCommandMember8}, {@link CommandsPostRequestBodyCommandMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CommandsPostRequestBodyCommand implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember1}
         */
        private CommandsPostRequestBodyCommandMember1 commandsPostRequestBodyCommandMember1;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember10}
         */
        private CommandsPostRequestBodyCommandMember10 commandsPostRequestBodyCommandMember10;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember11}
         */
        private CommandsPostRequestBodyCommandMember11 commandsPostRequestBodyCommandMember11;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember12}
         */
        private CommandsPostRequestBodyCommandMember12 commandsPostRequestBodyCommandMember12;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember13}
         */
        private CommandsPostRequestBodyCommandMember13 commandsPostRequestBodyCommandMember13;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember14}
         */
        private CommandsPostRequestBodyCommandMember14 commandsPostRequestBodyCommandMember14;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember15}
         */
        private CommandsPostRequestBodyCommandMember15 commandsPostRequestBodyCommandMember15;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember16}
         */
        private CommandsPostRequestBodyCommandMember16 commandsPostRequestBodyCommandMember16;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember17}
         */
        private CommandsPostRequestBodyCommandMember17 commandsPostRequestBodyCommandMember17;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember18}
         */
        private CommandsPostRequestBodyCommandMember18 commandsPostRequestBodyCommandMember18;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember19}
         */
        private CommandsPostRequestBodyCommandMember19 commandsPostRequestBodyCommandMember19;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember2}
         */
        private CommandsPostRequestBodyCommandMember2 commandsPostRequestBodyCommandMember2;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember20}
         */
        private CommandsPostRequestBodyCommandMember20 commandsPostRequestBodyCommandMember20;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember21}
         */
        private CommandsPostRequestBodyCommandMember21 commandsPostRequestBodyCommandMember21;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember22}
         */
        private CommandsPostRequestBodyCommandMember22 commandsPostRequestBodyCommandMember22;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember23}
         */
        private CommandsPostRequestBodyCommandMember23 commandsPostRequestBodyCommandMember23;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember24}
         */
        private CommandsPostRequestBodyCommandMember24 commandsPostRequestBodyCommandMember24;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember25}
         */
        private CommandsPostRequestBodyCommandMember25 commandsPostRequestBodyCommandMember25;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember26}
         */
        private CommandsPostRequestBodyCommandMember26 commandsPostRequestBodyCommandMember26;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember27}
         */
        private CommandsPostRequestBodyCommandMember27 commandsPostRequestBodyCommandMember27;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember28}
         */
        private CommandsPostRequestBodyCommandMember28 commandsPostRequestBodyCommandMember28;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember29}
         */
        private CommandsPostRequestBodyCommandMember29 commandsPostRequestBodyCommandMember29;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember3}
         */
        private CommandsPostRequestBodyCommandMember3 commandsPostRequestBodyCommandMember3;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember30}
         */
        private CommandsPostRequestBodyCommandMember30 commandsPostRequestBodyCommandMember30;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember31}
         */
        private CommandsPostRequestBodyCommandMember31 commandsPostRequestBodyCommandMember31;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember32}
         */
        private CommandsPostRequestBodyCommandMember32 commandsPostRequestBodyCommandMember32;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember33}
         */
        private CommandsPostRequestBodyCommandMember33 commandsPostRequestBodyCommandMember33;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember34}
         */
        private CommandsPostRequestBodyCommandMember34 commandsPostRequestBodyCommandMember34;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember35}
         */
        private CommandsPostRequestBodyCommandMember35 commandsPostRequestBodyCommandMember35;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember36}
         */
        private CommandsPostRequestBodyCommandMember36 commandsPostRequestBodyCommandMember36;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember37}
         */
        private CommandsPostRequestBodyCommandMember37 commandsPostRequestBodyCommandMember37;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember38}
         */
        private CommandsPostRequestBodyCommandMember38 commandsPostRequestBodyCommandMember38;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember39}
         */
        private CommandsPostRequestBodyCommandMember39 commandsPostRequestBodyCommandMember39;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember4}
         */
        private CommandsPostRequestBodyCommandMember4 commandsPostRequestBodyCommandMember4;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember40}
         */
        private CommandsPostRequestBodyCommandMember40 commandsPostRequestBodyCommandMember40;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember41}
         */
        private CommandsPostRequestBodyCommandMember41 commandsPostRequestBodyCommandMember41;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember42}
         */
        private CommandsPostRequestBodyCommandMember42 commandsPostRequestBodyCommandMember42;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember43}
         */
        private CommandsPostRequestBodyCommandMember43 commandsPostRequestBodyCommandMember43;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember44}
         */
        private CommandsPostRequestBodyCommandMember44 commandsPostRequestBodyCommandMember44;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember45}
         */
        private CommandsPostRequestBodyCommandMember45 commandsPostRequestBodyCommandMember45;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember46}
         */
        private CommandsPostRequestBodyCommandMember46 commandsPostRequestBodyCommandMember46;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember47}
         */
        private CommandsPostRequestBodyCommandMember47 commandsPostRequestBodyCommandMember47;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember5}
         */
        private CommandsPostRequestBodyCommandMember5 commandsPostRequestBodyCommandMember5;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember6}
         */
        private CommandsPostRequestBodyCommandMember6 commandsPostRequestBodyCommandMember6;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember7}
         */
        private CommandsPostRequestBodyCommandMember7 commandsPostRequestBodyCommandMember7;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember8}
         */
        private CommandsPostRequestBodyCommandMember8 commandsPostRequestBodyCommandMember8;
        /**
         * Composed type representation for type {@link CommandsPostRequestBodyCommandMember9}
         */
        private CommandsPostRequestBodyCommandMember9 commandsPostRequestBodyCommandMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CommandsPostRequestBodyCommand}
         */
        @jakarta.annotation.Nonnull
        public static CommandsPostRequestBodyCommand createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CommandsPostRequestBodyCommand result = new CommandsPostRequestBodyCommand();
            result.setCommandsPostRequestBodyCommandMember1(new CommandsPostRequestBodyCommandMember1());
            result.setCommandsPostRequestBodyCommandMember10(new CommandsPostRequestBodyCommandMember10());
            result.setCommandsPostRequestBodyCommandMember11(new CommandsPostRequestBodyCommandMember11());
            result.setCommandsPostRequestBodyCommandMember12(new CommandsPostRequestBodyCommandMember12());
            result.setCommandsPostRequestBodyCommandMember13(new CommandsPostRequestBodyCommandMember13());
            result.setCommandsPostRequestBodyCommandMember14(new CommandsPostRequestBodyCommandMember14());
            result.setCommandsPostRequestBodyCommandMember15(new CommandsPostRequestBodyCommandMember15());
            result.setCommandsPostRequestBodyCommandMember16(new CommandsPostRequestBodyCommandMember16());
            result.setCommandsPostRequestBodyCommandMember17(new CommandsPostRequestBodyCommandMember17());
            result.setCommandsPostRequestBodyCommandMember18(new CommandsPostRequestBodyCommandMember18());
            result.setCommandsPostRequestBodyCommandMember19(new CommandsPostRequestBodyCommandMember19());
            result.setCommandsPostRequestBodyCommandMember2(new CommandsPostRequestBodyCommandMember2());
            result.setCommandsPostRequestBodyCommandMember20(new CommandsPostRequestBodyCommandMember20());
            result.setCommandsPostRequestBodyCommandMember21(new CommandsPostRequestBodyCommandMember21());
            result.setCommandsPostRequestBodyCommandMember22(new CommandsPostRequestBodyCommandMember22());
            result.setCommandsPostRequestBodyCommandMember23(new CommandsPostRequestBodyCommandMember23());
            result.setCommandsPostRequestBodyCommandMember24(new CommandsPostRequestBodyCommandMember24());
            result.setCommandsPostRequestBodyCommandMember25(new CommandsPostRequestBodyCommandMember25());
            result.setCommandsPostRequestBodyCommandMember26(new CommandsPostRequestBodyCommandMember26());
            result.setCommandsPostRequestBodyCommandMember27(new CommandsPostRequestBodyCommandMember27());
            result.setCommandsPostRequestBodyCommandMember28(new CommandsPostRequestBodyCommandMember28());
            result.setCommandsPostRequestBodyCommandMember29(new CommandsPostRequestBodyCommandMember29());
            result.setCommandsPostRequestBodyCommandMember3(new CommandsPostRequestBodyCommandMember3());
            result.setCommandsPostRequestBodyCommandMember30(new CommandsPostRequestBodyCommandMember30());
            result.setCommandsPostRequestBodyCommandMember31(new CommandsPostRequestBodyCommandMember31());
            result.setCommandsPostRequestBodyCommandMember32(new CommandsPostRequestBodyCommandMember32());
            result.setCommandsPostRequestBodyCommandMember33(new CommandsPostRequestBodyCommandMember33());
            result.setCommandsPostRequestBodyCommandMember34(new CommandsPostRequestBodyCommandMember34());
            result.setCommandsPostRequestBodyCommandMember35(new CommandsPostRequestBodyCommandMember35());
            result.setCommandsPostRequestBodyCommandMember36(new CommandsPostRequestBodyCommandMember36());
            result.setCommandsPostRequestBodyCommandMember37(new CommandsPostRequestBodyCommandMember37());
            result.setCommandsPostRequestBodyCommandMember38(new CommandsPostRequestBodyCommandMember38());
            result.setCommandsPostRequestBodyCommandMember39(new CommandsPostRequestBodyCommandMember39());
            result.setCommandsPostRequestBodyCommandMember4(new CommandsPostRequestBodyCommandMember4());
            result.setCommandsPostRequestBodyCommandMember40(new CommandsPostRequestBodyCommandMember40());
            result.setCommandsPostRequestBodyCommandMember41(new CommandsPostRequestBodyCommandMember41());
            result.setCommandsPostRequestBodyCommandMember42(new CommandsPostRequestBodyCommandMember42());
            result.setCommandsPostRequestBodyCommandMember43(new CommandsPostRequestBodyCommandMember43());
            result.setCommandsPostRequestBodyCommandMember44(new CommandsPostRequestBodyCommandMember44());
            result.setCommandsPostRequestBodyCommandMember45(new CommandsPostRequestBodyCommandMember45());
            result.setCommandsPostRequestBodyCommandMember46(new CommandsPostRequestBodyCommandMember46());
            result.setCommandsPostRequestBodyCommandMember47(new CommandsPostRequestBodyCommandMember47());
            result.setCommandsPostRequestBodyCommandMember5(new CommandsPostRequestBodyCommandMember5());
            result.setCommandsPostRequestBodyCommandMember6(new CommandsPostRequestBodyCommandMember6());
            result.setCommandsPostRequestBodyCommandMember7(new CommandsPostRequestBodyCommandMember7());
            result.setCommandsPostRequestBodyCommandMember8(new CommandsPostRequestBodyCommandMember8());
            result.setCommandsPostRequestBodyCommandMember9(new CommandsPostRequestBodyCommandMember9());
            return result;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember1}
         * @return a {@link CommandsPostRequestBodyCommandMember1}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember1 getCommandsPostRequestBodyCommandMember1() {
            return this.commandsPostRequestBodyCommandMember1;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember10 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember10}
         * @return a {@link CommandsPostRequestBodyCommandMember10}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember10 getCommandsPostRequestBodyCommandMember10() {
            return this.commandsPostRequestBodyCommandMember10;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember11 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember11}
         * @return a {@link CommandsPostRequestBodyCommandMember11}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember11 getCommandsPostRequestBodyCommandMember11() {
            return this.commandsPostRequestBodyCommandMember11;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember12 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember12}
         * @return a {@link CommandsPostRequestBodyCommandMember12}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember12 getCommandsPostRequestBodyCommandMember12() {
            return this.commandsPostRequestBodyCommandMember12;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember13 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember13}
         * @return a {@link CommandsPostRequestBodyCommandMember13}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember13 getCommandsPostRequestBodyCommandMember13() {
            return this.commandsPostRequestBodyCommandMember13;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember14 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember14}
         * @return a {@link CommandsPostRequestBodyCommandMember14}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember14 getCommandsPostRequestBodyCommandMember14() {
            return this.commandsPostRequestBodyCommandMember14;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember15 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember15}
         * @return a {@link CommandsPostRequestBodyCommandMember15}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember15 getCommandsPostRequestBodyCommandMember15() {
            return this.commandsPostRequestBodyCommandMember15;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember16 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember16}
         * @return a {@link CommandsPostRequestBodyCommandMember16}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember16 getCommandsPostRequestBodyCommandMember16() {
            return this.commandsPostRequestBodyCommandMember16;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember17 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember17}
         * @return a {@link CommandsPostRequestBodyCommandMember17}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember17 getCommandsPostRequestBodyCommandMember17() {
            return this.commandsPostRequestBodyCommandMember17;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember18 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember18}
         * @return a {@link CommandsPostRequestBodyCommandMember18}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember18 getCommandsPostRequestBodyCommandMember18() {
            return this.commandsPostRequestBodyCommandMember18;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember19 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember19}
         * @return a {@link CommandsPostRequestBodyCommandMember19}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember19 getCommandsPostRequestBodyCommandMember19() {
            return this.commandsPostRequestBodyCommandMember19;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember2}
         * @return a {@link CommandsPostRequestBodyCommandMember2}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember2 getCommandsPostRequestBodyCommandMember2() {
            return this.commandsPostRequestBodyCommandMember2;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember20 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember20}
         * @return a {@link CommandsPostRequestBodyCommandMember20}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember20 getCommandsPostRequestBodyCommandMember20() {
            return this.commandsPostRequestBodyCommandMember20;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember21 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember21}
         * @return a {@link CommandsPostRequestBodyCommandMember21}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember21 getCommandsPostRequestBodyCommandMember21() {
            return this.commandsPostRequestBodyCommandMember21;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember22 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember22}
         * @return a {@link CommandsPostRequestBodyCommandMember22}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember22 getCommandsPostRequestBodyCommandMember22() {
            return this.commandsPostRequestBodyCommandMember22;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember23 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember23}
         * @return a {@link CommandsPostRequestBodyCommandMember23}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember23 getCommandsPostRequestBodyCommandMember23() {
            return this.commandsPostRequestBodyCommandMember23;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember24 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember24}
         * @return a {@link CommandsPostRequestBodyCommandMember24}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember24 getCommandsPostRequestBodyCommandMember24() {
            return this.commandsPostRequestBodyCommandMember24;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember25 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember25}
         * @return a {@link CommandsPostRequestBodyCommandMember25}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember25 getCommandsPostRequestBodyCommandMember25() {
            return this.commandsPostRequestBodyCommandMember25;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember26 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember26}
         * @return a {@link CommandsPostRequestBodyCommandMember26}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember26 getCommandsPostRequestBodyCommandMember26() {
            return this.commandsPostRequestBodyCommandMember26;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember27 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember27}
         * @return a {@link CommandsPostRequestBodyCommandMember27}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember27 getCommandsPostRequestBodyCommandMember27() {
            return this.commandsPostRequestBodyCommandMember27;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember28 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember28}
         * @return a {@link CommandsPostRequestBodyCommandMember28}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember28 getCommandsPostRequestBodyCommandMember28() {
            return this.commandsPostRequestBodyCommandMember28;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember29 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember29}
         * @return a {@link CommandsPostRequestBodyCommandMember29}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember29 getCommandsPostRequestBodyCommandMember29() {
            return this.commandsPostRequestBodyCommandMember29;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember3 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember3}
         * @return a {@link CommandsPostRequestBodyCommandMember3}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember3 getCommandsPostRequestBodyCommandMember3() {
            return this.commandsPostRequestBodyCommandMember3;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember30 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember30}
         * @return a {@link CommandsPostRequestBodyCommandMember30}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember30 getCommandsPostRequestBodyCommandMember30() {
            return this.commandsPostRequestBodyCommandMember30;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember31 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember31}
         * @return a {@link CommandsPostRequestBodyCommandMember31}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember31 getCommandsPostRequestBodyCommandMember31() {
            return this.commandsPostRequestBodyCommandMember31;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember32 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember32}
         * @return a {@link CommandsPostRequestBodyCommandMember32}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember32 getCommandsPostRequestBodyCommandMember32() {
            return this.commandsPostRequestBodyCommandMember32;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember33 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember33}
         * @return a {@link CommandsPostRequestBodyCommandMember33}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember33 getCommandsPostRequestBodyCommandMember33() {
            return this.commandsPostRequestBodyCommandMember33;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember34 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember34}
         * @return a {@link CommandsPostRequestBodyCommandMember34}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember34 getCommandsPostRequestBodyCommandMember34() {
            return this.commandsPostRequestBodyCommandMember34;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember35 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember35}
         * @return a {@link CommandsPostRequestBodyCommandMember35}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember35 getCommandsPostRequestBodyCommandMember35() {
            return this.commandsPostRequestBodyCommandMember35;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember36 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember36}
         * @return a {@link CommandsPostRequestBodyCommandMember36}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember36 getCommandsPostRequestBodyCommandMember36() {
            return this.commandsPostRequestBodyCommandMember36;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember37 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember37}
         * @return a {@link CommandsPostRequestBodyCommandMember37}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember37 getCommandsPostRequestBodyCommandMember37() {
            return this.commandsPostRequestBodyCommandMember37;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember38 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember38}
         * @return a {@link CommandsPostRequestBodyCommandMember38}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember38 getCommandsPostRequestBodyCommandMember38() {
            return this.commandsPostRequestBodyCommandMember38;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember39 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember39}
         * @return a {@link CommandsPostRequestBodyCommandMember39}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember39 getCommandsPostRequestBodyCommandMember39() {
            return this.commandsPostRequestBodyCommandMember39;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember4 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember4}
         * @return a {@link CommandsPostRequestBodyCommandMember4}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember4 getCommandsPostRequestBodyCommandMember4() {
            return this.commandsPostRequestBodyCommandMember4;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember40 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember40}
         * @return a {@link CommandsPostRequestBodyCommandMember40}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember40 getCommandsPostRequestBodyCommandMember40() {
            return this.commandsPostRequestBodyCommandMember40;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember41 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember41}
         * @return a {@link CommandsPostRequestBodyCommandMember41}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember41 getCommandsPostRequestBodyCommandMember41() {
            return this.commandsPostRequestBodyCommandMember41;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember42 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember42}
         * @return a {@link CommandsPostRequestBodyCommandMember42}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember42 getCommandsPostRequestBodyCommandMember42() {
            return this.commandsPostRequestBodyCommandMember42;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember43 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember43}
         * @return a {@link CommandsPostRequestBodyCommandMember43}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember43 getCommandsPostRequestBodyCommandMember43() {
            return this.commandsPostRequestBodyCommandMember43;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember44 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember44}
         * @return a {@link CommandsPostRequestBodyCommandMember44}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember44 getCommandsPostRequestBodyCommandMember44() {
            return this.commandsPostRequestBodyCommandMember44;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember45 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember45}
         * @return a {@link CommandsPostRequestBodyCommandMember45}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember45 getCommandsPostRequestBodyCommandMember45() {
            return this.commandsPostRequestBodyCommandMember45;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember46 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember46}
         * @return a {@link CommandsPostRequestBodyCommandMember46}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember46 getCommandsPostRequestBodyCommandMember46() {
            return this.commandsPostRequestBodyCommandMember46;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember47 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember47}
         * @return a {@link CommandsPostRequestBodyCommandMember47}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember47 getCommandsPostRequestBodyCommandMember47() {
            return this.commandsPostRequestBodyCommandMember47;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember5 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember5}
         * @return a {@link CommandsPostRequestBodyCommandMember5}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember5 getCommandsPostRequestBodyCommandMember5() {
            return this.commandsPostRequestBodyCommandMember5;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember6 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember6}
         * @return a {@link CommandsPostRequestBodyCommandMember6}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember6 getCommandsPostRequestBodyCommandMember6() {
            return this.commandsPostRequestBodyCommandMember6;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember7 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember7}
         * @return a {@link CommandsPostRequestBodyCommandMember7}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember7 getCommandsPostRequestBodyCommandMember7() {
            return this.commandsPostRequestBodyCommandMember7;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember8 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember8}
         * @return a {@link CommandsPostRequestBodyCommandMember8}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember8 getCommandsPostRequestBodyCommandMember8() {
            return this.commandsPostRequestBodyCommandMember8;
        }
        /**
         * Gets the commandsPostRequestBody_commandMember9 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember9}
         * @return a {@link CommandsPostRequestBodyCommandMember9}
         */
        @jakarta.annotation.Nullable
        public CommandsPostRequestBodyCommandMember9 getCommandsPostRequestBodyCommandMember9() {
            return this.commandsPostRequestBodyCommandMember9;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCommandsPostRequestBodyCommandMember1() != null || this.getCommandsPostRequestBodyCommandMember10() != null || this.getCommandsPostRequestBodyCommandMember11() != null || this.getCommandsPostRequestBodyCommandMember12() != null || this.getCommandsPostRequestBodyCommandMember13() != null || this.getCommandsPostRequestBodyCommandMember14() != null || this.getCommandsPostRequestBodyCommandMember15() != null || this.getCommandsPostRequestBodyCommandMember16() != null || this.getCommandsPostRequestBodyCommandMember17() != null || this.getCommandsPostRequestBodyCommandMember18() != null || this.getCommandsPostRequestBodyCommandMember19() != null || this.getCommandsPostRequestBodyCommandMember2() != null || this.getCommandsPostRequestBodyCommandMember20() != null || this.getCommandsPostRequestBodyCommandMember21() != null || this.getCommandsPostRequestBodyCommandMember22() != null || this.getCommandsPostRequestBodyCommandMember23() != null || this.getCommandsPostRequestBodyCommandMember24() != null || this.getCommandsPostRequestBodyCommandMember25() != null || this.getCommandsPostRequestBodyCommandMember26() != null || this.getCommandsPostRequestBodyCommandMember27() != null || this.getCommandsPostRequestBodyCommandMember28() != null || this.getCommandsPostRequestBodyCommandMember29() != null || this.getCommandsPostRequestBodyCommandMember3() != null || this.getCommandsPostRequestBodyCommandMember30() != null || this.getCommandsPostRequestBodyCommandMember31() != null || this.getCommandsPostRequestBodyCommandMember32() != null || this.getCommandsPostRequestBodyCommandMember33() != null || this.getCommandsPostRequestBodyCommandMember34() != null || this.getCommandsPostRequestBodyCommandMember35() != null || this.getCommandsPostRequestBodyCommandMember36() != null || this.getCommandsPostRequestBodyCommandMember37() != null || this.getCommandsPostRequestBodyCommandMember38() != null || this.getCommandsPostRequestBodyCommandMember39() != null || this.getCommandsPostRequestBodyCommandMember4() != null || this.getCommandsPostRequestBodyCommandMember40() != null || this.getCommandsPostRequestBodyCommandMember41() != null || this.getCommandsPostRequestBodyCommandMember42() != null || this.getCommandsPostRequestBodyCommandMember43() != null || this.getCommandsPostRequestBodyCommandMember44() != null || this.getCommandsPostRequestBodyCommandMember45() != null || this.getCommandsPostRequestBodyCommandMember46() != null || this.getCommandsPostRequestBodyCommandMember47() != null || this.getCommandsPostRequestBodyCommandMember5() != null || this.getCommandsPostRequestBodyCommandMember6() != null || this.getCommandsPostRequestBodyCommandMember7() != null || this.getCommandsPostRequestBodyCommandMember8() != null || this.getCommandsPostRequestBodyCommandMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCommandsPostRequestBodyCommandMember1(), this.getCommandsPostRequestBodyCommandMember10(), this.getCommandsPostRequestBodyCommandMember11(), this.getCommandsPostRequestBodyCommandMember12(), this.getCommandsPostRequestBodyCommandMember13(), this.getCommandsPostRequestBodyCommandMember14(), this.getCommandsPostRequestBodyCommandMember15(), this.getCommandsPostRequestBodyCommandMember16(), this.getCommandsPostRequestBodyCommandMember17(), this.getCommandsPostRequestBodyCommandMember18(), this.getCommandsPostRequestBodyCommandMember19(), this.getCommandsPostRequestBodyCommandMember2(), this.getCommandsPostRequestBodyCommandMember20(), this.getCommandsPostRequestBodyCommandMember21(), this.getCommandsPostRequestBodyCommandMember22(), this.getCommandsPostRequestBodyCommandMember23(), this.getCommandsPostRequestBodyCommandMember24(), this.getCommandsPostRequestBodyCommandMember25(), this.getCommandsPostRequestBodyCommandMember26(), this.getCommandsPostRequestBodyCommandMember27(), this.getCommandsPostRequestBodyCommandMember28(), this.getCommandsPostRequestBodyCommandMember29(), this.getCommandsPostRequestBodyCommandMember3(), this.getCommandsPostRequestBodyCommandMember30(), this.getCommandsPostRequestBodyCommandMember31(), this.getCommandsPostRequestBodyCommandMember32(), this.getCommandsPostRequestBodyCommandMember33(), this.getCommandsPostRequestBodyCommandMember34(), this.getCommandsPostRequestBodyCommandMember35(), this.getCommandsPostRequestBodyCommandMember36(), this.getCommandsPostRequestBodyCommandMember37(), this.getCommandsPostRequestBodyCommandMember38(), this.getCommandsPostRequestBodyCommandMember39(), this.getCommandsPostRequestBodyCommandMember4(), this.getCommandsPostRequestBodyCommandMember40(), this.getCommandsPostRequestBodyCommandMember41(), this.getCommandsPostRequestBodyCommandMember42(), this.getCommandsPostRequestBodyCommandMember43(), this.getCommandsPostRequestBodyCommandMember44(), this.getCommandsPostRequestBodyCommandMember45(), this.getCommandsPostRequestBodyCommandMember46(), this.getCommandsPostRequestBodyCommandMember47(), this.getCommandsPostRequestBodyCommandMember5(), this.getCommandsPostRequestBodyCommandMember6(), this.getCommandsPostRequestBodyCommandMember7(), this.getCommandsPostRequestBodyCommandMember8(), this.getCommandsPostRequestBodyCommandMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCommandsPostRequestBodyCommandMember1(), this.getCommandsPostRequestBodyCommandMember10(), this.getCommandsPostRequestBodyCommandMember11(), this.getCommandsPostRequestBodyCommandMember12(), this.getCommandsPostRequestBodyCommandMember13(), this.getCommandsPostRequestBodyCommandMember14(), this.getCommandsPostRequestBodyCommandMember15(), this.getCommandsPostRequestBodyCommandMember16(), this.getCommandsPostRequestBodyCommandMember17(), this.getCommandsPostRequestBodyCommandMember18(), this.getCommandsPostRequestBodyCommandMember19(), this.getCommandsPostRequestBodyCommandMember2(), this.getCommandsPostRequestBodyCommandMember20(), this.getCommandsPostRequestBodyCommandMember21(), this.getCommandsPostRequestBodyCommandMember22(), this.getCommandsPostRequestBodyCommandMember23(), this.getCommandsPostRequestBodyCommandMember24(), this.getCommandsPostRequestBodyCommandMember25(), this.getCommandsPostRequestBodyCommandMember26(), this.getCommandsPostRequestBodyCommandMember27(), this.getCommandsPostRequestBodyCommandMember28(), this.getCommandsPostRequestBodyCommandMember29(), this.getCommandsPostRequestBodyCommandMember3(), this.getCommandsPostRequestBodyCommandMember30(), this.getCommandsPostRequestBodyCommandMember31(), this.getCommandsPostRequestBodyCommandMember32(), this.getCommandsPostRequestBodyCommandMember33(), this.getCommandsPostRequestBodyCommandMember34(), this.getCommandsPostRequestBodyCommandMember35(), this.getCommandsPostRequestBodyCommandMember36(), this.getCommandsPostRequestBodyCommandMember37(), this.getCommandsPostRequestBodyCommandMember38(), this.getCommandsPostRequestBodyCommandMember39(), this.getCommandsPostRequestBodyCommandMember4(), this.getCommandsPostRequestBodyCommandMember40(), this.getCommandsPostRequestBodyCommandMember41(), this.getCommandsPostRequestBodyCommandMember42(), this.getCommandsPostRequestBodyCommandMember43(), this.getCommandsPostRequestBodyCommandMember44(), this.getCommandsPostRequestBodyCommandMember45(), this.getCommandsPostRequestBodyCommandMember46(), this.getCommandsPostRequestBodyCommandMember47(), this.getCommandsPostRequestBodyCommandMember5(), this.getCommandsPostRequestBodyCommandMember6(), this.getCommandsPostRequestBodyCommandMember7(), this.getCommandsPostRequestBodyCommandMember8(), this.getCommandsPostRequestBodyCommandMember9());
        }
        /**
         * Sets the commandsPostRequestBody_commandMember1 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember1}
         * @param value Value to set for the commandsPostRequestBody_commandMember1 property.
         */
        public void setCommandsPostRequestBodyCommandMember1(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember1 value) {
            this.commandsPostRequestBodyCommandMember1 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember10 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember10}
         * @param value Value to set for the commandsPostRequestBody_commandMember10 property.
         */
        public void setCommandsPostRequestBodyCommandMember10(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember10 value) {
            this.commandsPostRequestBodyCommandMember10 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember11 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember11}
         * @param value Value to set for the commandsPostRequestBody_commandMember11 property.
         */
        public void setCommandsPostRequestBodyCommandMember11(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember11 value) {
            this.commandsPostRequestBodyCommandMember11 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember12 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember12}
         * @param value Value to set for the commandsPostRequestBody_commandMember12 property.
         */
        public void setCommandsPostRequestBodyCommandMember12(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember12 value) {
            this.commandsPostRequestBodyCommandMember12 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember13 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember13}
         * @param value Value to set for the commandsPostRequestBody_commandMember13 property.
         */
        public void setCommandsPostRequestBodyCommandMember13(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember13 value) {
            this.commandsPostRequestBodyCommandMember13 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember14 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember14}
         * @param value Value to set for the commandsPostRequestBody_commandMember14 property.
         */
        public void setCommandsPostRequestBodyCommandMember14(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember14 value) {
            this.commandsPostRequestBodyCommandMember14 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember15 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember15}
         * @param value Value to set for the commandsPostRequestBody_commandMember15 property.
         */
        public void setCommandsPostRequestBodyCommandMember15(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember15 value) {
            this.commandsPostRequestBodyCommandMember15 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember16 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember16}
         * @param value Value to set for the commandsPostRequestBody_commandMember16 property.
         */
        public void setCommandsPostRequestBodyCommandMember16(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember16 value) {
            this.commandsPostRequestBodyCommandMember16 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember17 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember17}
         * @param value Value to set for the commandsPostRequestBody_commandMember17 property.
         */
        public void setCommandsPostRequestBodyCommandMember17(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember17 value) {
            this.commandsPostRequestBodyCommandMember17 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember18 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember18}
         * @param value Value to set for the commandsPostRequestBody_commandMember18 property.
         */
        public void setCommandsPostRequestBodyCommandMember18(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember18 value) {
            this.commandsPostRequestBodyCommandMember18 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember19 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember19}
         * @param value Value to set for the commandsPostRequestBody_commandMember19 property.
         */
        public void setCommandsPostRequestBodyCommandMember19(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember19 value) {
            this.commandsPostRequestBodyCommandMember19 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember2 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember2}
         * @param value Value to set for the commandsPostRequestBody_commandMember2 property.
         */
        public void setCommandsPostRequestBodyCommandMember2(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember2 value) {
            this.commandsPostRequestBodyCommandMember2 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember20 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember20}
         * @param value Value to set for the commandsPostRequestBody_commandMember20 property.
         */
        public void setCommandsPostRequestBodyCommandMember20(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember20 value) {
            this.commandsPostRequestBodyCommandMember20 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember21 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember21}
         * @param value Value to set for the commandsPostRequestBody_commandMember21 property.
         */
        public void setCommandsPostRequestBodyCommandMember21(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember21 value) {
            this.commandsPostRequestBodyCommandMember21 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember22 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember22}
         * @param value Value to set for the commandsPostRequestBody_commandMember22 property.
         */
        public void setCommandsPostRequestBodyCommandMember22(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember22 value) {
            this.commandsPostRequestBodyCommandMember22 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember23 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember23}
         * @param value Value to set for the commandsPostRequestBody_commandMember23 property.
         */
        public void setCommandsPostRequestBodyCommandMember23(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember23 value) {
            this.commandsPostRequestBodyCommandMember23 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember24 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember24}
         * @param value Value to set for the commandsPostRequestBody_commandMember24 property.
         */
        public void setCommandsPostRequestBodyCommandMember24(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember24 value) {
            this.commandsPostRequestBodyCommandMember24 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember25 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember25}
         * @param value Value to set for the commandsPostRequestBody_commandMember25 property.
         */
        public void setCommandsPostRequestBodyCommandMember25(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember25 value) {
            this.commandsPostRequestBodyCommandMember25 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember26 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember26}
         * @param value Value to set for the commandsPostRequestBody_commandMember26 property.
         */
        public void setCommandsPostRequestBodyCommandMember26(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember26 value) {
            this.commandsPostRequestBodyCommandMember26 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember27 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember27}
         * @param value Value to set for the commandsPostRequestBody_commandMember27 property.
         */
        public void setCommandsPostRequestBodyCommandMember27(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember27 value) {
            this.commandsPostRequestBodyCommandMember27 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember28 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember28}
         * @param value Value to set for the commandsPostRequestBody_commandMember28 property.
         */
        public void setCommandsPostRequestBodyCommandMember28(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember28 value) {
            this.commandsPostRequestBodyCommandMember28 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember29 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember29}
         * @param value Value to set for the commandsPostRequestBody_commandMember29 property.
         */
        public void setCommandsPostRequestBodyCommandMember29(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember29 value) {
            this.commandsPostRequestBodyCommandMember29 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember3 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember3}
         * @param value Value to set for the commandsPostRequestBody_commandMember3 property.
         */
        public void setCommandsPostRequestBodyCommandMember3(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember3 value) {
            this.commandsPostRequestBodyCommandMember3 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember30 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember30}
         * @param value Value to set for the commandsPostRequestBody_commandMember30 property.
         */
        public void setCommandsPostRequestBodyCommandMember30(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember30 value) {
            this.commandsPostRequestBodyCommandMember30 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember31 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember31}
         * @param value Value to set for the commandsPostRequestBody_commandMember31 property.
         */
        public void setCommandsPostRequestBodyCommandMember31(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember31 value) {
            this.commandsPostRequestBodyCommandMember31 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember32 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember32}
         * @param value Value to set for the commandsPostRequestBody_commandMember32 property.
         */
        public void setCommandsPostRequestBodyCommandMember32(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember32 value) {
            this.commandsPostRequestBodyCommandMember32 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember33 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember33}
         * @param value Value to set for the commandsPostRequestBody_commandMember33 property.
         */
        public void setCommandsPostRequestBodyCommandMember33(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember33 value) {
            this.commandsPostRequestBodyCommandMember33 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember34 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember34}
         * @param value Value to set for the commandsPostRequestBody_commandMember34 property.
         */
        public void setCommandsPostRequestBodyCommandMember34(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember34 value) {
            this.commandsPostRequestBodyCommandMember34 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember35 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember35}
         * @param value Value to set for the commandsPostRequestBody_commandMember35 property.
         */
        public void setCommandsPostRequestBodyCommandMember35(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember35 value) {
            this.commandsPostRequestBodyCommandMember35 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember36 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember36}
         * @param value Value to set for the commandsPostRequestBody_commandMember36 property.
         */
        public void setCommandsPostRequestBodyCommandMember36(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember36 value) {
            this.commandsPostRequestBodyCommandMember36 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember37 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember37}
         * @param value Value to set for the commandsPostRequestBody_commandMember37 property.
         */
        public void setCommandsPostRequestBodyCommandMember37(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember37 value) {
            this.commandsPostRequestBodyCommandMember37 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember38 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember38}
         * @param value Value to set for the commandsPostRequestBody_commandMember38 property.
         */
        public void setCommandsPostRequestBodyCommandMember38(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember38 value) {
            this.commandsPostRequestBodyCommandMember38 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember39 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember39}
         * @param value Value to set for the commandsPostRequestBody_commandMember39 property.
         */
        public void setCommandsPostRequestBodyCommandMember39(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember39 value) {
            this.commandsPostRequestBodyCommandMember39 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember4 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember4}
         * @param value Value to set for the commandsPostRequestBody_commandMember4 property.
         */
        public void setCommandsPostRequestBodyCommandMember4(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember4 value) {
            this.commandsPostRequestBodyCommandMember4 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember40 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember40}
         * @param value Value to set for the commandsPostRequestBody_commandMember40 property.
         */
        public void setCommandsPostRequestBodyCommandMember40(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember40 value) {
            this.commandsPostRequestBodyCommandMember40 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember41 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember41}
         * @param value Value to set for the commandsPostRequestBody_commandMember41 property.
         */
        public void setCommandsPostRequestBodyCommandMember41(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember41 value) {
            this.commandsPostRequestBodyCommandMember41 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember42 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember42}
         * @param value Value to set for the commandsPostRequestBody_commandMember42 property.
         */
        public void setCommandsPostRequestBodyCommandMember42(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember42 value) {
            this.commandsPostRequestBodyCommandMember42 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember43 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember43}
         * @param value Value to set for the commandsPostRequestBody_commandMember43 property.
         */
        public void setCommandsPostRequestBodyCommandMember43(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember43 value) {
            this.commandsPostRequestBodyCommandMember43 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember44 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember44}
         * @param value Value to set for the commandsPostRequestBody_commandMember44 property.
         */
        public void setCommandsPostRequestBodyCommandMember44(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember44 value) {
            this.commandsPostRequestBodyCommandMember44 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember45 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember45}
         * @param value Value to set for the commandsPostRequestBody_commandMember45 property.
         */
        public void setCommandsPostRequestBodyCommandMember45(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember45 value) {
            this.commandsPostRequestBodyCommandMember45 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember46 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember46}
         * @param value Value to set for the commandsPostRequestBody_commandMember46 property.
         */
        public void setCommandsPostRequestBodyCommandMember46(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember46 value) {
            this.commandsPostRequestBodyCommandMember46 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember47 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember47}
         * @param value Value to set for the commandsPostRequestBody_commandMember47 property.
         */
        public void setCommandsPostRequestBodyCommandMember47(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember47 value) {
            this.commandsPostRequestBodyCommandMember47 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember5 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember5}
         * @param value Value to set for the commandsPostRequestBody_commandMember5 property.
         */
        public void setCommandsPostRequestBodyCommandMember5(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember5 value) {
            this.commandsPostRequestBodyCommandMember5 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember6 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember6}
         * @param value Value to set for the commandsPostRequestBody_commandMember6 property.
         */
        public void setCommandsPostRequestBodyCommandMember6(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember6 value) {
            this.commandsPostRequestBodyCommandMember6 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember7 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember7}
         * @param value Value to set for the commandsPostRequestBody_commandMember7 property.
         */
        public void setCommandsPostRequestBodyCommandMember7(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember7 value) {
            this.commandsPostRequestBodyCommandMember7 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember8 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember8}
         * @param value Value to set for the commandsPostRequestBody_commandMember8 property.
         */
        public void setCommandsPostRequestBodyCommandMember8(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember8 value) {
            this.commandsPostRequestBodyCommandMember8 = value;
        }
        /**
         * Sets the commandsPostRequestBody_commandMember9 property value. Composed type representation for type {@link CommandsPostRequestBodyCommandMember9}
         * @param value Value to set for the commandsPostRequestBody_commandMember9 property.
         */
        public void setCommandsPostRequestBodyCommandMember9(@jakarta.annotation.Nullable final CommandsPostRequestBodyCommandMember9 value) {
            this.commandsPostRequestBodyCommandMember9 = value;
        }
    }
}
