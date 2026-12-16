package eu.tillor.sdk.generated.account;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.account.me.MeRequestBuilder;
import eu.tillor.sdk.generated.account.revokesession.RevokeSessionRequestBuilder;
import eu.tillor.sdk.generated.account.sessions.SessionsRequestBuilder;
import eu.tillor.sdk.generated.account.settings.SettingsRequestBuilder;
import eu.tillor.sdk.generated.account.updatelocale.UpdateLocaleRequestBuilder;
import eu.tillor.sdk.generated.account.updatephone.UpdatePhoneRequestBuilder;
import eu.tillor.sdk.generated.account.user.UserRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /account
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccountRequestBuilder extends BaseRequestBuilder {
    /**
     * The me property
     * @return a {@link MeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MeRequestBuilder me() {
        return new MeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The revokeSession property
     * @return a {@link RevokeSessionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RevokeSessionRequestBuilder revokeSession() {
        return new RevokeSessionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sessions property
     * @return a {@link SessionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SessionsRequestBuilder sessions() {
        return new SessionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The settings property
     * @return a {@link SettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SettingsRequestBuilder settings() {
        return new SettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The updateLocale property
     * @return a {@link UpdateLocaleRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UpdateLocaleRequestBuilder updateLocale() {
        return new UpdateLocaleRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The updatePhone property
     * @return a {@link UpdatePhoneRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UpdatePhoneRequestBuilder updatePhone() {
        return new UpdatePhoneRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The user property
     * @return a {@link UserRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UserRequestBuilder user() {
        return new UserRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link AccountRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccountRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/account", pathParameters);
    }
    /**
     * Instantiates a new {@link AccountRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AccountRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/account", rawUrl);
    }
}
