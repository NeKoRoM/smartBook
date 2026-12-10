package com.kursx.smartbook.auth.view;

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

/* JADX INFO: loaded from: classes13.dex */
public abstract class Hilt_ConfirmationFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f105946b;

    /* JADX INFO: renamed from: c */
    private boolean f105947c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f105948d;

    /* JADX INFO: renamed from: f */
    private final Object f105949f;

    /* JADX INFO: renamed from: g */
    private boolean f105950g;

    Hilt_ConfirmationFragment(int i3) {
        super(i3);
        this.f105949f = new Object();
        this.f105950g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m100214X() {
        if (this.f105946b == null) {
            this.f105946b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f105947c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m100215V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m100215V() {
        if (this.f105948d == null) {
            synchronized (this.f105949f) {
                try {
                    if (this.f105948d == null) {
                        this.f105948d = m100216W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f105948d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m100216W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m100217Y() {
        if (this.f105950g) {
            return;
        }
        this.f105950g = true;
        ((ConfirmationFragment_GeneratedInjector) mo99920C()).mo99671S((ConfirmationFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f105947c) {
            return null;
        }
        m100214X();
        return this.f105946b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f105946b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m100214X();
        m100217Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m100214X();
        m100217Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
