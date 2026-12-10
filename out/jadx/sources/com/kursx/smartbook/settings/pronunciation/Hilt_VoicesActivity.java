package com.kursx.smartbook.settings.pronunciation;

import android.content.Context;
import android.os.Bundle;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.view.contextaware.OnContextAvailableListener;
import com.kursx.smartbook.shared.BottomActivity;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.ActivityComponentManager;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes11.dex */
public abstract class Hilt_VoicesActivity extends BottomActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: g */
    private SavedStateHandleHolder f116241g;

    /* JADX INFO: renamed from: h */
    private volatile ActivityComponentManager f116242h;

    /* JADX INFO: renamed from: i */
    private final Object f116243i = new Object();

    /* JADX INFO: renamed from: j */
    private boolean f116244j = false;

    Hilt_VoicesActivity() {
        m107326u0();
    }

    /* JADX INFO: renamed from: u0 */
    private void m107326u0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.settings.pronunciation.Hilt_VoicesActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_VoicesActivity.this.m107330y0();
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    private void m107327x0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m107328v0().m143744b();
            this.f116241g = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f116241g.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107328v0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m107327x0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f116241g;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final ActivityComponentManager m107328v0() {
        if (this.f116242h == null) {
            synchronized (this.f116243i) {
                try {
                    if (this.f116242h == null) {
                        this.f116242h = m107329w0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116242h;
    }

    /* JADX INFO: renamed from: w0 */
    protected ActivityComponentManager m107329w0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: y0 */
    protected void m107330y0() {
        if (this.f116244j) {
            return;
        }
        this.f116244j = true;
        ((VoicesActivity_GeneratedInjector) mo99920C()).mo99532p((VoicesActivity) UnsafeCasts.m143789a(this));
    }
}
