package com.kursx.smartbook.settings.translators;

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
public abstract class Hilt_TranslatorsActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f116627f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f116628g;

    /* JADX INFO: renamed from: h */
    private final Object f116629h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f116630i = false;

    Hilt_TranslatorsActivity() {
        m107736o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m107736o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.settings.translators.Hilt_TranslatorsActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_TranslatorsActivity.this.m107740s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m107737r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m107738p0().m143744b();
            this.f116627f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f116627f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107738p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m107737r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f116627f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m107738p0() {
        if (this.f116628g == null) {
            synchronized (this.f116629h) {
                try {
                    if (this.f116628g == null) {
                        this.f116628g = m107739q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116628g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m107739q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m107740s0() {
        if (this.f116630i) {
            return;
        }
        this.f116630i = true;
        ((TranslatorsActivity_GeneratedInjector) mo99920C()).mo99522f((TranslatorsActivity) UnsafeCasts.m143789a(this));
    }
}
