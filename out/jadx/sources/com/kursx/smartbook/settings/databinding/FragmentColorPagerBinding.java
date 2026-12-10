package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes5.dex */
public final class FragmentColorPagerBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final LinearLayout f116032a;

    /* JADX INFO: renamed from: b */
    public final ViewPager2 f116033b;

    /* JADX INFO: renamed from: c */
    public final TabLayout f116034c;

    private FragmentColorPagerBinding(LinearLayout linearLayout, ViewPager2 viewPager2, TabLayout tabLayout) {
        this.f116032a = linearLayout;
        this.f116033b = viewPager2;
        this.f116034c = tabLayout;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentColorPagerBinding m107199a(View view) {
        int i3 = R.id.f115359g0;
        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.m41259a(view, i3);
        if (viewPager2 != null) {
            i3 = R.id.f115360g1;
            TabLayout tabLayout = (TabLayout) ViewBindings.m41259a(view, i3);
            if (tabLayout != null) {
                return new FragmentColorPagerBinding((LinearLayout) view, viewPager2, tabLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f116032a;
    }
}
