package com.kursx.smartbook.settings.reader.colors;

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
public abstract class Hilt_ColorsPagerFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116524b;

    /* JADX INFO: renamed from: c */
    private boolean f116525c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116526d;

    /* JADX INFO: renamed from: f */
    private final Object f116527f;

    /* JADX INFO: renamed from: g */
    private boolean f116528g;

    Hilt_ColorsPagerFragment(int i3) {
        super(i3);
        this.f116527f = new Object();
        this.f116528g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m107666S() {
        if (this.f116524b == null) {
            this.f116524b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116525c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107667Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107667Q() {
        if (this.f116526d == null) {
            synchronized (this.f116527f) {
                try {
                    if (this.f116526d == null) {
                        this.f116526d = m107668R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116526d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107668R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107669T() {
        if (this.f116528g) {
            return;
        }
        this.f116528g = true;
        ((ColorsPagerFragment_GeneratedInjector) mo99920C()).mo99691h((ColorsPagerFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116525c) {
            return null;
        }
        m107666S();
        return this.f116524b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116524b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107666S();
        m107669T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107666S();
        m107669T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
