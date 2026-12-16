package eu.tillor.sdk.generated.orgs.item.mqtt;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.mqtt.credentials.CredentialsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mqtt.staticcredentials.StaticCredentialsRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/mqtt
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MqttRequestBuilder extends BaseRequestBuilder {
    /**
     * The credentials property
     * @return a {@link CredentialsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CredentialsRequestBuilder credentials() {
        return new CredentialsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The staticCredentials property
     * @return a {@link StaticCredentialsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StaticCredentialsRequestBuilder staticCredentials() {
        return new StaticCredentialsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link MqttRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MqttRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mqtt", pathParameters);
    }
    /**
     * Instantiates a new {@link MqttRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MqttRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mqtt", rawUrl);
    }
}
