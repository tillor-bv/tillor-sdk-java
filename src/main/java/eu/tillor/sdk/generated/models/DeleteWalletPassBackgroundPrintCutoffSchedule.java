package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeleteWalletPassBackgroundPrintCutoffSchedule implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The friday property
     */
    private java.util.List<Double> friday;
    /**
     * The monday property
     */
    private java.util.List<Double> monday;
    /**
     * The saturday property
     */
    private java.util.List<Double> saturday;
    /**
     * The sunday property
     */
    private java.util.List<Double> sunday;
    /**
     * The thursday property
     */
    private java.util.List<Double> thursday;
    /**
     * The tuesday property
     */
    private java.util.List<Double> tuesday;
    /**
     * The wednesday property
     */
    private java.util.List<Double> wednesday;
    /**
     * Instantiates a new {@link DeleteWalletPassBackgroundPrintCutoffSchedule} and sets the default values.
     */
    public DeleteWalletPassBackgroundPrintCutoffSchedule() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeleteWalletPassBackgroundPrintCutoffSchedule}
     */
    @jakarta.annotation.Nonnull
    public static DeleteWalletPassBackgroundPrintCutoffSchedule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeleteWalletPassBackgroundPrintCutoffSchedule();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("friday", (n) -> { this.setFriday(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("monday", (n) -> { this.setMonday(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("saturday", (n) -> { this.setSaturday(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("sunday", (n) -> { this.setSunday(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("thursday", (n) -> { this.setThursday(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("tuesday", (n) -> { this.setTuesday(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("wednesday", (n) -> { this.setWednesday(n.getCollectionOfPrimitiveValues(Double.class)); });
        return deserializerMap;
    }
    /**
     * Gets the friday property value. The friday property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getFriday() {
        return this.friday;
    }
    /**
     * Gets the monday property value. The monday property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getMonday() {
        return this.monday;
    }
    /**
     * Gets the saturday property value. The saturday property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getSaturday() {
        return this.saturday;
    }
    /**
     * Gets the sunday property value. The sunday property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getSunday() {
        return this.sunday;
    }
    /**
     * Gets the thursday property value. The thursday property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getThursday() {
        return this.thursday;
    }
    /**
     * Gets the tuesday property value. The tuesday property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getTuesday() {
        return this.tuesday;
    }
    /**
     * Gets the wednesday property value. The wednesday property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getWednesday() {
        return this.wednesday;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("friday", this.getFriday());
        writer.writeCollectionOfPrimitiveValues("monday", this.getMonday());
        writer.writeCollectionOfPrimitiveValues("saturday", this.getSaturday());
        writer.writeCollectionOfPrimitiveValues("sunday", this.getSunday());
        writer.writeCollectionOfPrimitiveValues("thursday", this.getThursday());
        writer.writeCollectionOfPrimitiveValues("tuesday", this.getTuesday());
        writer.writeCollectionOfPrimitiveValues("wednesday", this.getWednesday());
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
     * Sets the friday property value. The friday property
     * @param value Value to set for the friday property.
     */
    public void setFriday(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.friday = value;
    }
    /**
     * Sets the monday property value. The monday property
     * @param value Value to set for the monday property.
     */
    public void setMonday(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.monday = value;
    }
    /**
     * Sets the saturday property value. The saturday property
     * @param value Value to set for the saturday property.
     */
    public void setSaturday(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.saturday = value;
    }
    /**
     * Sets the sunday property value. The sunday property
     * @param value Value to set for the sunday property.
     */
    public void setSunday(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.sunday = value;
    }
    /**
     * Sets the thursday property value. The thursday property
     * @param value Value to set for the thursday property.
     */
    public void setThursday(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.thursday = value;
    }
    /**
     * Sets the tuesday property value. The tuesday property
     * @param value Value to set for the tuesday property.
     */
    public void setTuesday(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.tuesday = value;
    }
    /**
     * Sets the wednesday property value. The wednesday property
     * @param value Value to set for the wednesday property.
     */
    public void setWednesday(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.wednesday = value;
    }
}
