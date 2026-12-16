package eu.tillor.sdk.generated.orgs.item.admisol.custopendocs;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustOpenDocsGetResponseADMISOLDOC implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The AD_ID property
     */
    private String aDID;
    /**
     * The AT_ID property
     */
    private String aTID;
    /**
     * The BALANCE property
     */
    private String bALANCE;
    /**
     * The DP_ID property
     */
    private String dPID;
    /**
     * The DT_ID property
     */
    private String dTID;
    /**
     * The LD_INFO property
     */
    private String lDINFO;
    /**
     * The LH_BOOKDATE property
     */
    private String lHBOOKDATE;
    /**
     * The LH_DOCDATE property
     */
    private String lHDOCDATE;
    /**
     * The LH_DOCREF property
     */
    private String lHDOCREF;
    /**
     * The LH_DUEDATE property
     */
    private String lHDUEDATE;
    /**
     * The LH_ID property
     */
    private String lHID;
    /**
     * The PR_YEAR property
     */
    private String pRYEAR;
    /**
     * The TOTAL property
     */
    private String tOTAL;
    /**
     * Instantiates a new {@link CustOpenDocsGetResponseADMISOLDOC} and sets the default values.
     */
    public CustOpenDocsGetResponseADMISOLDOC() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustOpenDocsGetResponseADMISOLDOC}
     */
    @jakarta.annotation.Nonnull
    public static CustOpenDocsGetResponseADMISOLDOC createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustOpenDocsGetResponseADMISOLDOC();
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
     * Gets the AD_ID property value. The AD_ID property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getADID() {
        return this.aDID;
    }
    /**
     * Gets the AT_ID property value. The AT_ID property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getATID() {
        return this.aTID;
    }
    /**
     * Gets the BALANCE property value. The BALANCE property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBALANCE() {
        return this.bALANCE;
    }
    /**
     * Gets the DP_ID property value. The DP_ID property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDPID() {
        return this.dPID;
    }
    /**
     * Gets the DT_ID property value. The DT_ID property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDTID() {
        return this.dTID;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("AD_ID", (n) -> { this.setADID(n.getStringValue()); });
        deserializerMap.put("AT_ID", (n) -> { this.setATID(n.getStringValue()); });
        deserializerMap.put("BALANCE", (n) -> { this.setBALANCE(n.getStringValue()); });
        deserializerMap.put("DP_ID", (n) -> { this.setDPID(n.getStringValue()); });
        deserializerMap.put("DT_ID", (n) -> { this.setDTID(n.getStringValue()); });
        deserializerMap.put("LD_INFO", (n) -> { this.setLDINFO(n.getStringValue()); });
        deserializerMap.put("LH_BOOKDATE", (n) -> { this.setLHBOOKDATE(n.getStringValue()); });
        deserializerMap.put("LH_DOCDATE", (n) -> { this.setLHDOCDATE(n.getStringValue()); });
        deserializerMap.put("LH_DOCREF", (n) -> { this.setLHDOCREF(n.getStringValue()); });
        deserializerMap.put("LH_DUEDATE", (n) -> { this.setLHDUEDATE(n.getStringValue()); });
        deserializerMap.put("LH_ID", (n) -> { this.setLHID(n.getStringValue()); });
        deserializerMap.put("PR_YEAR", (n) -> { this.setPRYEAR(n.getStringValue()); });
        deserializerMap.put("TOTAL", (n) -> { this.setTOTAL(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the LD_INFO property value. The LD_INFO property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLDINFO() {
        return this.lDINFO;
    }
    /**
     * Gets the LH_BOOKDATE property value. The LH_BOOKDATE property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLHBOOKDATE() {
        return this.lHBOOKDATE;
    }
    /**
     * Gets the LH_DOCDATE property value. The LH_DOCDATE property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLHDOCDATE() {
        return this.lHDOCDATE;
    }
    /**
     * Gets the LH_DOCREF property value. The LH_DOCREF property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLHDOCREF() {
        return this.lHDOCREF;
    }
    /**
     * Gets the LH_DUEDATE property value. The LH_DUEDATE property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLHDUEDATE() {
        return this.lHDUEDATE;
    }
    /**
     * Gets the LH_ID property value. The LH_ID property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLHID() {
        return this.lHID;
    }
    /**
     * Gets the PR_YEAR property value. The PR_YEAR property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPRYEAR() {
        return this.pRYEAR;
    }
    /**
     * Gets the TOTAL property value. The TOTAL property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTOTAL() {
        return this.tOTAL;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("AD_ID", this.getADID());
        writer.writeStringValue("AT_ID", this.getATID());
        writer.writeStringValue("BALANCE", this.getBALANCE());
        writer.writeStringValue("DP_ID", this.getDPID());
        writer.writeStringValue("DT_ID", this.getDTID());
        writer.writeStringValue("LD_INFO", this.getLDINFO());
        writer.writeStringValue("LH_BOOKDATE", this.getLHBOOKDATE());
        writer.writeStringValue("LH_DOCDATE", this.getLHDOCDATE());
        writer.writeStringValue("LH_DOCREF", this.getLHDOCREF());
        writer.writeStringValue("LH_DUEDATE", this.getLHDUEDATE());
        writer.writeStringValue("LH_ID", this.getLHID());
        writer.writeStringValue("PR_YEAR", this.getPRYEAR());
        writer.writeStringValue("TOTAL", this.getTOTAL());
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
     * Sets the AD_ID property value. The AD_ID property
     * @param value Value to set for the AD_ID property.
     */
    public void setADID(@jakarta.annotation.Nullable final String value) {
        this.aDID = value;
    }
    /**
     * Sets the AT_ID property value. The AT_ID property
     * @param value Value to set for the AT_ID property.
     */
    public void setATID(@jakarta.annotation.Nullable final String value) {
        this.aTID = value;
    }
    /**
     * Sets the BALANCE property value. The BALANCE property
     * @param value Value to set for the BALANCE property.
     */
    public void setBALANCE(@jakarta.annotation.Nullable final String value) {
        this.bALANCE = value;
    }
    /**
     * Sets the DP_ID property value. The DP_ID property
     * @param value Value to set for the DP_ID property.
     */
    public void setDPID(@jakarta.annotation.Nullable final String value) {
        this.dPID = value;
    }
    /**
     * Sets the DT_ID property value. The DT_ID property
     * @param value Value to set for the DT_ID property.
     */
    public void setDTID(@jakarta.annotation.Nullable final String value) {
        this.dTID = value;
    }
    /**
     * Sets the LD_INFO property value. The LD_INFO property
     * @param value Value to set for the LD_INFO property.
     */
    public void setLDINFO(@jakarta.annotation.Nullable final String value) {
        this.lDINFO = value;
    }
    /**
     * Sets the LH_BOOKDATE property value. The LH_BOOKDATE property
     * @param value Value to set for the LH_BOOKDATE property.
     */
    public void setLHBOOKDATE(@jakarta.annotation.Nullable final String value) {
        this.lHBOOKDATE = value;
    }
    /**
     * Sets the LH_DOCDATE property value. The LH_DOCDATE property
     * @param value Value to set for the LH_DOCDATE property.
     */
    public void setLHDOCDATE(@jakarta.annotation.Nullable final String value) {
        this.lHDOCDATE = value;
    }
    /**
     * Sets the LH_DOCREF property value. The LH_DOCREF property
     * @param value Value to set for the LH_DOCREF property.
     */
    public void setLHDOCREF(@jakarta.annotation.Nullable final String value) {
        this.lHDOCREF = value;
    }
    /**
     * Sets the LH_DUEDATE property value. The LH_DUEDATE property
     * @param value Value to set for the LH_DUEDATE property.
     */
    public void setLHDUEDATE(@jakarta.annotation.Nullable final String value) {
        this.lHDUEDATE = value;
    }
    /**
     * Sets the LH_ID property value. The LH_ID property
     * @param value Value to set for the LH_ID property.
     */
    public void setLHID(@jakarta.annotation.Nullable final String value) {
        this.lHID = value;
    }
    /**
     * Sets the PR_YEAR property value. The PR_YEAR property
     * @param value Value to set for the PR_YEAR property.
     */
    public void setPRYEAR(@jakarta.annotation.Nullable final String value) {
        this.pRYEAR = value;
    }
    /**
     * Sets the TOTAL property value. The TOTAL property
     * @param value Value to set for the TOTAL property.
     */
    public void setTOTAL(@jakarta.annotation.Nullable final String value) {
        this.tOTAL = value;
    }
}
