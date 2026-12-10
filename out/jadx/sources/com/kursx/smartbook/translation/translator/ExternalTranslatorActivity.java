package com.kursx.smartbook.translation.translator;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.ViewModelProvider;
import com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.IntentExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.translation.R;
import dagger.Lazy;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/translation/translator/ExternalTranslatorActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Ldagger/Lazy;", "Lcom/kursx/smartbook/shared/InjectingSavedStateViewModelFactory;", "j", "Ldagger/Lazy;", "t0", "()Ldagger/Lazy;", "setDefaultViewModelFactory", "(Ldagger/Lazy;)V", "defaultViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ExternalTranslatorActivity extends Hilt_ExternalTranslatorActivity {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Lazy defaultViewModelFactory;

    @Override // com.kursx.smartbook.translation.translator.Hilt_ExternalTranslatorActivity, androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return ((InjectingSavedStateViewModelFactory) m110664t0().get()).m108307c(this, getIntent().getExtras());
    }

    @Override // com.kursx.smartbook.translation.translator.Hilt_ExternalTranslatorActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f119844a);
        ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(this, R.id.f119813l0));
        ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(this, R.id.f119802g));
        Intent intent = getIntent();
        Intrinsics.m151743i(intent, "getIntent(...)");
        onNewIntent(intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        super.onNewIntent(intent);
        String strM108745a = IntentExtensionsKt.m108745a(intent);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.m31132b(R.id.f119818o, TranslatorFragment.INSTANCE.m110757a(intent.getStringExtra("LANG_EXTRA"), strM108745a, intent.getStringExtra("BOOK_EXTRA"), intent.getStringExtra("CHAPTER_EXTRA"), intent.getStringExtra("CONTEXT_EXTRA")));
        fragmentTransactionM31024q.mo30758j();
    }

    /* JADX INFO: renamed from: t0 */
    public final Lazy m110664t0() {
        Lazy lazy = this.defaultViewModelFactory;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("defaultViewModelFactory");
        return null;
    }
}
