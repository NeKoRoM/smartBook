package com.kursx.smartbook.reader;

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
public abstract class Hilt_AdsOfferDialog extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f112748b;

    /* JADX INFO: renamed from: c */
    private boolean f112749c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f112750d;

    /* JADX INFO: renamed from: f */
    private final Object f112751f;

    /* JADX INFO: renamed from: g */
    private boolean f112752g;

    Hilt_AdsOfferDialog(int i3) {
        super(i3);
        this.f112751f = new Object();
        this.f112752g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m105018X() {
        if (this.f112748b == null) {
            this.f112748b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f112749c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m105019V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m105019V() {
        if (this.f112750d == null) {
            synchronized (this.f112751f) {
                try {
                    if (this.f112750d == null) {
                        this.f112750d = m105020W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f112750d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m105020W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m105021Y() {
        if (this.f112752g) {
            return;
        }
        this.f112752g = true;
        ((AdsOfferDialog_GeneratedInjector) mo99920C()).mo99663K((AdsOfferDialog) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f112749c) {
            return null;
        }
        m105018X();
        return this.f112748b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f112748b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m105018X();
        m105021Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m105018X();
        m105021Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
