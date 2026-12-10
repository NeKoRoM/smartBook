package com.kursx.smartbook.imports;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.ViewModelProvider;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Hilt_BookImportsDialog extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f110589b;

    /* JADX INFO: renamed from: c */
    private boolean f110590c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f110591d;

    /* JADX INFO: renamed from: f */
    private final Object f110592f = new Object();

    /* JADX INFO: renamed from: g */
    private boolean f110593g = false;

    Hilt_BookImportsDialog() {
    }

    /* JADX INFO: renamed from: S */
    private void m103684S() {
        if (this.f110589b == null) {
            this.f110589b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f110590c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m103685Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m103685Q() {
        if (this.f110591d == null) {
            synchronized (this.f110592f) {
                try {
                    if (this.f110591d == null) {
                        this.f110591d = m103686R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f110591d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m103686R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m103687T() {
        if (this.f110593g) {
            return;
        }
        this.f110593g = true;
        ((BookImportsDialog_GeneratedInjector) mo99920C()).mo99696m((BookImportsDialog) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f110590c) {
            return null;
        }
        m103684S();
        return this.f110589b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f110589b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m103684S();
        m103687T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m103684S();
        m103687T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
