package ru.yoomoney.sdk.auth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.p507navigation.Activity;
import androidx.p507navigation.NavController;
import com.jakewharton.threetenabp.AndroidThreeTen;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.core.CoreApiRepositoryImpl;
import ru.yoomoney.sdk.auth.api.p437di.auth.AuthEntryActivityComponent;
import ru.yoomoney.sdk.auth.api.p437di.auth.DaggerAuthEntryActivityComponent;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepositoryImpl;
import ru.yoomoney.sdk.auth.date.DateTimeChangedBroadcastReceiver;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.yooprofiler.YooProfilerHelper;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B\u0005¢\u0006\u0002\u0010\u0002J'\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\b\u0010\u001e\u001a\u00020\u0016H\u0002J\b\u0010\u001f\u001a\u00020\u0016H\u0002J\u0012\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020\u0016H\u0014J\n\u0010$\u001a\u0004\u0018\u00010%H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, m150671d2 = {"Lru/yoomoney/sdk/auth/AuthEntryActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", AuthEntryActivity.KEY_CONFIG, "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "dateTimeChangedBroadcastReceiver", "Lru/yoomoney/sdk/auth/date/DateTimeChangedBroadcastReceiver;", "getDateTimeChangedBroadcastReceiver", "()Lru/yoomoney/sdk/auth/date/DateTimeChangedBroadcastReceiver;", "dateTimeChangedBroadcastReceiver$delegate", "Lkotlin/Lazy;", "defaultRemoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "getDefaultRemoteConfig", "()Lru/yoomoney/sdk/auth/RemoteConfig;", "defaultRemoteConfig$delegate", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "finishWithResult", "", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", YooMoneyAuth.KEY_USER_HAS_MIGRATED, "", "finishWithResult$auth_release", "initDaggerComponents", "initDefaultFragmentData", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "prepareOathResult", "Lru/yoomoney/sdk/auth/OauthResult;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthEntryActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_CONFIG = "config";
    private ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: dateTimeChangedBroadcastReceiver$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dateTimeChangedBroadcastReceiver = LazyKt.m150666b(new C26103b());

    @NotNull
    private ResultData resultData = new ResultData(null, false, false, null, false, false, null, null, null, 511, null);

    /* JADX INFO: renamed from: defaultRemoteConfig$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy defaultRemoteConfig = LazyKt.m150666b(new C26104c());

    @NotNull
    private final Lazy<Config> config = LazyKt.m150666b(new C26102a());

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/AuthEntryActivity$Companion;", "", "()V", "KEY_CONFIG", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", AuthEntryActivity.KEY_CONFIG, "Lru/yoomoney/sdk/auth/Config;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull Config config) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(config, "config");
            Intent intentPutExtra = new Intent(context, (Class<?>) AuthEntryActivity.class).putExtra(AuthEntryActivity.KEY_CONFIG, config);
            Intrinsics.m151743i(intentPutExtra, "Intent(context, AuthEntr…Extra(KEY_CONFIG, config)");
            return intentPutExtra;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Config.ProcessType.values().length];
            iArr[Config.ProcessType.LOGIN_SBER.ordinal()] = 1;
            iArr[Config.ProcessType.LOGIN_VK.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AuthEntryActivity$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C26102a extends Lambda implements Function0<Config> {
        public C26102a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Parcelable parcelableExtra = AuthEntryActivity.this.getIntent().getParcelableExtra(AuthEntryActivity.KEY_CONFIG);
            if (parcelableExtra != null) {
                return (Config) parcelableExtra;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AuthEntryActivity$b */
    public static final class C26103b extends Lambda implements Function0<DateTimeChangedBroadcastReceiver> {
        public C26103b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ServerTimeRepository serverTimeRepository = AuthEntryActivity.this.serverTimeRepository;
            if (serverTimeRepository == null) {
                Intrinsics.m151734B("serverTimeRepository");
                serverTimeRepository = null;
            }
            return new DateTimeChangedBroadcastReceiver(serverTimeRepository);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AuthEntryActivity$c */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26104c extends Lambda implements Function0<RemoteConfig> {
        public C26104c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            String string = AuthEntryActivity.this.getString(C26106R.string.auth_remote_config_offer_no_email);
            Intrinsics.m151743i(string, "getString(R.string.auth_…te_config_offer_no_email)");
            String string2 = AuthEntryActivity.this.getString(C26106R.string.auth_remote_config_offer_has_email);
            Intrinsics.m151743i(string2, "getString(R.string.auth_…e_config_offer_has_email)");
            return new RemoteConfig(true, string, string2, true, null, null, AuthEntryActivity.this.getString(C26106R.string.auth_soft_migration_title), AuthEntryActivity.this.getString(C26106R.string.auth_soft_migration_subtitle), AuthEntryActivity.this.getString(C26106R.string.auth_soft_migration_action_subtitle), AuthEntryActivity.this.getString(C26106R.string.auth_hard_migration_title), AuthEntryActivity.this.getString(C26106R.string.auth_hard_migration_subtitle), AuthEntryActivity.this.getString(C26106R.string.auth_hard_migration_action_subtitle), null, null, null, null, null, null, null, 520240, null);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.AuthEntryActivity$d */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C26105d extends Lambda implements Function0<RemoteConfig> {
        public C26105d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RemoteConfig remoteConfig = ((Config) AuthEntryActivity.this.config.getValue()).getRemoteConfig();
            return remoteConfig == null ? AuthEntryActivity.this.getDefaultRemoteConfig() : remoteConfig;
        }
    }

    public static /* synthetic */ void finishWithResult$auth_release$default(AuthEntryActivity authEntryActivity, String str, UserAccount userAccount, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        authEntryActivity.finishWithResult$auth_release(str, userAccount, z2);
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
        AuthEntryActivityComponent.Builder builderClientIdContainer = DaggerAuthEntryActivityComponent.builder().context(this).config(this.config).resultData(this.resultData).remoteConfig(LazyKt.m150666b(new C26105d())).enrollmentApi(apiClientCreateApiClient.getEnrollmentApi()).loginApi(apiClientCreateApiClient.getLoginApi()).migrationApi(apiClientCreateApiClient.getMigrationApi()).accountApi(apiClientCreateApiClient.getAccountApi()).passwordRecoveryApi(apiClientCreateApiClient.getPasswordRecoveryApi()).clientIdContainer(new ClientAppParams(((Config) this.config.getValue()).getAuthCenterClientId(), ((Config) this.config.getValue()).getAuthCenterClientSecret()));
        YooProfilerHelper yooProfilerHelper = YooProfilerHelper.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.m151743i(applicationContext, "applicationContext");
        AuthEntryActivityComponent.Builder builderProfiler = builderClientIdContainer.profiler(yooProfilerHelper.create(applicationContext));
        ServerTimeRepository serverTimeRepository = this.serverTimeRepository;
        if (serverTimeRepository == null) {
            Intrinsics.m151734B("serverTimeRepository");
            serverTimeRepository = null;
        }
        getSupportFragmentManager().m30959G1(builderProfiler.serverTimeRepository(serverTimeRepository).analyticsLogger(YooMoneyAuth.INSTANCE.getAnalyticsLogger$auth_release()).isDebugMode(((Config) this.config.getValue()).isDebugMode()).build().factory());
    }

    private final void initDefaultFragmentData() {
        NavController navControllerM38500a = Activity.m38500a(this, C26106R.id.nav_host_fragment);
        Bundle bundle = new Bundle();
        bundle.putParcelable(KEY_CONFIG, (Parcelable) this.config.getValue());
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        ThemeScheme themeScheme = ((Config) this.config.getValue()).getThemeScheme();
        colorScheme.setAccentColor(themeScheme != null ? themeScheme.getAccentColor() : null);
        navControllerM38500a.m38641q0(C26106R.navigation.auth_nav_graph, bundle);
    }

    private final OauthResult prepareOathResult() {
        OauthServiceProvider oauthServiceProvider;
        int i3 = WhenMappings.$EnumSwitchMapping$0[((Config) this.config.getValue()).getProcessType().ordinal()];
        if (i3 != 1) {
            oauthServiceProvider = i3 != 2 ? null : OauthServiceProvider.VK;
        } else {
            oauthServiceProvider = OauthServiceProvider.SBER;
        }
        if (oauthServiceProvider == null || this.resultData.getOauthLinkStatus() == null) {
            return null;
        }
        OauthResult.OauthLinkStatus oauthLinkStatus = this.resultData.getOauthLinkStatus();
        if (oauthLinkStatus != null) {
            return new OauthResult(oauthServiceProvider, oauthLinkStatus);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void finishWithResult$auth_release(@NotNull String accessToken, @NotNull UserAccount account, boolean userHasMigrated) {
        Intrinsics.m151744j(accessToken, "accessToken");
        Intrinsics.m151744j(account, "account");
        setResult(-1, new Intent().putExtra(YooMoneyAuth.KEY_ACCESS_TOKEN, accessToken).putExtra(YooMoneyAuth.KEY_USER_ACCOUNT, account).putExtra(YooMoneyAuth.KEY_TMX_SESSION_ID, this.resultData.getTmxSessionId()).putExtra(YooMoneyAuth.KEY_MARKETING_NEWS_LETTER_BY_EMAIL_ACCEPTED, this.resultData.getMarketingNewsLetterByEmailAccepted()).putExtra(YooMoneyAuth.KEY_MARKETING_NEWS_LETTER_BY_PHONE_ACCEPTED, this.resultData.getMarketingNewsLetterByPhoneAccepted()).putExtra(YooMoneyAuth.KEY_USER_HAS_MIGRATED, userHasMigrated).putExtra(YooMoneyAuth.KEY_OAUTH_RESULT, prepareOathResult()).putExtra(YooMoneyAuth.KEY_IDENTIFICATION_ACCESSIBLE, this.resultData.getIdentificationAccessible()));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Integer themeRes;
        initDaggerComponents();
        ThemeScheme themeScheme = ((Config) this.config.getValue()).getThemeScheme();
        setTheme((themeScheme == null || (themeRes = themeScheme.getThemeRes()) == null) ? C26106R.style.Theme_Yoo : themeRes.intValue());
        super.onCreate(savedInstanceState);
        setContentView(C26106R.layout.activity_auth_entry);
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
