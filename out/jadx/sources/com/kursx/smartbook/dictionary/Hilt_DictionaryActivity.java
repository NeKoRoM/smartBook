package com.kursx.smartbook.dictionary;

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
public abstract class Hilt_DictionaryActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f108609f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f108610g;

    /* JADX INFO: renamed from: h */
    private final Object f108611h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f108612i = false;

    Hilt_DictionaryActivity() {
        m102226o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m102226o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.dictionary.Hilt_DictionaryActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_DictionaryActivity.this.m102230s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m102227r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m102228p0().m143744b();
            this.f108609f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f108609f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102228p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m102227r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f108609f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m102228p0() {
        if (this.f108610g == null) {
            synchronized (this.f108611h) {
                try {
                    if (this.f108610g == null) {
                        this.f108610g = m102229q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f108610g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m102229q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m102230s0() {
        if (this.f108612i) {
            return;
        }
        this.f108612i = true;
        ((DictionaryActivity_GeneratedInjector) mo99920C()).mo99528l((DictionaryActivity) UnsafeCasts.m143789a(this));
    }
}
