package com.kursx.smartbook.home.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.kursx.smartbook.home.R;

/* JADX INFO: loaded from: classes10.dex */
public final class FragmentHomeBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f109938a;

    /* JADX INFO: renamed from: b */
    public final AppBarLayout f109939b;

    /* JADX INFO: renamed from: c */
    public final FrameLayout f109940c;

    /* JADX INFO: renamed from: d */
    public final RecyclerView f109941d;

    /* JADX INFO: renamed from: e */
    public final Toolbar f109942e;

    private FragmentHomeBinding(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, FrameLayout frameLayout, RecyclerView recyclerView, Toolbar toolbar) {
        this.f109938a = constraintLayout;
        this.f109939b = appBarLayout;
        this.f109940c = frameLayout;
        this.f109941d = recyclerView;
        this.f109942e = toolbar;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentHomeBinding m103245a(View view) {
        int i3 = R.id.f109747d;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
        if (appBarLayout != null) {
            i3 = R.id.f109758o;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
            if (frameLayout != null) {
                i3 = R.id.f109725D;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                if (recyclerView != null) {
                    i3 = R.id.f109738Q;
                    Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                    if (toolbar != null) {
                        return new FragmentHomeBinding((ConstraintLayout) view, appBarLayout, frameLayout, recyclerView, toolbar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f109938a;
    }
}
