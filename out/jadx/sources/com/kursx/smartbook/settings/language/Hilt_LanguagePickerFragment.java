package com.kursx.smartbook.settings.language;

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
public abstract class Hilt_LanguagePickerFragment extends Fragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116165b;

    /* JADX INFO: renamed from: c */
    private boolean f116166c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116167d;

    /* JADX INFO: renamed from: f */
    private final Object f116168f = new Object();

    /* JADX INFO: renamed from: g */
    private boolean f116169g = false;

    Hilt_LanguagePickerFragment() {
    }

    /* JADX INFO: renamed from: S */
    private void m107264S() {
        if (this.f116165b == null) {
            this.f116165b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116166c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107265Q().mo99920C();
    }

    /* JADX INFO: renamed from: Q */
    public final FragmentComponentManager m107265Q() {
        if (this.f116167d == null) {
            synchronized (this.f116168f) {
                try {
                    if (this.f116167d == null) {
                        this.f116167d = m107266R();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116167d;
    }

    /* JADX INFO: renamed from: R */
    protected FragmentComponentManager m107266R() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: T */
    protected void m107267T() {
        if (this.f116169g) {
            return;
        }
        this.f116169g = true;
        ((LanguagePickerFragment_GeneratedInjector) mo99920C()).mo99678Z((LanguagePickerFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116166c) {
            return null;
        }
        m107264S();
        return this.f116165b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116165b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107264S();
        m107267T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107264S();
        m107267T();
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
