package com.kursx.smartbook.settings.reader;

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
public abstract class Hilt_InterfaceSettingsActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f116374f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f116375g;

    /* JADX INFO: renamed from: h */
    private final Object f116376h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f116377i = false;

    Hilt_InterfaceSettingsActivity() {
        m107453o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m107453o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.settings.reader.Hilt_InterfaceSettingsActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_InterfaceSettingsActivity.this.m107457s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m107454r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m107455p0().m143744b();
            this.f116374f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f116374f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107455p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m107454r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f116374f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m107455p0() {
        if (this.f116375g == null) {
            synchronized (this.f116376h) {
                try {
                    if (this.f116375g == null) {
                        this.f116375g = m107456q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116375g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m107456q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m107457s0() {
        if (this.f116377i) {
            return;
        }
        this.f116377i = true;
        ((InterfaceSettingsActivity_GeneratedInjector) mo99920C()).mo99529m((InterfaceSettingsActivity) UnsafeCasts.m143789a(this));
    }
}
