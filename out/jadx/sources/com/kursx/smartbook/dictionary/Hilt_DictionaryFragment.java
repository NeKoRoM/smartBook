package com.kursx.smartbook.dictionary;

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
public abstract class Hilt_DictionaryFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f108614b;

    /* JADX INFO: renamed from: c */
    private boolean f108615c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f108616d;

    /* JADX INFO: renamed from: f */
    private final Object f108617f;

    /* JADX INFO: renamed from: g */
    private boolean f108618g;

    Hilt_DictionaryFragment(int i3) {
        super(i3);
        this.f108617f = new Object();
        this.f108618g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m102231S() {
        if (this.f108614b == null) {
            this.f108614b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f108615c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m102232Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m102232Q() {
        if (this.f108616d == null) {
            synchronized (this.f108617f) {
                try {
                    if (this.f108616d == null) {
                        this.f108616d = m102233R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f108616d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m102233R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m102234T() {
        if (this.f108618g) {
            return;
        }
        this.f108618g = true;
        ((DictionaryFragment_GeneratedInjector) mo99920C()).mo99662J((DictionaryFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f108615c) {
            return null;
        }
        m102231S();
        return this.f108614b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f108614b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m102231S();
        m102234T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m102231S();
        m102234T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
