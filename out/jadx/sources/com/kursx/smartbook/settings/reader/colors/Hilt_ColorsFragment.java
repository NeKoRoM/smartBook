package com.kursx.smartbook.settings.reader.colors;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.p504lifecycle.ViewModelProvider;
import com.kursx.smartbook.settings.reader.InterfaceSettingsNavigationFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Hilt_ColorsFragment extends InterfaceSettingsNavigationFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116519b;

    /* JADX INFO: renamed from: c */
    private boolean f116520c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116521d;

    /* JADX INFO: renamed from: f */
    private final Object f116522f;

    /* JADX INFO: renamed from: g */
    private boolean f116523g;

    Hilt_ColorsFragment(int i3) {
        super(i3);
        this.f116522f = new Object();
        this.f116523g = false;
    }

    /* JADX INFO: renamed from: U */
    private void m107662U() {
        if (this.f116519b == null) {
            this.f116519b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116520c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107663S().mo99920C();
    }

    /* JADX INFO: renamed from: S */
    public final FragmentComponentManager m107663S() {
        if (this.f116521d == null) {
            synchronized (this.f116522f) {
                try {
                    if (this.f116521d == null) {
                        this.f116521d = m107664T();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116521d;
    }

    /* JADX INFO: renamed from: T */
    protected FragmentComponentManager m107664T() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: V */
    protected void m107665V() {
        if (this.f116523g) {
            return;
        }
        this.f116523g = true;
        ((ColorsFragment_GeneratedInjector) mo99920C()).mo99705v((ColorsFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116520c) {
            return null;
        }
        m107662U();
        return this.f116519b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116519b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107662U();
        m107665V();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107662U();
        m107665V();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
