package com.kursx.smartbook.translation;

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
public abstract class Hilt_TranslationLimitFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f119723b;

    /* JADX INFO: renamed from: c */
    private boolean f119724c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f119725d;

    /* JADX INFO: renamed from: f */
    private final Object f119726f;

    /* JADX INFO: renamed from: g */
    private boolean f119727g;

    Hilt_TranslationLimitFragment(int i3) {
        super(i3);
        this.f119726f = new Object();
        this.f119727g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m110044X() {
        if (this.f119723b == null) {
            this.f119723b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f119724c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m110045V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m110045V() {
        if (this.f119725d == null) {
            synchronized (this.f119726f) {
                try {
                    if (this.f119725d == null) {
                        this.f119725d = m110046W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f119725d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m110046W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m110047Y() {
        if (this.f119727g) {
            return;
        }
        this.f119727g = true;
        ((TranslationLimitFragment_GeneratedInjector) mo99920C()).mo99669Q((TranslationLimitFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f119724c) {
            return null;
        }
        m110044X();
        return this.f119723b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f119723b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m110044X();
        m110047Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m110044X();
        m110047Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
