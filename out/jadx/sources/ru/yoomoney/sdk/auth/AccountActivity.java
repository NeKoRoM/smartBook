package ru.yoomoney.sdk.auth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.os.BundleKt;
import androidx.p507navigation.Activity;
import androidx.p507navigation.NavController;
import com.jakewharton.threetenabp.AndroidThreeTen;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ApiClient;
import ru.yoomoney.sdk.auth.api.ApiClientUtilsKt;
import ru.yoomoney.sdk.auth.api.ClientAppParams;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl;
import ru.yoomoney.sdk.auth.api.p437di.account.AccountEntryActivityComponent;
import ru.yoomoney.sdk.auth.api.p437di.account.DaggerAccountEntryActivityComponent;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepositoryImpl;
import ru.yoomoney.sdk.auth.date.DateTimeChangedBroadcastReceiver;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.yooprofiler.YooProfilerHelper;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0016H\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/auth/AccountActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", AccountActivity.KEY_CONFIG, "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "dateTimeChangedBroadcastReceiver", "Lru/yoomoney/sdk/auth/date/DateTimeChangedBroadcastReceiver;", "getDateTimeChangedBroadcastReceiver", "()Lru/yoomoney/sdk/auth/date/DateTimeChangedBroadcastReceiver;", "dateTimeChangedBroadcastReceiver$delegate", "Lkotlin/Lazy;", "defaultRemoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "getDefaultRemoteConfig", "()Lru/yoomoney/sdk/auth/RemoteConfig;", "defaultRemoteConfig$delegate", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "initDaggerComponents", "", "initDefaultFragmentData", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AccountActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_ACCOUNT = "account";

    @NotNull
    private static final String KEY_CONFIG = "config";
    private ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: dateTimeChangedBroadcastReceiver$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dateTimeChangedBroadcastReceiver = LazyKt.m150666b(new C26099b());

    @NotNull
    private ResultData resultData = new ResultData(null, false, false, null, false, false, null, null, null, 511, null);

    /* JADX INFO: renamed from: defaultRemoteConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy defaultRemoteConfig = LazyKt.m150666b(new C26100c());

    @NotNull
    private final Lazy<Config> config = LazyKt.m150666b(new C26098a());

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m150671d2 = {"Lru/yoomoney/sdk/auth/AccountActivity$Companion;", "", "()V", "KEY_ACCOUNT", "", "KEY_CONFIG", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", AccountActivity.KEY_CONFIG, "Lru/yoomoney/sdk/auth/Config;", AccountActivity.KEY_ACCOUNT, "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, Config config, UserAccount userAccount, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                userAccount = null;
            }
            return companion.createIntent(context, config, userAccount);
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull Config config, @Nullable UserAccount account) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(config, "config");
            Intent intentPutExtra = new Intent(context, (Class<?>) AccountActivity.class).putExtra(AccountActivity.KEY_CONFIG, config).putExtra(AccountActivity.KEY_ACCOUNT, account);
            Intrinsics.m151743i(intentPutExtra, "Intent(context, AccountA…tra(KEY_ACCOUNT, account)");
            return intentPutExtra;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AccountActivity$a */
    public static final class C26098a extends Lambda implements Function0<Config> {
        public C26098a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Parcelable parcelableExtra = AccountActivity.this.getIntent().getParcelableExtra(AccountActivity.KEY_CONFIG);
            if (parcelableExtra != null) {
                return (Config) parcelableExtra;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AccountActivity$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C26099b extends Lambda implements Function0<DateTimeChangedBroadcastReceiver> {
        public C26099b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ServerTimeRepository serverTimeRepository = AccountActivity.this.serverTimeRepository;
            if (serverTimeRepository == null) {
                Intrinsics.m151734B("serverTimeRepository");
                serverTimeRepository = null;
            }
            return new DateTimeChangedBroadcastReceiver(serverTimeRepository);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AccountActivity$c */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26100c extends Lambda implements Function0<RemoteConfig> {
        public C26100c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String string = AccountActivity.this.getString(C26106R.string.auth_remote_config_offer_no_email);
            Intrinsics.m151743i(string, "getString(R.string.auth_…te_config_offer_no_email)");
            String string2 = AccountActivity.this.getString(C26106R.string.auth_remote_config_offer_has_email);
            Intrinsics.m151743i(string2, "getString(R.string.auth_…e_config_offer_has_email)");
            return new RemoteConfig(true, string, string2, true, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524272, null);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AccountActivity$d */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C26101d extends Lambda implements Function0<RemoteConfig> {
        public C26101d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RemoteConfig remoteConfig = ((Config) AccountActivity.this.config.getValue()).getRemoteConfig();
            return remoteConfig == null ? AccountActivity.this.getDefaultRemoteConfig() : remoteConfig;
        }
    }

    private final DateTimeChangedBroadcastReceiver getDateTimeChangedBroadcastReceiver() {
        return (DateTimeChangedBroadcastReceiver) this.dateTimeChangedBroadcastReceiver.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoteConfig getDefaultRemoteConfig() {
        return (RemoteConfig) this.defaultRemoteConfig.getValue();
    }

    private final void initDaggerComponents() {
        ApiClient apiClientCreateApiClient = ApiClientUtilsKt.createApiClient(this, ((Config) this.config.getValue()).getApiHost(), ((Config) this.config.getValue()).isDebugMode(), ((Config) this.config.getValue()).getApplicationUserAgent());
        this.serverTimeRepository = new ServerTimeRepositoryImpl(new CoreApiRepositoryImpl(apiClientCreateApiClient.getCoreApi()));
        AccountEntryActivityComponent.Builder builderResultData = DaggerAccountEntryActivityComponent.builder().context(this).config(this.config).remoteConfig(LazyKt.m150666b(new C26101d())).resultData(this.resultData);
        YooProfilerHelper yooProfilerHelper = YooProfilerHelper.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.m151743i(applicationContext, "applicationContext");
        AccountEntryActivityComponent.Builder builderProfiler = builderResultData.profiler(yooProfilerHelper.create(applicationContext));
        String accessToken = ((Config) this.config.getValue()).getAccessToken();
        Intrinsics.m151741g(accessToken);
        AccountEntryActivityComponent.Builder builderSocialAccountApi = builderProfiler.accountToken(accessToken).passwordRecoveryApi(apiClientCreateApiClient.getPasswordRecoveryApi()).clientIdContainer(new ClientAppParams(((Config) this.config.getValue()).getAuthCenterClientId(), ((Config) this.config.getValue()).getAuthCenterClientSecret())).isDebugMode(((Config) this.config.getValue()).isDebugMode()).enrollmentApi(apiClientCreateApiClient.getEnrollmentApi()).migrationApi(apiClientCreateApiClient.getMigrationApi()).loginApi(apiClientCreateApiClient.getLoginApi()).accountApi(apiClientCreateApiClient.getAccountApi()).emailChangeApi(apiClientCreateApiClient.getEmailChangeApi()).phoneChangeApi(apiClientCreateApiClient.getPhoneChangeApi()).passwordChangeApi(apiClientCreateApiClient.getPasswordChangeApi()).socialAccountApi(apiClientCreateApiClient.getSocialAccountApi());
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        if (serverTimeRepository == null) {
            Intrinsics.m151734B("serverTimeRepository");
            serverTimeRepository = null;
        }
        AccountEntryActivityComponent.Builder builderServerTimeRepository = builderSocialAccountApi.serverTimeRepository(serverTimeRepository);
        YooMoneyAuth yooMoneyAuth = YooMoneyAuth.INSTANCE;
        getSupportFragmentManager().m30959G1(builderServerTimeRepository.businessLogicEventSubscriber(yooMoneyAuth.getBusinessLogicEventSubscriber()).analyticsLogger(yooMoneyAuth.getAnalyticsLogger$auth_release()).build().factory());
    }

    private final void initDefaultFragmentData() {
        NavController navControllerM38500a = Activity.m38500a(this, C26106R.id.nav_host_fragment);
        Bundle bundleM27422b = BundleKt.m27422b(TuplesKt.m150704a(KEY_ACCOUNT, (UserAccount) getIntent().getParcelableExtra(KEY_ACCOUNT)));
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        ThemeScheme themeScheme = ((Config) this.config.getValue()).getThemeScheme();
        colorScheme.setAccentColor(themeScheme != null ? themeScheme.getAccentColor() : null);
        navControllerM38500a.m38641q0(C26106R.navigation.auth_account_nav_graph, bundleM27422b);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Integer themeRes;
        initDaggerComponents();
        ThemeScheme themeScheme = ((Config) this.config.getValue()).getThemeScheme();
        setTheme((themeScheme == null || (themeRes = themeScheme.getThemeRes()) == null) ? C26106R.style.Theme_Yoo : themeRes.intValue());
        super.onCreate(savedInstanceState);
        setContentView(C26106R.layout.activity_account_entry);
        AndroidThreeTen.m99273a(this);
        initDefaultFragmentData();
        registerReceiver(getDateTimeChangedBroadcastReceiver(), DateTimeChangedBroadcastReceiver.INSTANCE.createIntentFilter());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        unregisterReceiver(getDateTimeChangedBroadcastReceiver());
        super.onDestroy();
    }
}
