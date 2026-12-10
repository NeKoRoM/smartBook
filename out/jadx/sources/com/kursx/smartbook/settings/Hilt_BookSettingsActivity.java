package com.kursx.smartbook.settings;

import android.content.Context;
import android.os.Bundle;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.view.contextaware.OnContextAvailableListener;
import com.kursx.smartbook.shared.BaseActivity;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes11.dex */
public abstract class Hilt_BookSettingsActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f115210f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f115211g;

    /* JADX INFO: renamed from: h */
    private final Object f115212h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f115213i = false;

    Hilt_BookSettingsActivity() {
        m106615o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m106615o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.settings.Hilt_BookSettingsActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_BookSettingsActivity.this.m106619s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m106616r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m106617p0().m143744b();
            this.f115210f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f115210f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m106617p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m106616r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f115210f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m106617p0() {
        if (this.f115211g == null) {
            synchronized (this.f115212h) {
                try {
                    if (this.f115211g == null) {
                        this.f115211g = m106618q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f115211g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m106618q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m106619s0() {
        if (this.f115213i) {
            return;
        }
        this.f115213i = true;
        ((BookSettingsActivity_GeneratedInjector) mo99920C()).mo99530n((BookSettingsActivity) UnsafeCasts.m143789a(this));
    }
}
