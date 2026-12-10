package com.kursx.smartbook.chapters.statistics;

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
public abstract class Hilt_BookStatisticsDialog extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f106905b;

    /* JADX INFO: renamed from: c */
    private boolean f106906c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f106907d;

    /* JADX INFO: renamed from: f */
    private final Object f106908f;

    /* JADX INFO: renamed from: g */
    private boolean f106909g;

    Hilt_BookStatisticsDialog(int i3) {
        super(i3);
        this.f106908f = new Object();
        this.f106909g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m100901X() {
        if (this.f106905b == null) {
            this.f106905b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f106906c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m100902V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m100902V() {
        if (this.f106907d == null) {
            synchronized (this.f106908f) {
                try {
                    if (this.f106907d == null) {
                        this.f106907d = m100903W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f106907d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m100903W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m100904Y() {
        if (this.f106909g) {
            return;
        }
        this.f106909g = true;
        ((BookStatisticsDialog_GeneratedInjector) mo99920C()).mo99656D((BookStatisticsDialog) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f106906c) {
            return null;
        }
        m100901X();
        return this.f106905b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f106905b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m100901X();
        m100904Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m100901X();
        m100904Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
