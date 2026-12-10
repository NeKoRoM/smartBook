package com.kursx.smartbook.settings.reader.fonts;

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
public abstract class Hilt_FontPickerFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116573b;

    /* JADX INFO: renamed from: c */
    private boolean f116574c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116575d;

    /* JADX INFO: renamed from: f */
    private final Object f116576f;

    /* JADX INFO: renamed from: g */
    private boolean f116577g;

    Hilt_FontPickerFragment(int i3) {
        super(i3);
        this.f116576f = new Object();
        this.f116577g = false;
    }

    /* JADX INFO: renamed from: S */
    private void m107719S() {
        if (this.f116573b == null) {
            this.f116573b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116574c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107720Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107720Q() {
        if (this.f116575d == null) {
            synchronized (this.f116576f) {
                try {
                    if (this.f116575d == null) {
                        this.f116575d = m107721R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116575d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107721R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107722T() {
        if (this.f116577g) {
            return;
        }
        this.f116577g = true;
        ((FontPickerFragment_GeneratedInjector) mo99920C()).mo99684c0((FontPickerFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116574c) {
            return null;
        }
        m107719S();
        return this.f116573b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116573b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107719S();
        m107722T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107719S();
        m107722T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
