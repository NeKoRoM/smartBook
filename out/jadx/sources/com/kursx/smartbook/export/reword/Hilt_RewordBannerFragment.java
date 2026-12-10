package com.kursx.smartbook.export.reword;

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
public abstract class Hilt_RewordBannerFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f109343b;

    /* JADX INFO: renamed from: c */
    private boolean f109344c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f109345d;

    /* JADX INFO: renamed from: f */
    private final Object f109346f;

    /* JADX INFO: renamed from: g */
    private boolean f109347g;

    Hilt_RewordBannerFragment(int i3) {
        super(i3);
        this.f109346f = new Object();
        this.f109347g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m102731S() {
        if (this.f109343b == null) {
            this.f109343b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f109344c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102732Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m102732Q() {
        if (this.f109345d == null) {
            synchronized (this.f109346f) {
                try {
                    if (this.f109345d == null) {
                        this.f109345d = m102733R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f109345d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m102733R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m102734T() {
        if (this.f109347g) {
            return;
        }
        this.f109347g = true;
        ((RewordBannerFragment_GeneratedInjector) mo99920C()).mo99685d((RewordBannerFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f109344c) {
            return null;
        }
        m102731S();
        return this.f109343b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f109343b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m102731S();
        m102734T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m102731S();
        m102734T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
