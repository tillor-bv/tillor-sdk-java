package eu.tillor.sdk.generated.orgs.item.connectordevicekeyrequests;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.connectordevicekeyrequests.item.ConnectorDeviceKeyRequestsItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/connector-device-key-requests
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConnectorDeviceKeyRequestsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.connectorDeviceKeyRequests.item collection
     * @param id Unique identifier of the item
     * @return a {@link ConnectorDeviceKeyRequestsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConnectorDeviceKeyRequestsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new ConnectorDeviceKeyRequestsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ConnectorDeviceKeyRequestsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConnectorDeviceKeyRequestsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/connector-device-key-requests", pathParameters);
    }
    /**
     * Instantiates a new {@link ConnectorDeviceKeyRequestsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConnectorDeviceKeyRequestsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/connector-device-key-requests", rawUrl);
    }
}
