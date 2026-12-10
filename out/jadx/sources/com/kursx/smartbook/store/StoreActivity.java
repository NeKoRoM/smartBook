package com.kursx.smartbook.store;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.ViewModelProvider;
import com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory;
import dagger.Lazy;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Ldagger/Lazy;", "Lcom/kursx/smartbook/shared/InjectingSavedStateViewModelFactory;", "j", "Ldagger/Lazy;", "t0", "()Ldagger/Lazy;", "setDefaultViewModelFactory", "(Ldagger/Lazy;)V", "defaultViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class StoreActivity extends Hilt_StoreActivity {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Lazy defaultViewModelFactory;

    @Override // com.kursx.smartbook.store.Hilt_StoreActivity, androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return ((InjectingSavedStateViewModelFactory) m109382t0().get()).m108307c(this, getIntent().getExtras());
    }

    @Override // com.kursx.smartbook.store.Hilt_StoreActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.kursx.smartbook.shared.R.layout.f117449h);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        int i3 = com.kursx.smartbook.shared.R.id.f117429m;
        StoreFragment storeFragment = new StoreFragment();
        storeFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.f175455a;
        fragmentTransactionM31024q.m31132b(i3, storeFragment);
        fragmentTransactionM31024q.mo30758j();
    }

    /* JADX INFO: renamed from: t0 */
    public final Lazy m109382t0() {
        Lazy lazy = this.defaultViewModelFactory;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("defaultViewModelFactory");
        return null;
    }
}
