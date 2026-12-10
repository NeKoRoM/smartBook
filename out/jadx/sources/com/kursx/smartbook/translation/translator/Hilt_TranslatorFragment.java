package com.kursx.smartbook.translation.translator;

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
public abstract class Hilt_TranslatorFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f120831b;

    /* JADX INFO: renamed from: c */
    private boolean f120832c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f120833d;

    /* JADX INFO: renamed from: f */
    private final Object f120834f;

    /* JADX INFO: renamed from: g */
    private boolean f120835g;

    Hilt_TranslatorFragment(int i3) {
        super(i3);
        this.f120834f = new Object();
        this.f120835g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m110671S() {
        if (this.f120831b == null) {
            this.f120831b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f120832c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m110672Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m110672Q() {
        if (this.f120833d == null) {
            synchronized (this.f120834f) {
                try {
                    if (this.f120833d == null) {
                        this.f120833d = m110673R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f120833d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m110673R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m110674T() {
        if (this.f120835g) {
            return;
        }
        this.f120835g = true;
        ((TranslatorFragment_GeneratedInjector) mo99920C()).mo99680a0((TranslatorFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f120832c) {
            return null;
        }
        m110671S();
        return this.f120831b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f120831b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m110671S();
        m110674T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m110671S();
        m110674T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
