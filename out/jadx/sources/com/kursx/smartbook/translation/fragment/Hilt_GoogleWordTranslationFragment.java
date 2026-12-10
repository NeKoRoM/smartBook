package com.kursx.smartbook.translation.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.p504lifecycle.ViewModelProvider;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Hilt_GoogleWordTranslationFragment extends TranslationFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: j */
    private ContextWrapper f120316j;

    /* JADX INFO: renamed from: k */
    private boolean f120317k;

    /* JADX INFO: renamed from: l */
    private volatile FragmentComponentManager f120318l;

    /* JADX INFO: renamed from: m */
    private final Object f120319m = new Object();

    /* JADX INFO: renamed from: n */
    private boolean f120320n = false;

    /* JADX INFO: renamed from: o0 */
    private void m110329o0() {
        if (this.f120316j == null) {
            this.f120316j = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f120317k = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m110330m0().mo99920C();
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f120317k) {
            return null;
        }
        m110329o0();
        return this.f120316j;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    /* JADX INFO: renamed from: m0 */
    public final FragmentComponentManager m110330m0() {
        if (this.f120318l == null) {
            synchronized (this.f120319m) {
                try {
                    if (this.f120318l == null) {
                        this.f120318l = m110331n0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f120318l;
    }

    /* JADX INFO: renamed from: n0 */
    protected FragmentComponentManager m110331n0() {
        return new FragmentComponentManager(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f120316j;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m110329o0();
        m110332p0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m110329o0();
        m110332p0();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }

    /* JADX INFO: renamed from: p0 */
    protected void m110332p0() {
        if (this.f120320n) {
            return;
        }
        this.f120320n = true;
        ((GoogleWordTranslationFragment_GeneratedInjector) mo99920C()).mo99667O((GoogleWordTranslationFragment) UnsafeCasts.m143789a(this));
    }
}
