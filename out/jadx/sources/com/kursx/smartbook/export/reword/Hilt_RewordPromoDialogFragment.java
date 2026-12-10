package com.kursx.smartbook.export.reword;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.DialogFragment;
import androidx.p504lifecycle.ViewModelProvider;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Hilt_RewordPromoDialogFragment extends DialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f109348b;

    /* JADX INFO: renamed from: c */
    private boolean f109349c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f109350d;

    /* JADX INFO: renamed from: f */
    private final Object f109351f = new Object();

    /* JADX INFO: renamed from: g */
    private boolean f109352g = false;

    Hilt_RewordPromoDialogFragment() {
    }

    /* JADX INFO: renamed from: U */
    private void m102735U() {
        if (this.f109348b == null) {
            this.f109348b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f109349c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102736S().mo99920C();
    }

    /* JADX INFO: renamed from: S */
    public final FragmentComponentManager m102736S() {
        if (this.f109350d == null) {
            synchronized (this.f109351f) {
                try {
                    if (this.f109350d == null) {
                        this.f109350d = m102737T();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f109350d;
    }

    /* JADX INFO: renamed from: T */
    protected FragmentComponentManager m102737T() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: V */
    protected void m102738V() {
        if (this.f109352g) {
            return;
        }
        this.f109352g = true;
        ((RewordPromoDialogFragment_GeneratedInjector) mo99920C()).mo99682b0((RewordPromoDialogFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f109349c) {
            return null;
        }
        m102735U();
        return this.f109348b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f109348b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m102735U();
        m102738V();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m102735U();
        m102738V();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
