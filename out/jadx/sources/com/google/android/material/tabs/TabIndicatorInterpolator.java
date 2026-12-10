package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes2.dex */
class TabIndicatorInterpolator {
    TabIndicatorInterpolator() {
    }

    /* JADX INFO: renamed from: a */
    static RectF m78059a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        return (tabLayout.m78089D() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m78060b((TabLayout.TabView) view, 24);
    }

    /* JADX INFO: renamed from: b */
    static RectF m78060b(TabLayout.TabView tabView, int i3) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int iM77042g = (int) ViewUtils.m77042g(tabView.getContext(), i3);
        if (contentWidth < iM77042g) {
            contentWidth = iM77042g;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i4 = contentWidth / 2;
        return new RectF(left - i4, top - (contentHeight / 2), i4 + left, top + (left / 2));
    }

    /* JADX INFO: renamed from: c */
    void m78061c(TabLayout tabLayout, View view, Drawable drawable) {
        RectF rectFM78059a = m78059a(tabLayout, view);
        drawable.setBounds((int) rectFM78059a.left, drawable.getBounds().top, (int) rectFM78059a.right, drawable.getBounds().bottom);
    }

    /* JADX INFO: renamed from: d */
    void mo78058d(TabLayout tabLayout, View view, View view2, float f3, Drawable drawable) {
        RectF rectFM78059a = m78059a(tabLayout, view);
        RectF rectFM78059a2 = m78059a(tabLayout, view2);
        drawable.setBounds(AnimationUtils.m74723c((int) rectFM78059a.left, (int) rectFM78059a2.left, f3), drawable.getBounds().top, AnimationUtils.m74723c((int) rectFM78059a.right, (int) rectFM78059a2.right, f3), drawable.getBounds().bottom);
    }
}
