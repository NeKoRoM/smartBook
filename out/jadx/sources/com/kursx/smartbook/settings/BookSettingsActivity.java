package com.kursx.smartbook.settings;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p507navigation.Activity;
import androidx.p507navigation.NavController;
import com.kursx.smartbook.auth.usecase.ConfirmEmailUseCase;
import com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.Lazy;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/settings/BookSettingsActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "Landroid/net/Uri;", "uri", "Lkotlinx/coroutines/Job;", "t0", "(Landroid/net/Uri;)Lkotlinx/coroutines/Job;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/kursx/smartbook/shared/routing/Router;", "j", "Lcom/kursx/smartbook/shared/routing/Router;", "getRouter", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/auth/usecase/ConfirmEmailUseCase;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/auth/usecase/ConfirmEmailUseCase;", "u0", "()Lcom/kursx/smartbook/auth/usecase/ConfirmEmailUseCase;", "setConfirmEmailUseCase", "(Lcom/kursx/smartbook/auth/usecase/ConfirmEmailUseCase;)V", "confirmEmailUseCase", "Ldagger/Lazy;", "Lcom/kursx/smartbook/shared/InjectingSavedStateViewModelFactory;", "l", "Ldagger/Lazy;", "v0", "()Ldagger/Lazy;", "setDefaultViewModelFactory", "(Ldagger/Lazy;)V", "defaultViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class BookSettingsActivity extends Hilt_BookSettingsActivity {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ConfirmEmailUseCase confirmEmailUseCase;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Lazy defaultViewModelFactory;

    /* JADX INFO: renamed from: t0 */
    private final Job m106607t0(Uri uri) {
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new BookSettingsActivity$confirmEmail$1(uri, this, null), 3, null);
    }

    @Override // com.kursx.smartbook.settings.Hilt_BookSettingsActivity, androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return ((InjectingSavedStateViewModelFactory) m106609v0().get()).m108307c(this, getIntent().getExtras());
    }

    @Override // com.kursx.smartbook.settings.Hilt_BookSettingsActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.kursx.smartbook.shared.R.layout.f117444c);
        onNewIntent(getIntent());
        SoftKeysPanel.f117961a.m108477m(this, ActivityExtensionsKt.m108698e(this, com.kursx.smartbook.shared.R.id.f117434r));
        NavController navControllerM38500a = Activity.m38500a(this, com.kursx.smartbook.shared.R.id.f117429m);
        navControllerM38500a.m38640p0(R.navigation.f115449a);
        Intent intent = getIntent();
        if (KotlinExtensionsKt.m108754i(intent != null ? Boolean.valueOf(intent.hasExtra("FILE_NAME")) : null)) {
            navControllerM38500a.m38628R(R.id.f115380o, getIntent().getExtras());
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Uri data;
        super.onNewIntent(intent);
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        m106607t0(data);
    }

    /* JADX INFO: renamed from: u0 */
    public final ConfirmEmailUseCase m106608u0() {
        ConfirmEmailUseCase confirmEmailUseCase = this.confirmEmailUseCase;
        if (confirmEmailUseCase != null) {
            return confirmEmailUseCase;
        }
        Intrinsics.m151734B("confirmEmailUseCase");
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public final Lazy m106609v0() {
        Lazy lazy = this.defaultViewModelFactory;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("defaultViewModelFactory");
        return null;
    }
}
