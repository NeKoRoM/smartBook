package ru.yoomoney.sdk.auth.api;

import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import ru.yoomoney.sdk.auth.api.account.AccountApi;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeApi;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeApi;
import ru.yoomoney.sdk.auth.api.account.phoneChange.PhoneChangeApi;
import ru.yoomoney.sdk.auth.api.account.socialAccount.SocialAccountApi;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationApi;
import ru.yoomoney.sdk.auth.api.core.CoreApi;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthApi;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentApi;
import ru.yoomoney.sdk.auth.api.login.LoginApi;
import ru.yoomoney.sdk.auth.api.migration.MigrationApi;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryApi;
import ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketApi;
import ru.yoomoney.sdk.auth.api.signIn.SignInApi;
import ru.yoomoney.sdk.auth.api.webAuthorization.WebAuthorizationApi;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020)R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/ApiClient;", "", "httpClient", "Lokhttp3/OkHttpClient;", "baseUrl", "", "gson", "Lcom/google/gson/Gson;", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Lcom/google/gson/Gson;)V", "retrofit", "Lretrofit2/Retrofit;", "kotlin.jvm.PlatformType", "getAccountApi", "Lru/yoomoney/sdk/auth/api/account/AccountApi;", "getAuxAuthorizationApi", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationApi;", "getCoreApi", "Lru/yoomoney/sdk/auth/api/core/CoreApi;", "getCryptogramAuthApi", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthApi;", "getEmailChangeApi", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeApi;", "getEnrollmentApi", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentApi;", "getLoginApi", "Lru/yoomoney/sdk/auth/api/login/LoginApi;", "getMigrationApi", "Lru/yoomoney/sdk/auth/api/migration/MigrationApi;", "getPasswordChangeApi", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeApi;", "getPasswordRecoveryApi", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryApi;", "getPhoneChangeApi", "Lru/yoomoney/sdk/auth/api/account/phoneChange/PhoneChangeApi;", "getSessionTicketApi", "Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketApi;", "getSignInApi", "Lru/yoomoney/sdk/auth/api/signIn/SignInApi;", "getSocialAccountApi", "Lru/yoomoney/sdk/auth/api/account/socialAccount/SocialAccountApi;", "getWebAuthorizationApi", "Lru/yoomoney/sdk/auth/api/webAuthorization/WebAuthorizationApi;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ApiClient {
    private final Retrofit retrofit;

    public ApiClient(@NotNull OkHttpClient httpClient, @Nullable String str, @NotNull Gson gson) {
        Intrinsics.m151744j(httpClient, "httpClient");
        Intrinsics.m151744j(gson, "gson");
        this.retrofit = new Retrofit.Builder().m165536c((str == null ? ApiClientKt.BASE_HOST : str) + "/api/yooid/v1/").m165535b(GsonConverterFactory.m165571b(gson)).m165535b(new EnumRetrofitConverterFactory()).m165540g(httpClient).m165538e();
    }

    @NotNull
    public final AccountApi getAccountApi() {
        Object objM165526b = this.retrofit.m165526b(AccountApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(AccountApi::class.java)");
        return (AccountApi) objM165526b;
    }

    @NotNull
    public final AuxAuthorizationApi getAuxAuthorizationApi() {
        Object objM165526b = this.retrofit.m165526b(AuxAuthorizationApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(AuxAuthorizationApi::class.java)");
        return (AuxAuthorizationApi) objM165526b;
    }

    @NotNull
    public final CoreApi getCoreApi() {
        Object objM165526b = this.retrofit.m165526b(CoreApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(CoreApi::class.java)");
        return (CoreApi) objM165526b;
    }

    @NotNull
    public final CryptogramAuthApi getCryptogramAuthApi() {
        Object objM165526b = this.retrofit.m165526b(CryptogramAuthApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(CryptogramAuthApi::class.java)");
        return (CryptogramAuthApi) objM165526b;
    }

    @NotNull
    public final EmailChangeApi getEmailChangeApi() {
        Object objM165526b = this.retrofit.m165526b(EmailChangeApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(EmailChangeApi::class.java)");
        return (EmailChangeApi) objM165526b;
    }

    @NotNull
    public final EnrollmentApi getEnrollmentApi() {
        Object objM165526b = this.retrofit.m165526b(EnrollmentApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(EnrollmentApi::class.java)");
        return (EnrollmentApi) objM165526b;
    }

    @NotNull
    public final LoginApi getLoginApi() {
        Object objM165526b = this.retrofit.m165526b(LoginApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(LoginApi::class.java)");
        return (LoginApi) objM165526b;
    }

    @NotNull
    public final MigrationApi getMigrationApi() {
        Object objM165526b = this.retrofit.m165526b(MigrationApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(MigrationApi::class.java)");
        return (MigrationApi) objM165526b;
    }

    @NotNull
    public final PasswordChangeApi getPasswordChangeApi() {
        Object objM165526b = this.retrofit.m165526b(PasswordChangeApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(PasswordChangeApi::class.java)");
        return (PasswordChangeApi) objM165526b;
    }

    @NotNull
    public final PasswordRecoveryApi getPasswordRecoveryApi() {
        Object objM165526b = this.retrofit.m165526b(PasswordRecoveryApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(PasswordRecoveryApi::class.java)");
        return (PasswordRecoveryApi) objM165526b;
    }

    @NotNull
    public final PhoneChangeApi getPhoneChangeApi() {
        Object objM165526b = this.retrofit.m165526b(PhoneChangeApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(PhoneChangeApi::class.java)");
        return (PhoneChangeApi) objM165526b;
    }

    @NotNull
    public final SessionTicketApi getSessionTicketApi() {
        Object objM165526b = this.retrofit.m165526b(SessionTicketApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(SessionTicketApi::class.java)");
        return (SessionTicketApi) objM165526b;
    }

    @NotNull
    public final SignInApi getSignInApi() {
        Object objM165526b = this.retrofit.m165526b(SignInApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(SignInApi::class.java)");
        return (SignInApi) objM165526b;
    }

    @NotNull
    public final SocialAccountApi getSocialAccountApi() {
        Object objM165526b = this.retrofit.m165526b(SocialAccountApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(SocialAccountApi::class.java)");
        return (SocialAccountApi) objM165526b;
    }

    @NotNull
    public final WebAuthorizationApi getWebAuthorizationApi() {
        Object objM165526b = this.retrofit.m165526b(WebAuthorizationApi.class);
        Intrinsics.m151743i(objM165526b, "retrofit.create(WebAuthorizationApi::class.java)");
        return (WebAuthorizationApi) objM165526b;
    }
}
