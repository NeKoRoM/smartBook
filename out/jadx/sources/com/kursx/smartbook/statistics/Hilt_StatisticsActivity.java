package com.kursx.smartbook.statistics;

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
public abstract class Hilt_StatisticsActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f118568f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f118569g;

    /* JADX INFO: renamed from: h */
    private final Object f118570h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f118571i = false;

    Hilt_StatisticsActivity() {
        m109110o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m109110o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.statistics.Hilt_StatisticsActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_StatisticsActivity.this.m109114s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m109111r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m109112p0().m143744b();
            this.f118568f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f118568f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m109112p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m109111r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f118568f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m109112p0() {
        if (this.f118569g == null) {
            synchronized (this.f118570h) {
                try {
                    if (this.f118569g == null) {
                        this.f118569g = m109113q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f118569g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m109113q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m109114s0() {
        if (this.f118571i) {
            return;
        }
        this.f118571i = true;
        ((StatisticsActivity_GeneratedInjector) mo99920C()).mo99536t((StatisticsActivity) UnsafeCasts.m143789a(this));
    }
}
