package com.kursx.smartbook.books;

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
public abstract class Hilt_BookmarksActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f106237f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f106238g;

    /* JADX INFO: renamed from: h */
    private final Object f106239h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f106240i = false;

    Hilt_BookmarksActivity() {
        m100555o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m100555o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.books.Hilt_BookmarksActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_BookmarksActivity.this.m100559s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m100556r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m100557p0().m143744b();
            this.f106237f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f106237f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m100557p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m100556r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f106237f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m100557p0() {
        if (this.f106238g == null) {
            synchronized (this.f106239h) {
                try {
                    if (this.f106238g == null) {
                        this.f106238g = m100558q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f106238g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m100558q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m100559s0() {
        if (this.f106240i) {
            return;
        }
        this.f106240i = true;
        ((BookmarksActivity_GeneratedInjector) mo99920C()).mo99525i((BookmarksActivity) UnsafeCasts.m143789a(this));
    }
}
