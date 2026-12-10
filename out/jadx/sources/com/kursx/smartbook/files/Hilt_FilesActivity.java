package com.kursx.smartbook.files;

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
public abstract class Hilt_FilesActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f109610f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f109611g;

    /* JADX INFO: renamed from: h */
    private final Object f109612h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f109613i = false;

    Hilt_FilesActivity() {
        m102969o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m102969o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.files.Hilt_FilesActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_FilesActivity.this.m102973s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m102970r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m102971p0().m143744b();
            this.f109610f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f109610f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102971p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m102970r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f109610f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m102971p0() {
        if (this.f109611g == null) {
            synchronized (this.f109612h) {
                try {
                    if (this.f109611g == null) {
                        this.f109611g = m102972q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f109611g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m102972q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m102973s0() {
        if (this.f109613i) {
            return;
        }
        this.f109613i = true;
        ((FilesActivity_GeneratedInjector) mo99920C()).mo99527k((FilesActivity) UnsafeCasts.m143789a(this));
    }
}
