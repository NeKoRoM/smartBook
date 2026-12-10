package com.kursx.smartbook.reader.tutors;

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

/* JADX INFO: loaded from: classes6.dex */
public abstract class Hilt_TutorsFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f114125b;

    /* JADX INFO: renamed from: c */
    private boolean f114126c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f114127d;

    /* JADX INFO: renamed from: f */
    private final Object f114128f;

    /* JADX INFO: renamed from: g */
    private boolean f114129g;

    Hilt_TutorsFragment(int i3) {
        super(i3);
        this.f114128f = new Object();
        this.f114129g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m105892S() {
        if (this.f114125b == null) {
            this.f114125b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f114126c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m105893Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m105893Q() {
        if (this.f114127d == null) {
            synchronized (this.f114128f) {
                try {
                    if (this.f114127d == null) {
                        this.f114127d = m105894R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f114127d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m105894R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m105895T() {
        if (this.f114129g) {
            return;
        }
        this.f114129g = true;
        ((TutorsFragment_GeneratedInjector) mo99920C()).mo99661I((TutorsFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f114126c) {
            return null;
        }
        m105892S();
        return this.f114125b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f114125b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m105892S();
        m105895T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m105892S();
        m105895T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
