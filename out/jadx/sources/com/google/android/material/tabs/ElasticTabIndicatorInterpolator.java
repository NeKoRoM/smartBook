package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.animation.AnimationUtils;

/* JADX INFO: loaded from: classes8.dex */
class ElasticTabIndicatorInterpolator extends TabIndicatorInterpolator {
    ElasticTabIndicatorInterpolator() {
    }

    /* JADX INFO: renamed from: e */
    private static float m78056e(float f3) {
        return (float) (1.0d - Math.cos((((double) f3) * 3.141592653589793d) / 2.0d));
    }

    /* JADX INFO: renamed from: f */
    private static float m78057f(float f3) {
        return (float) Math.sin((((double) f3) * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.TabIndicatorInterpolator
    /* JADX INFO: renamed from: d */
    void mo78058d(TabLayout tabLayout, View view, View view2, float f3, Drawable drawable) {
        float fM78057f;
        float fM78056e;
        RectF rectFM78059a = TabIndicatorInterpolator.m78059a(tabLayout, view);
        RectF rectFM78059a2 = TabIndicatorInterpolator.m78059a(tabLayout, view2);
        if (rectFM78059a.left < rectFM78059a2.left) {
            fM78057f = m78056e(f3);
            fM78056e = m78057f(f3);
        } else {
            fM78057f = m78057f(f3);
            fM78056e = m78056e(f3);
        }
        drawable.setBounds(AnimationUtils.m74723c((int) rectFM78059a.left, (int) rectFM78059a2.left, fM78057f), drawable.getBounds().top, AnimationUtils.m74723c((int) rectFM78059a.right, (int) rectFM78059a2.right, fM78056e), drawable.getBounds().bottom);
    }
}
