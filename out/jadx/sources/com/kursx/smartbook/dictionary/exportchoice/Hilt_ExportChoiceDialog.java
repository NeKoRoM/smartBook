package com.kursx.smartbook.dictionary.exportchoice;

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
public abstract class Hilt_ExportChoiceDialog extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f108917b;

    /* JADX INFO: renamed from: c */
    private boolean f108918c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f108919d;

    /* JADX INFO: renamed from: f */
    private final Object f108920f;

    /* JADX INFO: renamed from: g */
    private boolean f108921g;

    Hilt_ExportChoiceDialog(int i3) {
        super(i3);
        this.f108920f = new Object();
        this.f108921g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m102378X() {
        if (this.f108917b == null) {
            this.f108917b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f108918c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102379V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m102379V() {
        if (this.f108919d == null) {
            synchronized (this.f108920f) {
                try {
                    if (this.f108919d == null) {
                        this.f108919d = m102380W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f108919d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m102380W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m102381Y() {
        if (this.f108921g) {
            return;
        }
        this.f108921g = true;
        ((ExportChoiceDialog_GeneratedInjector) mo99920C()).mo99666N((ExportChoiceDialog) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f108918c) {
            return null;
        }
        m102378X();
        return this.f108917b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f108917b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m102378X();
        m102381Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m102378X();
        m102381Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
