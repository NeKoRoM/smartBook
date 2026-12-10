package com.kursx.smartbook.cards;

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
public abstract class Hilt_WordCreatingActivity extends BottomActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: g */
    private SavedStateHandleHolder f106385g;

    /* JADX INFO: renamed from: h */
    private volatile ActivityComponentManager f106386h;

    /* JADX INFO: renamed from: i */
    private final Object f106387i = new Object();

    /* JADX INFO: renamed from: j */
    private boolean f106388j = false;

    Hilt_WordCreatingActivity() {
        m100584u0();
    }

    /* JADX INFO: renamed from: u0 */
    private void m100584u0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.cards.Hilt_WordCreatingActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_WordCreatingActivity.this.m100588y0();
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    private void m100585x0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m100586v0().m143744b();
            this.f106385g = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f106385g.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m100586v0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m100585x0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f106385g;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final ActivityComponentManager m100586v0() {
        if (this.f106386h == null) {
            synchronized (this.f106387i) {
                try {
                    if (this.f106386h == null) {
                        this.f106386h = m100587w0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f106386h;
    }

    /* JADX INFO: renamed from: w0 */
    protected ActivityComponentManager m100587w0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: y0 */
    protected void m100588y0() {
        if (this.f106388j) {
            return;
        }
        this.f106388j = true;
        ((WordCreatingActivity_GeneratedInjector) mo99920C()).mo99537u((WordCreatingActivity) UnsafeCasts.m143789a(this));
    }
}
