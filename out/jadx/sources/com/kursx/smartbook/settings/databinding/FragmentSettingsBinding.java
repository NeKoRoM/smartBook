package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentSettingsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116079a;

    /* JADX INFO: renamed from: b */
    public final LinearLayout f116080b;

    /* JADX INFO: renamed from: c */
    public final AppBarLayout f116081c;

    /* JADX INFO: renamed from: d */
    public final FragmentContainerView f116082d;

    /* JADX INFO: renamed from: e */
    public final SwitchCompat f116083e;

    /* JADX INFO: renamed from: f */
    public final View f116084f;

    /* JADX INFO: renamed from: g */
    public final FragmentContainerView f116085g;

    /* JADX INFO: renamed from: h */
    public final TextView f116086h;

    /* JADX INFO: renamed from: i */
    public final RecyclerView f116087i;

    /* JADX INFO: renamed from: j */
    public final Toolbar f116088j;

    /* JADX INFO: renamed from: k */
    public final DropDown f116089k;

    private FragmentSettingsBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, AppBarLayout appBarLayout, FragmentContainerView fragmentContainerView, SwitchCompat switchCompat, View view, FragmentContainerView fragmentContainerView2, TextView textView, RecyclerView recyclerView, Toolbar toolbar, DropDown dropDown) {
        this.f116079a = constraintLayout;
        this.f116080b = linearLayout;
        this.f116081c = appBarLayout;
        this.f116082d = fragmentContainerView;
        this.f116083e = switchCompat;
        this.f116084f = view;
        this.f116085g = fragmentContainerView2;
        this.f116086h = textView;
        this.f116087i = recyclerView;
        this.f116088j = toolbar;
        this.f116089k = dropDown;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentSettingsBinding m107222a(View view) {
        View viewM41259a;
        int i3 = R.id.f115376m;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
        if (linearLayout != null) {
            i3 = R.id.f115378n;
            AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
            if (appBarLayout != null) {
                i3 = R.id.f115300G;
                FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.m41259a(view, i3);
                if (fragmentContainerView != null) {
                    i3 = R.id.f115350d0;
                    SwitchCompat switchCompat = (SwitchCompat) ViewBindings.m41259a(view, i3);
                    if (switchCompat != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f115353e0))) != null) {
                        i3 = R.id.f115356f0;
                        FragmentContainerView fragmentContainerView2 = (FragmentContainerView) ViewBindings.m41259a(view, i3);
                        if (fragmentContainerView2 != null) {
                            i3 = R.id.f115374l0;
                            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView != null) {
                                i3 = R.id.f115354e1;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                                if (recyclerView != null) {
                                    i3 = R.id.f115369j1;
                                    Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                                    if (toolbar != null) {
                                        i3 = R.id.f115375l1;
                                        DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
                                        if (dropDown != null) {
                                            return new FragmentSettingsBinding((ConstraintLayout) view, linearLayout, appBarLayout, fragmentContainerView, switchCompat, viewM41259a, fragmentContainerView2, textView, recyclerView, toolbar, dropDown);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f116079a;
    }
}
