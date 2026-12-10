package com.kursx.smartbook.load;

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

/* JADX INFO: loaded from: classes6.dex */
public abstract class Hilt_LoadActivity extends BottomActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: g */
    private SavedStateHandleHolder f111019g;

    /* JADX INFO: renamed from: h */
    private volatile ActivityComponentManager f111020h;

    /* JADX INFO: renamed from: i */
    private final Object f111021i = new Object();

    /* JADX INFO: renamed from: j */
    private boolean f111022j = false;

    Hilt_LoadActivity() {
        m103953u0();
    }

    /* JADX INFO: renamed from: u0 */
    private void m103953u0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.load.Hilt_LoadActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_LoadActivity.this.m103957y0();
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    private void m103954x0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m103955v0().m143744b();
            this.f111019g = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f111019g.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m103955v0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m103954x0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f111019g;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final ActivityComponentManager m103955v0() {
        if (this.f111020h == null) {
            synchronized (this.f111021i) {
                try {
                    if (this.f111020h == null) {
                        this.f111020h = m103956w0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f111020h;
    }

    /* JADX INFO: renamed from: w0 */
    protected ActivityComponentManager m103956w0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: y0 */
    protected void m103957y0() {
        if (this.f111022j) {
            return;
        }
        this.f111022j = true;
        ((LoadActivity_GeneratedInjector) mo99920C()).mo99535s((LoadActivity) UnsafeCasts.m143789a(this));
    }
}
