package com.kursx.smartbook.home;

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

/* JADX INFO: loaded from: classes6.dex */
public abstract class Hilt_HomeFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f109659b;

    /* JADX INFO: renamed from: c */
    private boolean f109660c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f109661d;

    /* JADX INFO: renamed from: f */
    private final Object f109662f;

    /* JADX INFO: renamed from: g */
    private boolean f109663g;

    Hilt_HomeFragment(int i3) {
        super(i3);
        this.f109662f = new Object();
        this.f109663g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m102990S() {
        if (this.f109659b == null) {
            this.f109659b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f109660c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102991Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m102991Q() {
        if (this.f109661d == null) {
            synchronized (this.f109662f) {
                try {
                    if (this.f109661d == null) {
                        this.f109661d = m102992R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f109661d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m102992R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m102993T() {
        if (this.f109663g) {
            return;
        }
        this.f109663g = true;
        ((HomeFragment_GeneratedInjector) mo99920C()).mo99689f((HomeFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f109660c) {
            return null;
        }
        m102990S();
        return this.f109659b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f109659b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m102990S();
        m102993T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m102990S();
        m102993T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
