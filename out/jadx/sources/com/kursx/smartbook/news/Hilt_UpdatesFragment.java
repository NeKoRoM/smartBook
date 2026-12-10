package com.kursx.smartbook.news;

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
public abstract class Hilt_UpdatesFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f111311b;

    /* JADX INFO: renamed from: c */
    private boolean f111312c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f111313d;

    /* JADX INFO: renamed from: f */
    private final Object f111314f;

    /* JADX INFO: renamed from: g */
    private boolean f111315g;

    Hilt_UpdatesFragment(int i3) {
        super(i3);
        this.f111314f = new Object();
        this.f111315g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m104122X() {
        if (this.f111311b == null) {
            this.f111311b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f111312c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m104123V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m104123V() {
        if (this.f111313d == null) {
            synchronized (this.f111314f) {
                try {
                    if (this.f111313d == null) {
                        this.f111313d = m104124W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f111313d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m104124W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m104125Y() {
        if (this.f111315g) {
            return;
        }
        this.f111315g = true;
        ((UpdatesFragment_GeneratedInjector) mo99920C()).mo99688e0((UpdatesFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f111312c) {
            return null;
        }
        m104122X();
        return this.f111311b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f111311b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m104122X();
        m104125Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m104122X();
        m104125Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
