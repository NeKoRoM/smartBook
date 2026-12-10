package com.kursx.smartbook.settings.reader;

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
public abstract class Hilt_ThemeFragment extends InterfaceSettingsNavigationFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116389b;

    /* JADX INFO: renamed from: c */
    private boolean f116390c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116391d;

    /* JADX INFO: renamed from: f */
    private final Object f116392f;

    /* JADX INFO: renamed from: g */
    private boolean f116393g;

    Hilt_ThemeFragment(int i3) {
        super(i3);
        this.f116392f = new Object();
        this.f116393g = false;
    }

    /* JADX INFO: renamed from: U */
    private void m107466U() {
        if (this.f116389b == null) {
            this.f116389b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116390c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107467S().mo99920C();
    }

    /* JADX INFO: renamed from: S */
    public final FragmentComponentManager m107467S() {
        if (this.f116391d == null) {
            synchronized (this.f116392f) {
                try {
                    if (this.f116391d == null) {
                        this.f116391d = m107468T();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116391d;
    }

    /* JADX INFO: renamed from: T */
    protected FragmentComponentManager m107468T() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: V */
    protected void m107469V() {
        if (this.f116393g) {
            return;
        }
        this.f116393g = true;
        ((ThemeFragment_GeneratedInjector) mo99920C()).mo99664L((ThemeFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116390c) {
            return null;
        }
        m107466U();
        return this.f116389b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116389b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107466U();
        m107469V();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107466U();
        m107469V();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
