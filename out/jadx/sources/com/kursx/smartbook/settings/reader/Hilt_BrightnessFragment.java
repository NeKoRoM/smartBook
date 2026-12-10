package com.kursx.smartbook.settings.reader;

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
public abstract class Hilt_BrightnessFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116369b;

    /* JADX INFO: renamed from: c */
    private boolean f116370c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116371d;

    /* JADX INFO: renamed from: f */
    private final Object f116372f;

    /* JADX INFO: renamed from: g */
    private boolean f116373g;

    Hilt_BrightnessFragment(int i3) {
        super(i3);
        this.f116372f = new Object();
        this.f116373g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m107449S() {
        if (this.f116369b == null) {
            this.f116369b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116370c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107450Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107450Q() {
        if (this.f116371d == null) {
            synchronized (this.f116372f) {
                try {
                    if (this.f116371d == null) {
                        this.f116371d = m107451R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116371d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107451R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107452T() {
        if (this.f116373g) {
            return;
        }
        this.f116373g = true;
        ((BrightnessFragment_GeneratedInjector) mo99920C()).mo99690g((BrightnessFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116370c) {
            return null;
        }
        m107449S();
        return this.f116369b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116369b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107449S();
        m107452T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107449S();
        m107452T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
