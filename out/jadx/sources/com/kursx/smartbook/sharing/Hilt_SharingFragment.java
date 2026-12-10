package com.kursx.smartbook.sharing;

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

/* JADX INFO: loaded from: classes3.dex */
public abstract class Hilt_SharingFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f118451b;

    /* JADX INFO: renamed from: c */
    private boolean f118452c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f118453d;

    /* JADX INFO: renamed from: f */
    private final Object f118454f;

    /* JADX INFO: renamed from: g */
    private boolean f118455g;

    Hilt_SharingFragment(int i3) {
        super(i3);
        this.f118454f = new Object();
        this.f118455g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m109042X() {
        if (this.f118451b == null) {
            this.f118451b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f118452c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m109043V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m109043V() {
        if (this.f118453d == null) {
            synchronized (this.f118454f) {
                try {
                    if (this.f118453d == null) {
                        this.f118453d = m109044W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f118453d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m109044W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m109045Y() {
        if (this.f118455g) {
            return;
        }
        this.f118455g = true;
        ((SharingFragment_GeneratedInjector) mo99920C()).mo99665M((SharingFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f118452c) {
            return null;
        }
        m109042X();
        return this.f118451b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f118451b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m109042X();
        m109045Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m109042X();
        m109045Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
