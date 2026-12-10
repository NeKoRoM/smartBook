package com.kursx.smartbook.settings.databinding;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentPronunciationInnerBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116067a;

    /* JADX INFO: renamed from: b */
    public final AppBarLayout f116068b;

    /* JADX INFO: renamed from: c */
    public final FragmentContainerView f116069c;

    /* JADX INFO: renamed from: d */
    public final Toolbar f116070d;

    private FragmentPronunciationInnerBinding(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, FragmentContainerView fragmentContainerView, Toolbar toolbar) {
        this.f116067a = constraintLayout;
        this.f116068b = appBarLayout;
        this.f116069c = fragmentContainerView;
        this.f116070d = toolbar;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentPronunciationInnerBinding m107217a(View view) {
        int i3 = R.id.f115378n;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
        if (appBarLayout != null) {
            i3 = R.id.f115379n0;
            FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.m41259a(view, i3);
            if (fragmentContainerView != null) {
                i3 = R.id.f115369j1;
                Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                if (toolbar != null) {
                    return new FragmentPronunciationInnerBinding((ConstraintLayout) view, appBarLayout, fragmentContainerView, toolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f116067a;
    }
}
