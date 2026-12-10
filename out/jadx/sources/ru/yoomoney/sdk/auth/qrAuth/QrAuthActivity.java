package ru.yoomoney.sdk.auth.qrAuth;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.p507navigation.Activity;
import androidx.p507navigation.NavController;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ThemeScheme;
import ru.yoomoney.sdk.auth.api.ApiClient;
import ru.yoomoney.sdk.auth.api.ApiClientKt;
import ru.yoomoney.sdk.auth.api.ApiClientUtilsKt;
import ru.yoomoney.sdk.auth.p464ui.ColorScheme;
import ru.yoomoney.sdk.auth.qrAuth.p459di.DaggerQrAuthActivityComponent;
import ru.yoomoney.sdk.auth.qrAuth.p459di.QrAuthActivityComponent;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/QrAuthActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "config", "Lru/yoomoney/sdk/auth/Config;", "getConfig", "()Lru/yoomoney/sdk/auth/Config;", "config$delegate", "Lkotlin/Lazy;", "initDaggerComponents", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class QrAuthActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_CONFIG = "ru.yoomoney.sdk.auth.qrAuth.CONFIG";

    @NotNull
    private static final String KEY_PROCESS_ID = "ru.yoomoney.sdk.auth.qrAuth.PROCESS_ID";

    /* JADX INFO: renamed from: config$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy config = LazyKt.m150666b(new C26750a());

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/qrAuth/QrAuthActivity$Companion;", "", "()V", "KEY_CONFIG", "", "KEY_PROCESS_ID", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "config", "Lru/yoomoney/sdk/auth/Config;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull Config config, @NotNull String processId) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(config, "config");
            Intrinsics.m151744j(processId, "processId");
            Intent intent = new Intent(context, (Class<?>) QrAuthActivity.class);
            intent.putExtra(QrAuthActivity.KEY_CONFIG, config);
            intent.putExtra(QrAuthActivity.KEY_PROCESS_ID, processId);
            return intent;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.qrAuth.QrAuthActivity$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C26750a extends Lambda implements Function0<Config> {
        public C26750a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Parcelable parcelableExtra = QrAuthActivity.this.getIntent().getParcelableExtra(QrAuthActivity.KEY_CONFIG);
            if (parcelableExtra != null) {
                return (Config) parcelableExtra;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    private final Config getConfig() {
        return (Config) this.config.getValue();
    }

    private final void initDaggerComponents() {
        String apiHost = getConfig().getApiHost();
        if (apiHost == null) {
            apiHost = ApiClientKt.BASE_HOST;
        }
        ApiClient apiClientCreateApiClient = ApiClientUtilsKt.createApiClient(this, apiHost, getConfig().isDebugMode(), getConfig().getApplicationUserAgent());
        QrAuthActivityComponent.Builder builderContext = DaggerQrAuthActivityComponent.builder().context(this);
        String accessToken = getConfig().getAccessToken();
        if (accessToken == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        getSupportFragmentManager().m30959G1(builderContext.accountToken(accessToken).signInApi(apiClientCreateApiClient.getSignInApi()).build().factory());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Integer themeRes;
        initDaggerComponents();
        ThemeScheme themeScheme = getConfig().getThemeScheme();
        setTheme((themeScheme == null || (themeRes = themeScheme.getThemeRes()) == null) ? C26106R.style.Theme_Yoo : themeRes.intValue());
        super.onCreate(savedInstanceState);
        ColorScheme colorScheme = ColorScheme.INSTANCE;
        ThemeScheme themeScheme2 = getConfig().getThemeScheme();
        colorScheme.setAccentColor(themeScheme2 != null ? themeScheme2.getAccentColor() : null);
        setContentView(C26106R.layout.activity_qr_auth);
        NavController navControllerM38500a = Activity.m38500a(this, C26106R.id.nav_host_fragment);
        Bundle bundle = new Bundle();
        bundle.putString(QrAuthDeclineWorkerKt.KEY_PROCESS_ID, getIntent().getStringExtra(KEY_PROCESS_ID));
        bundle.putParcelable("config", getConfig());
        navControllerM38500a.m38641q0(C26106R.navigation.qr_auth_nav_graph, bundle);
    }
}
