package com.kursx.smartbook.settings.booksettings;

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
public abstract class Hilt_BookSettingsFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f115982b;

    /* JADX INFO: renamed from: c */
    private boolean f115983c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f115984d;

    /* JADX INFO: renamed from: f */
    private final Object f115985f;

    /* JADX INFO: renamed from: g */
    private boolean f115986g;

    Hilt_BookSettingsFragment(int i3) {
        super(i3);
        this.f115985f = new Object();
        this.f115986g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m107186S() {
        if (this.f115982b == null) {
            this.f115982b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f115983c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107187Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107187Q() {
        if (this.f115984d == null) {
            synchronized (this.f115985f) {
                try {
                    if (this.f115984d == null) {
                        this.f115984d = m107188R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f115984d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107188R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107189T() {
        if (this.f115986g) {
            return;
        }
        this.f115986g = true;
        ((BookSettingsFragment_GeneratedInjector) mo99920C()).mo99692i((BookSettingsFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f115983c) {
            return null;
        }
        m107186S();
        return this.f115982b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f115982b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107186S();
        m107189T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107186S();
        m107189T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
