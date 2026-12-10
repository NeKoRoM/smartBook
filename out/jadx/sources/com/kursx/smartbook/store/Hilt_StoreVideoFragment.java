package com.kursx.smartbook.store;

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
public abstract class Hilt_StoreVideoFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f118898b;

    /* JADX INFO: renamed from: c */
    private boolean f118899c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f118900d;

    /* JADX INFO: renamed from: f */
    private final Object f118901f;

    /* JADX INFO: renamed from: g */
    private boolean f118902g;

    Hilt_StoreVideoFragment(int i3) {
        super(i3);
        this.f118901f = new Object();
        this.f118902g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m109310X() {
        if (this.f118898b == null) {
            this.f118898b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f118899c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m109311V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m109311V() {
        if (this.f118900d == null) {
            synchronized (this.f118901f) {
                try {
                    if (this.f118900d == null) {
                        this.f118900d = m109312W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f118900d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m109312W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m109313Y() {
        if (this.f118902g) {
            return;
        }
        this.f118902g = true;
        ((StoreVideoFragment_GeneratedInjector) mo99920C()).mo99673U((StoreVideoFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f118899c) {
            return null;
        }
        m109310X();
        return this.f118898b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f118898b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m109310X();
        m109313Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m109310X();
        m109313Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
