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

/* JADX INFO: loaded from: classes11.dex */
public abstract class Hilt_ContextMenuActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f105407f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f105408g;

    /* JADX INFO: renamed from: h */
    private final Object f105409h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f105410i = false;

    Hilt_ContextMenuActivity() {
        m99918o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m99918o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.Hilt_ContextMenuActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_ContextMenuActivity.this.m99923s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m99919r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m99921p0().m143744b();
            this.f105407f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f105407f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m99921p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m99919r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f105407f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m99921p0() {
        if (this.f105408g == null) {
            synchronized (this.f105409h) {
                try {
                    if (this.f105408g == null) {
                        this.f105408g = m99922q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f105408g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m99922q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m99923s0() {
        if (this.f105410i) {
            return;
        }
        this.f105410i = true;
        ((ContextMenuActivity_GeneratedInjector) mo99920C()).mo99396b((ContextMenuActivity) UnsafeCasts.m143789a(this));
    }
}
