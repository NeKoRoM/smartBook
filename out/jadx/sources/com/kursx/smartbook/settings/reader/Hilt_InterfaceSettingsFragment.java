package com.kursx.smartbook.settings.reader;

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
public abstract class Hilt_InterfaceSettingsFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116379b;

    /* JADX INFO: renamed from: c */
    private boolean f116380c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116381d;

    /* JADX INFO: renamed from: f */
    private final Object f116382f;

    /* JADX INFO: renamed from: g */
    private boolean f116383g;

    Hilt_InterfaceSettingsFragment(int i3) {
        super(i3);
        this.f116382f = new Object();
        this.f116383g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m107458S() {
        if (this.f116379b == null) {
            this.f116379b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116380c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107459Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107459Q() {
        if (this.f116381d == null) {
            synchronized (this.f116382f) {
                try {
                    if (this.f116381d == null) {
                        this.f116381d = m107460R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116381d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107460R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107461T() {
        if (this.f116383g) {
            return;
        }
        this.f116383g = true;
        ((InterfaceSettingsFragment_GeneratedInjector) mo99920C()).mo99701r((InterfaceSettingsFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116380c) {
            return null;
        }
        m107458S();
        return this.f116379b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116379b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107458S();
        m107461T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107458S();
        m107461T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
