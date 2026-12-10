package ru.yoomoney.sdk.auth;

import android.content.Context;
import android.content.Intent;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.ApiClientKt;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.account.AccountRepositoryProvider;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepository;
import ru.yoomoney.sdk.auth.api.auxAuthorization.AuxAuthorizationRepositoryProvider;
import ru.yoomoney.sdk.auth.api.core.CoreApiRepository;
import ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryProvider;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepository;
import ru.yoomoney.sdk.auth.api.cryptogramAuth.CryptogramAuthRepositoryProvider;
import ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepository;
import ru.yoomoney.sdk.auth.api.sessionTicket.SessionTicketRepositoryProvider;
import ru.yoomoney.sdk.auth.api.webAuthorization.WebAuthorizationRepository;
import ru.yoomoney.sdk.auth.api.webAuthorization.WebAuthorizationRepositoryProvider;
import ru.yoomoney.sdk.auth.auxToken.AuxTokenIssueActivity;
import ru.yoomoney.sdk.auth.events.BusinessLogicEventSubscriber;
import ru.yoomoney.sdk.auth.events.BusinessLogicEventSubscriberImpl;
import ru.yoomoney.sdk.auth.logout.LogoutWorker;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthActivity;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.auth.transferData.TransferDataRepository;
import ru.yoomoney.sdk.auth.transferData.TransferDataRepositoryImpl;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&JZ\u0010'\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010(\u001a\u00020\u00042\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040*2\u0006\u0010+\u001a\u00020\u00042\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0017J*\u00105\u001a\u0002032\u0006\u0010#\u001a\u00020$2\u0006\u0010(\u001a\u00020\u00042\b\b\u0002\u0010.\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u000200J0\u00106\u001a\b\u0012\u0004\u0012\u000203072\u0006\u0010#\u001a\u00020$2\u0006\u0010(\u001a\u00020\u00042\b\b\u0002\u0010.\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u000200J\"\u00108\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\n\b\u0002\u00109\u001a\u0004\u0018\u00010:J0\u0010;\u001a\u00020<2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J0\u0010>\u001a\u00020?2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J0\u0010@\u001a\u00020A2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J8\u0010B\u001a\u00020C2\u0006\u0010#\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00042\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J8\u0010D\u001a\u00020E2\u0006\u0010#\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00042\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J8\u0010F\u001a\u00020G2\u0006\u0010#\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00042\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J0\u0010H\u001a\u00020I2\u0006\u0010#\u001a\u00020$2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004J\u001e\u0010J\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010K\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006L"}, m150671d2 = {"Lru/yoomoney/sdk/auth/YooMoneyAuth;", "", "()V", "KEY_ACCESS_TOKEN", "", "KEY_AUX_TOKEN", "KEY_CRYPTOGRAM", "KEY_FAILURE", "KEY_IDENTIFICATION_ACCESSIBLE", "KEY_MARKETING_NEWS_LETTER_BY_EMAIL_ACCEPTED", "KEY_MARKETING_NEWS_LETTER_BY_PHONE_ACCEPTED", "KEY_OAUTH_RESULT", "KEY_TMX_SESSION_ID", "KEY_USER_ACCOUNT", "KEY_USER_HAS_MIGRATED", "REQUEST_MONEY_AUTHORIZATION", "", "REQUEST_MSDK_AUTHORIZATION", "REQUEST_PROFILE_CHANGE", "REQUEST_QR_AUTHORIZATION", "RESPONSE_CODE_PASSWORD_CHANGE", "RESPONSE_CODE_RETRY_SCAN", "<set-?>", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "analyticsLogger", "getAnalyticsLogger$auth_release", "()Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "businessLogicEventSubscriber", "Lru/yoomoney/sdk/auth/events/BusinessLogicEventSubscriber;", "getBusinessLogicEventSubscriber", "()Lru/yoomoney/sdk/auth/events/BusinessLogicEventSubscriber;", "businessLogicEventSubscriber$delegate", "Lkotlin/Lazy;", "auth", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lru/yoomoney/sdk/auth/Config;", YooMoneyAuth.KEY_AUX_TOKEN, "token", "scopes", "", "authCenterClientId", "themeScheme", "Lru/yoomoney/sdk/auth/ThemeScheme;", "baseUrl", "isDebugMode", "", QrAuthDeclineWorkerKt.KEY_APPLICATION_USER_AGENT, "initAnalyticsLogger", "", "eventListener", "logout", "logoutAllDevices", "Lru/yoomoney/sdk/auth/api/Result;", Scopes.PROFILE, "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "provideAccountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "apiHost", "provideAuxAuthorizationRepository", "Lru/yoomoney/sdk/auth/api/auxAuthorization/AuxAuthorizationRepository;", "provideCoreApiRepository", "Lru/yoomoney/sdk/auth/api/core/CoreApiRepository;", "provideCryptogramAuthRepository", "Lru/yoomoney/sdk/auth/api/cryptogramAuth/CryptogramAuthRepository;", "provideSessionTicketRepository", "Lru/yoomoney/sdk/auth/api/sessionTicket/SessionTicketRepository;", "provideTransferDataRepository", "Lru/yoomoney/sdk/auth/transferData/TransferDataRepository;", "provideWebAuthorizationRepository", "Lru/yoomoney/sdk/auth/api/webAuthorization/WebAuthorizationRepository;", "qrAuth", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YooMoneyAuth {

    @NotNull
    public static final String KEY_ACCESS_TOKEN = "accessToken";

    @NotNull
    public static final String KEY_AUX_TOKEN = "auxToken";

    @NotNull
    public static final String KEY_CRYPTOGRAM = "cryptogram";

    @NotNull
    public static final String KEY_FAILURE = "failure";

    @NotNull
    public static final String KEY_IDENTIFICATION_ACCESSIBLE = "identificationAccessible";

    @NotNull
    public static final String KEY_MARKETING_NEWS_LETTER_BY_EMAIL_ACCEPTED = "marketingNewsletterByEmailAccepted";

    @NotNull
    public static final String KEY_MARKETING_NEWS_LETTER_BY_PHONE_ACCEPTED = "marketingNewsletterByPhoneAccepted";

    @NotNull
    public static final String KEY_OAUTH_RESULT = "oauthResult";

    @NotNull
    public static final String KEY_TMX_SESSION_ID = "tmxSessionId";

    @NotNull
    public static final String KEY_USER_ACCOUNT = "userAccount";

    @NotNull
    public static final String KEY_USER_HAS_MIGRATED = "userHasMigrated";
    public static final int REQUEST_MONEY_AUTHORIZATION = 1;
    public static final int REQUEST_MSDK_AUTHORIZATION = 4;
    public static final int REQUEST_PROFILE_CHANGE = 2;
    public static final int REQUEST_QR_AUTHORIZATION = 3;
    public static final int RESPONSE_CODE_PASSWORD_CHANGE = 100;
    public static final int RESPONSE_CODE_RETRY_SCAN = 200;

    @Nullable
    private static AnalyticsLogger analyticsLogger;

    @NotNull
    public static final YooMoneyAuth INSTANCE = new YooMoneyAuth();

    /* JADX INFO: renamed from: businessLogicEventSubscriber$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy businessLogicEventSubscriber = LazyKt.m150666b(C26107a.f188159a);

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.YooMoneyAuth$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C26107a extends Lambda implements Function0<BusinessLogicEventSubscriberImpl> {

        /* JADX INFO: renamed from: a */
        public static final C26107a f188159a = new C26107a();

        public C26107a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new BusinessLogicEventSubscriberImpl();
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.YooMoneyAuth$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26108b extends Lambda implements Function1<Unit, Result<? extends Unit>> {

        /* JADX INFO: renamed from: a */
        public static final C26108b f188160a = new C26108b();

        public C26108b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit result = (Unit) obj;
            Intrinsics.m151744j(result, "result");
            return new Result.Success(result);
        }
    }

    private YooMoneyAuth() {
    }

    public static /* synthetic */ void logout$default(YooMoneyAuth yooMoneyAuth, Context context, String str, String str2, boolean z2, int i3, Object obj) throws Throwable {
        if ((i3 & 4) != 0) {
            str2 = ApiClientKt.BASE_HOST;
        }
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        yooMoneyAuth.logout(context, str, str2, z2);
    }

    public static /* synthetic */ Result logoutAllDevices$default(YooMoneyAuth yooMoneyAuth, Context context, String str, String str2, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str2 = ApiClientKt.BASE_HOST;
        }
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        return yooMoneyAuth.logoutAllDevices(context, str, str2, z2);
    }

    public static /* synthetic */ Intent profile$default(YooMoneyAuth yooMoneyAuth, Context context, Config config, UserAccount userAccount, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            userAccount = null;
        }
        return yooMoneyAuth.profile(context, config, userAccount);
    }

    public static /* synthetic */ AccountRepository provideAccountRepository$default(YooMoneyAuth yooMoneyAuth, Context context, String str, boolean z2, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return yooMoneyAuth.provideAccountRepository(context, str, z2, str2);
    }

    public static /* synthetic */ AuxAuthorizationRepository provideAuxAuthorizationRepository$default(YooMoneyAuth yooMoneyAuth, Context context, String str, boolean z2, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return yooMoneyAuth.provideAuxAuthorizationRepository(context, str, z2, str2);
    }

    public static /* synthetic */ CoreApiRepository provideCoreApiRepository$default(YooMoneyAuth yooMoneyAuth, Context context, String str, boolean z2, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return yooMoneyAuth.provideCoreApiRepository(context, str, z2, str2);
    }

    public static /* synthetic */ WebAuthorizationRepository provideWebAuthorizationRepository$default(YooMoneyAuth yooMoneyAuth, Context context, String str, boolean z2, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        return yooMoneyAuth.provideWebAuthorizationRepository(context, str, z2, str2);
    }

    @NotNull
    public final Intent auth(@NotNull Context context, @NotNull Config config) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(config, "config");
        return AuthEntryActivity.INSTANCE.createIntent(context, config);
    }

    @NotNull
    public final Intent auxToken(@NotNull Context context, @NotNull String token, @NotNull List<String> scopes, @NotNull String authCenterClientId, @Nullable ThemeScheme themeScheme, @Nullable String baseUrl, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(scopes, "scopes");
        Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
        return AuxTokenIssueActivity.INSTANCE.create(context, token, scopes, authCenterClientId, themeScheme, baseUrl, isDebugMode, applicationUserAgent);
    }

    @Nullable
    public final AnalyticsLogger getAnalyticsLogger$auth_release() {
        return analyticsLogger;
    }

    @NotNull
    public final BusinessLogicEventSubscriber getBusinessLogicEventSubscriber() {
        return (BusinessLogicEventSubscriber) businessLogicEventSubscriber.getValue();
    }

    public final void initAnalyticsLogger(@NotNull AnalyticsLogger eventListener) {
        Intrinsics.m151744j(eventListener, "eventListener");
        analyticsLogger = eventListener;
    }

    public final void logout(@NotNull Context context, @NotNull String token, @NotNull String baseUrl, boolean isDebugMode) throws Throwable {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(baseUrl, "baseUrl");
        int i3 = 0;
        Pair[] pairArr = {TuplesKt.m150704a("logoutToken", token), TuplesKt.m150704a("logoutBaseURL", baseUrl), TuplesKt.m150704a("isDebugMode", Boolean.valueOf(isDebugMode))};
        Data.Builder builder = new Data.Builder();
        while (i3 < 3) {
            Pair pair = pairArr[i3];
            i3++;
            builder.m41881b((String) pair.m150681e(), pair.m150682f());
        }
        Data dataM41880a = builder.m41880a();
        Intrinsics.m151743i(dataM41880a, "dataBuilder.build()");
        WorkRequest workRequestM41957b = ((OneTimeWorkRequest.Builder) new OneTimeWorkRequest.Builder(LogoutWorker.class).m41964k(dataM41880a)).m41957b();
        Intrinsics.m151743i(workRequestM41957b, "OneTimeWorkRequestBuilde…ata)\n            .build()");
        WorkManager.m41938f(context).m41943d((OneTimeWorkRequest) workRequestM41957b);
    }

    @NotNull
    public final Result<Unit> logoutAllDevices(@NotNull Context context, @NotNull String token, @NotNull String baseUrl, boolean isDebugMode) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(baseUrl, "baseUrl");
        return provideAccountRepository$default(this, context, baseUrl, isDebugMode, null, 8, null).revokeAll(token).ifSuccessful(C26108b.f188160a);
    }

    @NotNull
    public final Intent profile(@NotNull Context context, @NotNull Config config, @Nullable UserAccount account) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(config, "config");
        return AccountActivity.INSTANCE.createIntent(context, config, account);
    }

    @NotNull
    public final AccountRepository provideAccountRepository(@NotNull Context context, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        return AccountRepositoryProvider.INSTANCE.create(context, apiHost, isDebugMode, applicationUserAgent);
    }

    @NotNull
    public final AuxAuthorizationRepository provideAuxAuthorizationRepository(@NotNull Context context, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        return AuxAuthorizationRepositoryProvider.INSTANCE.create(context, apiHost, isDebugMode, applicationUserAgent);
    }

    @NotNull
    public final CoreApiRepository provideCoreApiRepository(@NotNull Context context, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        return CoreApiRepositoryProvider.INSTANCE.create(context, apiHost, isDebugMode, applicationUserAgent);
    }

    @NotNull
    public final CryptogramAuthRepository provideCryptogramAuthRepository(@NotNull Context context, @NotNull String authCenterClientId, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
        return CryptogramAuthRepositoryProvider.INSTANCE.create(context, new ClientAppParams(authCenterClientId, null, 2, null), apiHost, isDebugMode, applicationUserAgent);
    }

    @NotNull
    public final SessionTicketRepository provideSessionTicketRepository(@NotNull Context context, @NotNull String authCenterClientId, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
        return SessionTicketRepositoryProvider.INSTANCE.create(context, new ClientAppParams(authCenterClientId, null, 2, null), apiHost, isDebugMode, applicationUserAgent);
    }

    @NotNull
    public final TransferDataRepository provideTransferDataRepository(@NotNull Context context, @NotNull String authCenterClientId, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
        return new TransferDataRepositoryImpl(provideSessionTicketRepository(context, authCenterClientId, apiHost, isDebugMode, applicationUserAgent));
    }

    @NotNull
    public final WebAuthorizationRepository provideWebAuthorizationRepository(@NotNull Context context, @Nullable String apiHost, boolean isDebugMode, @Nullable String applicationUserAgent) {
        Intrinsics.m151744j(context, "context");
        return WebAuthorizationRepositoryProvider.INSTANCE.create(context, apiHost, isDebugMode, applicationUserAgent);
    }

    @NotNull
    public final Intent qrAuth(@NotNull Context context, @NotNull Config config, @NotNull String processId) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(processId, "processId");
        return QrAuthActivity.INSTANCE.createIntent(context, config, processId);
    }
}
