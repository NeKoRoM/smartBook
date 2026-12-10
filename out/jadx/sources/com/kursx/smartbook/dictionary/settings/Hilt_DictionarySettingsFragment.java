package com.kursx.smartbook.dictionary.settings;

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
public abstract class Hilt_DictionarySettingsFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f109000b;

    /* JADX INFO: renamed from: c */
    private boolean f109001c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f109002d;

    /* JADX INFO: renamed from: f */
    private final Object f109003f;

    /* JADX INFO: renamed from: g */
    private boolean f109004g;

    Hilt_DictionarySettingsFragment(int i3) {
        super(i3);
        this.f109003f = new Object();
        this.f109004g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m102450X() {
        if (this.f109000b == null) {
            this.f109000b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f109001c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102451V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m102451V() {
        if (this.f109002d == null) {
            synchronized (this.f109003f) {
                try {
                    if (this.f109002d == null) {
                        this.f109002d = m102452W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f109002d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m102452W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m102453Y() {
        if (this.f109004g) {
            return;
        }
        this.f109004g = true;
        ((DictionarySettingsFragment_GeneratedInjector) mo99920C()).mo99683c((DictionarySettingsFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f109001c) {
            return null;
        }
        m102450X();
        return this.f109000b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f109000b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m102450X();
        m102453Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m102450X();
        m102453Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
