package com.kursx.smartbook.search;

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

/* JADX INFO: loaded from: classes6.dex */
public abstract class Hilt_SearchFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f114279b;

    /* JADX INFO: renamed from: c */
    private boolean f114280c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f114281d;

    /* JADX INFO: renamed from: f */
    private final Object f114282f;

    /* JADX INFO: renamed from: g */
    private boolean f114283g;

    Hilt_SearchFragment(int i3) {
        super(i3);
        this.f114282f = new Object();
        this.f114283g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m105932X() {
        if (this.f114279b == null) {
            this.f114279b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f114280c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m105933V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m105933V() {
        if (this.f114281d == null) {
            synchronized (this.f114282f) {
                try {
                    if (this.f114281d == null) {
                        this.f114281d = m105934W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f114281d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m105934W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m105935Y() {
        if (this.f114283g) {
            return;
        }
        this.f114283g = true;
        ((SearchFragment_GeneratedInjector) mo99920C()).mo99706w((SearchFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f114280c) {
            return null;
        }
        m105932X();
        return this.f114279b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f114279b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m105932X();
        m105935Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m105932X();
        m105935Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
