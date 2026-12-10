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
public abstract class Hilt_BooksActivity extends BaseActivity implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: f */
    private SavedStateHandleHolder f106242f;

    /* JADX INFO: renamed from: g */
    private volatile ActivityComponentManager f106243g;

    /* JADX INFO: renamed from: h */
    private final Object f106244h = new Object();

    /* JADX INFO: renamed from: i */
    private boolean f106245i = false;

    Hilt_BooksActivity() {
        m100560o0();
    }

    /* JADX INFO: renamed from: o0 */
    private void m100560o0() {
        addOnContextAvailableListener(new OnContextAvailableListener() { // from class: com.kursx.smartbook.books.Hilt_BooksActivity.1
            @Override // androidx.view.contextaware.OnContextAvailableListener
            /* JADX INFO: renamed from: a */
            public void mo404a(Context context) {
                Hilt_BooksActivity.this.m100564s0();
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    private void m100561r0() {
        if (getApplication() instanceof GeneratedComponentManager) {
            SavedStateHandleHolder savedStateHandleHolderM143744b = m100562p0().m143744b();
            this.f106242f = savedStateHandleHolderM143744b;
            if (savedStateHandleHolderM143744b.m143761c()) {
                this.f106242f.m143762d(getDefaultViewModelCreationExtras());
            }
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m100562p0().mo99920C();
    }

    @Override // androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143734a(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m100561r0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f106242f;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.m143759a();
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final ActivityComponentManager m100562p0() {
        if (this.f106243g == null) {
            synchronized (this.f106244h) {
                try {
                    if (this.f106243g == null) {
                        this.f106243g = m100563q0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f106243g;
    }

    /* JADX INFO: renamed from: q0 */
    protected ActivityComponentManager m100563q0() {
        return new ActivityComponentManager(this);
    }

    /* JADX INFO: renamed from: s0 */
    protected void m100564s0() {
        if (this.f106245i) {
            return;
        }
        this.f106245i = true;
        ((BooksActivity_GeneratedInjector) mo99920C()).mo99533q((BooksActivity) UnsafeCasts.m143789a(this));
    }
}
