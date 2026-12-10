package com.kursx.smartbook.parallator;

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
public abstract class Hilt_ParallatorActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f112287f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f112288g;

    /* JADX INFO: renamed from: h */
    private final Object f112289h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f112290i = false;

    Hilt_ParallatorActivity() {
        m104755o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m104755o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.parallator.Hilt_ParallatorActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_ParallatorActivity.this.m104759s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m104756r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m104757p0().m143744b();
            this.f112287f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f112287f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m104757p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m104756r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f112287f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m104757p0() {
        if (this.f112288g == null) {
            synchronized (this.f112289h) {
                try {
                    if (this.f112288g == null) {
                        this.f112288g = m104758q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f112288g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m104758q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m104759s0() {
        if (this.f112290i) {
            return;
        }
        this.f112290i = true;
        ((ParallatorActivity_GeneratedInjector) mo99920C()).mo99524h((ParallatorActivity) UnsafeCasts.m143789a(this));
    }
}
