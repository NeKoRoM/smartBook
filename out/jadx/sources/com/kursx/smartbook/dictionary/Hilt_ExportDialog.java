package com.kursx.smartbook.dictionary;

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
public abstract class Hilt_ExportDialog extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f108619b;

    /* JADX INFO: renamed from: c */
    private boolean f108620c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f108621d;

    /* JADX INFO: renamed from: f */
    private final Object f108622f;

    /* JADX INFO: renamed from: g */
    private boolean f108623g;

    Hilt_ExportDialog(int i3) {
        super(i3);
        this.f108622f = new Object();
        this.f108623g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m102235X() {
        if (this.f108619b == null) {
            this.f108619b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f108620c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102236V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m102236V() {
        if (this.f108621d == null) {
            synchronized (this.f108622f) {
                try {
                    if (this.f108621d == null) {
                        this.f108621d = m102237W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f108621d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m102237W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m102238Y() {
        if (this.f108623g) {
            return;
        }
        this.f108623g = true;
        ((ExportDialog_GeneratedInjector) mo99920C()).mo99655C((ExportDialog) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f108620c) {
            return null;
        }
        m102235X();
        return this.f108619b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f108619b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m102235X();
        m102238Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m102235X();
        m102238Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
