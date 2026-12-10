package com.kursx.smartbook;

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

/* JADX INFO: loaded from: classes6.dex */
public abstract class Hilt_MainActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f105412f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f105413g;

    /* JADX INFO: renamed from: h */
    private final Object f105414h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f105415i = false;

    Hilt_MainActivity() {
        m99924o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m99924o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.Hilt_MainActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_MainActivity.this.m99928s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m99925r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m99926p0().m143744b();
            this.f105412f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f105412f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m99926p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m99925r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f105412f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m99926p0() {
        if (this.f105413g == null) {
            synchronized (this.f105414h) {
                try {
                    if (this.f105413g == null) {
                        this.f105413g = m99927q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f105413g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m99927q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m99928s0() {
        if (this.f105415i) {
            return;
        }
        this.f105415i = true;
        ((MainActivity_GeneratedInjector) mo99920C()).mo99534r((MainActivity) UnsafeCasts.m143789a(this));
    }
}
