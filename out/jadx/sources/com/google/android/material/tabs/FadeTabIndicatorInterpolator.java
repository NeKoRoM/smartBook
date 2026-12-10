package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;

/* JADX INFO: loaded from: classes.dex */
class FadeTabIndicatorInterpolator extends TabIndicatorInterpolator {
    FadeTabIndicatorInterpolator() {
    }

    @Override // com.google.android.material.tabs.TabIndicatorInterpolator
    /* JADX INFO: renamed from: d */
    void mo78058d(TabLayout tabLayout, View view, View view2, float f3, Drawable drawable) {
        if (f3 >= 0.5f) {
            view = view2;
        }
        RectF rectFM78059a = TabIndicatorInterpolator.m78059a(tabLayout, view);
        float fM74722b = f3 < 0.5f ? AnimationUtils.m74722b(1.0f, 0.0f, 0.0f, 0.5f, f3) : AnimationUtils.m74722b(0.0f, 1.0f, 0.5f, 1.0f, f3);
        drawable.setBounds((int) rectFM78059a.left, drawable.getBounds().top, (int) rectFM78059a.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fM74722b * 255.0f));
    }
}
