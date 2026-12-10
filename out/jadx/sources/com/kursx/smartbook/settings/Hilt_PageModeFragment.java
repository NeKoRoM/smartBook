package com.kursx.smartbook.settings;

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

/* JADX INFO: loaded from: classes13.dex */
public abstract class Hilt_PageModeFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f115215b;

    /* JADX INFO: renamed from: c */
    private boolean f115216c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f115217d;

    /* JADX INFO: renamed from: f */
    private final Object f115218f = new Object();

    /* JADX INFO: renamed from: g */
    private boolean f115219g = false;

    Hilt_PageModeFragment() {
    }

    /* JADX INFO: renamed from: S */
    private void m106620S() {
        if (this.f115215b == null) {
            this.f115215b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f115216c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m106621Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m106621Q() {
        if (this.f115217d == null) {
            synchronized (this.f115218f) {
                try {
                    if (this.f115217d == null) {
                        this.f115217d = m106622R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f115217d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m106622R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m106623T() {
        if (this.f115219g) {
            return;
        }
        this.f115219g = true;
        ((PageModeFragment_GeneratedInjector) mo99920C()).mo99677Y((PageModeFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f115216c) {
            return null;
        }
        m106620S();
        return this.f115215b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f115215b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m106620S();
        m106623T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m106620S();
        m106623T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
