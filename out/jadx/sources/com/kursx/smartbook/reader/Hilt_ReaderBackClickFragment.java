package com.kursx.smartbook.reader;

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
public abstract class Hilt_ReaderBackClickFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f112758b;

    /* JADX INFO: renamed from: c */
    private boolean f112759c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f112760d;

    /* JADX INFO: renamed from: f */
    private final Object f112761f;

    /* JADX INFO: renamed from: g */
    private boolean f112762g;

    Hilt_ReaderBackClickFragment(int i3) {
        super(i3);
        this.f112761f = new Object();
        this.f112762g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m105027S() {
        if (this.f112758b == null) {
            this.f112758b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f112759c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m105028Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m105028Q() {
        if (this.f112760d == null) {
            synchronized (this.f112761f) {
                try {
                    if (this.f112760d == null) {
                        this.f112760d = m105029R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f112760d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m105029R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m105030T() {
        if (this.f112762g) {
            return;
        }
        this.f112762g = true;
        ((ReaderBackClickFragment_GeneratedInjector) mo99920C()).mo99668P((ReaderBackClickFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f112759c) {
            return null;
        }
        m105027S();
        return this.f112758b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f112758b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m105027S();
        m105030T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m105027S();
        m105030T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
