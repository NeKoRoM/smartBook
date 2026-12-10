package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.appbar.AppBarLayout;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes12.dex */
public final class FragmentBookSettingsBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f116020a;

    /* JADX INFO: renamed from: b */
    public final AppBarLayout f116021b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView f116022c;

    /* JADX INFO: renamed from: d */
    public final Toolbar f116023d;

    private FragmentBookSettingsBinding(LinearLayout linearLayout, AppBarLayout appBarLayout, RecyclerView recyclerView, Toolbar toolbar) {
        this.f116020a = linearLayout;
        this.f116021b = appBarLayout;
        this.f116022c = recyclerView;
        this.f116023d = toolbar;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentBookSettingsBinding m107193a(View view) {
        int i3 = R.id.f115378n;
        AppBarLayout appBarLayout = (AppBarLayout) ViewBindings.m41259a(view, i3);
        if (appBarLayout != null) {
            i3 = R.id.f115319P0;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
            if (recyclerView != null) {
                i3 = R.id.f115369j1;
                Toolbar toolbar = (Toolbar) ViewBindings.m41259a(view, i3);
                if (toolbar != null) {
                    return new FragmentBookSettingsBinding((LinearLayout) view, appBarLayout, recyclerView, toolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f116020a;
    }
}
