package com.kursx.smartbook.offline;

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
public abstract class Hilt_OfflineLoaderDialog extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f111573b;

    /* JADX INFO: renamed from: c */
    private boolean f111574c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f111575d;

    /* JADX INFO: renamed from: f */
    private final Object f111576f;

    /* JADX INFO: renamed from: g */
    private boolean f111577g;

    Hilt_OfflineLoaderDialog(int i3) {
        super(i3);
        this.f111576f = new Object();
        this.f111577g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m104229X() {
        if (this.f111573b == null) {
            this.f111573b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f111574c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m104230V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m104230V() {
        if (this.f111575d == null) {
            synchronized (this.f111576f) {
                try {
                    if (this.f111575d == null) {
                        this.f111575d = m104231W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f111575d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m104231W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m104232Y() {
        if (this.f111577g) {
            return;
        }
        this.f111577g = true;
        ((OfflineLoaderDialog_GeneratedInjector) mo99920C()).mo99674V((OfflineLoaderDialog) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f111574c) {
            return null;
        }
        m104229X();
        return this.f111573b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f111573b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m104229X();
        m104232Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m104229X();
        m104232Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
