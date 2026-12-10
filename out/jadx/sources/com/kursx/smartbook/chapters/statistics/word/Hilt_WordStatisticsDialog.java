package com.kursx.smartbook.chapters.statistics.word;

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
public abstract class Hilt_WordStatisticsDialog extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f106912b;

    /* JADX INFO: renamed from: c */
    private boolean f106913c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f106914d;

    /* JADX INFO: renamed from: f */
    private final Object f106915f;

    /* JADX INFO: renamed from: g */
    private boolean f106916g;

    Hilt_WordStatisticsDialog(int i3) {
        super(i3);
        this.f106915f = new Object();
        this.f106916g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m100906X() {
        if (this.f106912b == null) {
            this.f106912b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f106913c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m100907V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m100907V() {
        if (this.f106914d == null) {
            synchronized (this.f106915f) {
                try {
                    if (this.f106914d == null) {
                        this.f106914d = m100908W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f106914d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m100908W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m100909Y() {
        if (this.f106916g) {
            return;
        }
        this.f106916g = true;
        ((WordStatisticsDialog_GeneratedInjector) mo99920C()).mo99675W((WordStatisticsDialog) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f106913c) {
            return null;
        }
        m100906X();
        return this.f106912b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f106912b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m100906X();
        m100909Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m100906X();
        m100909Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
