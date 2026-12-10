package com.kursx.smartbook.settings.advanced;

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

/* JADX INFO: loaded from: classes3.dex */
public abstract class Hilt_AdvancedSettingsFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f115837b;

    /* JADX INFO: renamed from: c */
    private boolean f115838c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f115839d;

    /* JADX INFO: renamed from: f */
    private final Object f115840f;

    /* JADX INFO: renamed from: g */
    private boolean f115841g;

    Hilt_AdvancedSettingsFragment(int i3) {
        super(i3);
        this.f115840f = new Object();
        this.f115841g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m107084S() {
        if (this.f115837b == null) {
            this.f115837b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f115838c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107085Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107085Q() {
        if (this.f115839d == null) {
            synchronized (this.f115840f) {
                try {
                    if (this.f115839d == null) {
                        this.f115839d = m107086R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f115839d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107086R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107087T() {
        if (this.f115841g) {
            return;
        }
        this.f115841g = true;
        ((AdvancedSettingsFragment_GeneratedInjector) mo99920C()).mo99687e((AdvancedSettingsFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f115838c) {
            return null;
        }
        m107084S();
        return this.f115837b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f115837b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107084S();
        m107087T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107084S();
        m107087T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
