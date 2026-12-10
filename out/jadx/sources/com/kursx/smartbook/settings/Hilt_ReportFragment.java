package com.kursx.smartbook.settings;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.p504lifecycle.ViewModelProvider;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Hilt_ReportFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f115225b;

    /* JADX INFO: renamed from: c */
    private boolean f115226c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f115227d;

    /* JADX INFO: renamed from: f */
    private final Object f115228f;

    /* JADX INFO: renamed from: g */
    private boolean f115229g;

    Hilt_ReportFragment(int i3) {
        super(i3);
        this.f115228f = new Object();
        this.f115229g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m106628X() {
        if (this.f115225b == null) {
            this.f115225b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f115226c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m106629V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m106629V() {
        if (this.f115227d == null) {
            synchronized (this.f115228f) {
                try {
                    if (this.f115227d == null) {
                        this.f115227d = m106630W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f115227d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m106630W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m106631Y() {
        if (this.f115229g) {
            return;
        }
        this.f115229g = true;
        ((ReportFragment_GeneratedInjector) mo99920C()).mo99707x((ReportFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f115226c) {
            return null;
        }
        m106628X();
        return this.f115225b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f115225b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m106628X();
        m106631Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m106628X();
        m106631Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
