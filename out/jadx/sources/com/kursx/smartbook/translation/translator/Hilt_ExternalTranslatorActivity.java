package com.kursx.smartbook.translation.translator;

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
public abstract class Hilt_ExternalTranslatorActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f120826f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f120827g;

    /* JADX INFO: renamed from: h */
    private final Object f120828h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f120829i = false;

    Hilt_ExternalTranslatorActivity() {
        m110666o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m110666o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.translation.translator.Hilt_ExternalTranslatorActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_ExternalTranslatorActivity.this.m110670s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m110667r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m110668p0().m143744b();
            this.f120826f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f120826f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m110668p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m110667r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f120826f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m110668p0() {
        if (this.f120827g == null) {
            synchronized (this.f120828h) {
                try {
                    if (this.f120827g == null) {
                        this.f120827g = m110669q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f120827g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m110669q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m110670s0() {
        if (this.f120829i) {
            return;
        }
        this.f120829i = true;
        ((ExternalTranslatorActivity_GeneratedInjector) mo99920C()).mo99531o((ExternalTranslatorActivity) UnsafeCasts.m143789a(this));
    }
}
