package com.kursx.smartbook.settings.pronunciation;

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
public abstract class Hilt_PronunciationOuterFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116236b;

    /* JADX INFO: renamed from: c */
    private boolean f116237c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116238d;

    /* JADX INFO: renamed from: f */
    private final Object f116239f;

    /* JADX INFO: renamed from: g */
    private boolean f116240g;

    Hilt_PronunciationOuterFragment(int i3) {
        super(i3);
        this.f116239f = new Object();
        this.f116240g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m107322X() {
        if (this.f116236b == null) {
            this.f116236b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116237c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107323V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m107323V() {
        if (this.f116238d == null) {
            synchronized (this.f116239f) {
                try {
                    if (this.f116238d == null) {
                        this.f116238d = m107324W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116238d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m107324W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m107325Y() {
        if (this.f116240g) {
            return;
        }
        this.f116240g = true;
        ((PronunciationOuterFragment_GeneratedInjector) mo99920C()).mo99698o((PronunciationOuterFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116237c) {
            return null;
        }
        m107322X();
        return this.f116236b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116236b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107322X();
        m107325Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107322X();
        m107325Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
