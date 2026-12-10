package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes11.dex */
public final class FragmentExtendedSettingsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f116038a;

    /* JADX INFO: renamed from: b */
    public final AppBarLayout f116039b;

    /* JADX INFO: renamed from: c */
    public final LinearLayout f116040c;

    /* JADX INFO: renamed from: d */
    public final FrameLayout f116041d;

    /* JADX INFO: renamed from: e */
    public final DropDown f116042e;

    /* JADX INFO: renamed from: f */
    public final DropDown f116043f;

    /* JADX INFO: renamed from: g */
    public final RecyclerView f116044g;

    /* JADX INFO: renamed from: h */
    public final Toolbar f116045h;

    private FragmentExtendedSettingsBinding(ConstraintLayout constraintLayout, AppBarLayout appBarLayout, LinearLayout linearLayout, FrameLayout frameLayout, DropDown dropDown, DropDown dropDown2, RecyclerView recyclerView, Toolbar toolbar) {
        this.f116038a = constraintLayout;
        this.f116039b = appBarLayout;
        this.f116040c = linearLayout;
        this.f116041d = frameLayout;
        this.f116042e = dropDown;
        this.f116043f = dropDown2;
        this.f116044g = recyclerView;
        this.f116045h = toolbar;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentExtendedSettingsBinding m107204a(View view) {
        int i3 = R.id.f115378n;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
        if (appBarLayout != null) {
            i3 = R.id.f115398x;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
            if (linearLayout != null) {
                i3 = R.id.f115356f0;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.m41259a(view, i3);
                if (frameLayout != null) {
                    i3 = R.id.f115395v0;
                    DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
                    if (dropDown != null) {
                        i3 = R.id.f115401y0;
                        DropDown dropDown2 = (DropDown) ViewBindings.m41259a(view, i3);
                        if (dropDown2 != null) {
                            i3 = R.id.f115319P0;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                            if (recyclerView != null) {
                                i3 = R.id.f115369j1;
                                Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                                if (toolbar != null) {
                                    return new FragmentExtendedSettingsBinding((ConstraintLayout) view, appBarLayout, linearLayout, frameLayout, dropDown, dropDown2, recyclerView, toolbar);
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
        return this.f116038a;
    }
}
