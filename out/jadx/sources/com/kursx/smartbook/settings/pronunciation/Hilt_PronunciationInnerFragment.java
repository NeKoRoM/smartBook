package com.kursx.smartbook.settings.pronunciation;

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
public abstract class Hilt_PronunciationInnerFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116231b;

    /* JADX INFO: renamed from: c */
    private boolean f116232c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116233d;

    /* JADX INFO: renamed from: f */
    private final Object f116234f;

    /* JADX INFO: renamed from: g */
    private boolean f116235g;

    Hilt_PronunciationInnerFragment(int i3) {
        super(i3);
        this.f116234f = new Object();
        this.f116235g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m107318S() {
        if (this.f116231b == null) {
            this.f116231b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116232c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107319Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107319Q() {
        if (this.f116233d == null) {
            synchronized (this.f116234f) {
                try {
                    if (this.f116233d == null) {
                        this.f116233d = m107320R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116233d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107320R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107321T() {
        if (this.f116235g) {
            return;
        }
        this.f116235g = true;
        ((PronunciationInnerFragment_GeneratedInjector) mo99920C()).mo99653A((PronunciationInnerFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116232c) {
            return null;
        }
        m107318S();
        return this.f116231b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116231b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107318S();
        m107321T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107318S();
        m107321T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
