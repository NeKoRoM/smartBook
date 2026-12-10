package com.bytedance.sdk.component.adexpress.AlY;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.AlY.tN */
/* JADX INFO: loaded from: classes3.dex */
public class C5977tN {
    public static Drawable YFl(Context context, int i3, int i4, int i5) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i3, i4);
        }
        gradientDrawable.setColor(i5);
        return gradientDrawable;
    }

    public static Drawable YFl(Context context, com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW dsw) {
        if (context == null || dsw == null) {
            return null;
        }
        return YFl(context, (int) qsH.YFl(context, dsw.m57111lG()), dsw.rkt(), dsw.dXO());
    }
}
