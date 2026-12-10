package com.kursx.smartbook.home.onboarding;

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
public abstract class Hilt_OldOnboardingFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f110028b;

    /* JADX INFO: renamed from: c */
    private boolean f110029c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f110030d;

    /* JADX INFO: renamed from: f */
    private final Object f110031f;

    /* JADX INFO: renamed from: g */
    private boolean f110032g;

    Hilt_OldOnboardingFragment(int i3) {
        super(i3);
        this.f110031f = new Object();
        this.f110032g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m103273S() {
        if (this.f110028b == null) {
            this.f110028b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f110029c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m103274Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m103274Q() {
        if (this.f110030d == null) {
            synchronized (this.f110031f) {
                try {
                    if (this.f110030d == null) {
                        this.f110030d = m103275R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f110030d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m103275R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m103276T() {
        if (this.f110032g) {
            return;
        }
        this.f110032g = true;
        ((OldOnboardingFragment_GeneratedInjector) mo99920C()).mo99660H((OldOnboardingFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f110029c) {
            return null;
        }
        m103273S();
        return this.f110028b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f110028b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m103273S();
        m103276T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m103273S();
        m103276T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
