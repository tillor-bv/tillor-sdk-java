package eu.tillor.sdk.generated.orgs.item.connectordevicekeyrequests.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.connectordevicekeyrequests.item.approve.ApproveRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.connectordevicekeyrequests.item.reject.RejectRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/connector-device-key-requests/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConnectorDeviceKeyRequestsItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The approve property
     * @return a {@link ApproveRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ApproveRequestBuilder approve() {
        return new ApproveRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reject property
     * @return a {@link RejectRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RejectRequestBuilder reject() {
        return new RejectRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ConnectorDeviceKeyRequestsItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConnectorDeviceKeyRequestsItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/connector-device-key-requests/{id}", pathParameters);
    }
    /**
     * Instantiates a new {@link ConnectorDeviceKeyRequestsItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ConnectorDeviceKeyRequestsItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/connector-device-key-requests/{id}", rawUrl);
    }
}
