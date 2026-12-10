package com.kursx.smartbook.settings.translators.comparing;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.ViewModelProvider;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Hilt_ComparingFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116774b;

    /* JADX INFO: renamed from: c */
    private boolean f116775c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116776d;

    /* JADX INFO: renamed from: f */
    private final Object f116777f = new Object();

    /* JADX INFO: renamed from: g */
    private boolean f116778g = false;

    Hilt_ComparingFragment() {
    }

    /* JADX INFO: renamed from: S */
    private void m107867S() {
        if (this.f116774b == null) {
            this.f116774b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116775c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107868Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107868Q() {
        if (this.f116776d == null) {
            synchronized (this.f116777f) {
                try {
                    if (this.f116776d == null) {
                        this.f116776d = m107869R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116776d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107869R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107870T() {
        if (this.f116778g) {
            return;
        }
        this.f116778g = true;
        ((ComparingFragment_GeneratedInjector) mo99920C()).mo99676X((ComparingFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116775c) {
            return null;
        }
        m107867S();
        return this.f116774b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116774b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107867S();
        m107870T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107867S();
        m107870T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
