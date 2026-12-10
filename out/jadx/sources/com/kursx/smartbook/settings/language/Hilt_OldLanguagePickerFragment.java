package com.kursx.smartbook.settings.language;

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

/* JADX INFO: loaded from: classes10.dex */
public abstract class Hilt_OldLanguagePickerFragment extends BottomSheetDialogFragment implements GeneratedComponentManagerHolder {

    /* JADX INFO: renamed from: b */
    private ContextWrapper f116170b;

    /* JADX INFO: renamed from: c */
    private boolean f116171c;

    /* JADX INFO: renamed from: d */
    private volatile FragmentComponentManager f116172d;

    /* JADX INFO: renamed from: f */
    private final Object f116173f;

    /* JADX INFO: renamed from: g */
    private boolean f116174g;

    Hilt_OldLanguagePickerFragment(int i3) {
        super(i3);
        this.f116173f = new Object();
        this.f116174g = false;
    }

    /* JADX INFO: renamed from: X */
    private void m107268X() {
        if (this.f116170b == null) {
            this.f116170b = FragmentComponentManager.m143755b(super.getContext(), this);
            this.f116171c = FragmentGetContextFix.m143730a(super.getContext());
        }
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public final Object mo99920C() {
        return m107269V().mo99920C();
    }

    /* JADX INFO: renamed from: V */
    public final FragmentComponentManager m107269V() {
        if (this.f116172d == null) {
            synchronized (this.f116173f) {
                try {
                    if (this.f116172d == null) {
                        this.f116172d = m107270W();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f116172d;
    }

    /* JADX INFO: renamed from: W */
    protected FragmentComponentManager m107270W() {
        return new FragmentComponentManager(this);
    }

    /* JADX INFO: renamed from: Y */
    protected void m107271Y() {
        if (this.f116174g) {
            return;
        }
        this.f116174g = true;
        ((OldLanguagePickerFragment_GeneratedInjector) mo99920C()).mo99657E((OldLanguagePickerFragment) UnsafeCasts.m143789a(this));
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.f116171c) {
            return null;
        }
        m107268X();
        return this.f116170b;
    }

    @Override // androidx.fragment.app.Fragment, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return DefaultViewModelFactories.m143735b(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f116170b;
        Preconditions.m143788c(contextWrapper == null || FragmentComponentManager.m143757d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        m107268X();
        m107271Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        m107268X();
        m107271Y();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.m143756c(layoutInflaterOnGetLayoutInflater, this));
    }
}
