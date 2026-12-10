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

/* JADX INFO: loaded from: classes.dex */
public abstract class Hilt_ReversoTranslationFragment extends TranslationFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: j */
    private ContextWrapper f120326j;

    /* JADX INFO: renamed from: k */
    private boolean f120327k;

    /* JADX INFO: renamed from: l */
    private volatile FragmentComponentManager f120328l;

    /* JADX INFO: renamed from: m */
    private final Object f120329m = new Object();

    /* JADX INFO: renamed from: n */
    private boolean f120330n = false;

    /* JADX INFO: renamed from: o0 */
    private void m110337o0() {
        if (this.f120326j == null) {
            this.f120326j = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f120327k = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m110338m0().mo99920C();
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f120327k) {
            return null;
        }
        m110337o0();
        return this.f120326j;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    /* JADX INFO: renamed from: m0 */
    public final FragmentComponentManager m110338m0() {
        if (this.f120328l == null) {
            synchronized (this.f120329m) {
                try {
                    if (this.f120328l == null) {
                        this.f120328l = m110339n0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f120328l;
    }

    /* JADX INFO: renamed from: n0 */
    protected FragmentComponentManager m110339n0() {
        return new FragmentComponentManager(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f120326j;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m110337o0();
        m110340p0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m110337o0();
        m110340p0();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }

    /* JADX INFO: renamed from: p0 */
    protected void m110340p0() {
        if (this.f120330n) {
            return;
        }
        this.f120330n = true;
        ((ReversoTranslationFragment_GeneratedInjector) mo99920C()).mo99694k((ReversoTranslationFragment) UnsafeCasts.m143789a(this));
    }
}
