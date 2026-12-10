package com.kursx.smartbook.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.kursx.smartbook.R;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentMainHostBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f107626a;

    /* JADX INFO: renamed from: b */
    public final View f107627b;

    /* JADX INFO: renamed from: c */
    public final BottomNavigationView f107628c;

    /* JADX INFO: renamed from: d */
    public final FragmentContainerView f107629d;

    /* JADX INFO: renamed from: e */
    public final View f107630e;

    private FragmentMainHostBinding(ConstraintLayout constraintLayout, View view, BottomNavigationView bottomNavigationView, FragmentContainerView fragmentContainerView, View view2) {
        this.f107626a = constraintLayout;
        this.f107627b = view;
        this.f107628c = bottomNavigationView;
        this.f107629d = fragmentContainerView;
        this.f107630e = view2;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentMainHostBinding m101335a(View view) {
        View viewM41259a;
        int i3 = R.id.f105571e;
        View viewM41259a2 = ViewBindings.m41259a(view, i3);
        if (viewM41259a2 != null) {
            i3 = R.id.f105572f;
            BottomNavigationView bottomNavigationView = (BottomNavigationView) ViewBindings.m41259a(view, i3);
            if (bottomNavigationView != null) {
                i3 = R.id.f105578l;
                FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.m41259a(view, i3);
                if (fragmentContainerView != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f105579m))) != null) {
                    return new FragmentMainHostBinding((ConstraintLayout) view, viewM41259a2, bottomNavigationView, fragmentContainerView, viewM41259a);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f107626a;
    }
}
