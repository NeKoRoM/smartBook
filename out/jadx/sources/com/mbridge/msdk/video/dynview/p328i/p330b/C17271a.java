package com.mbridge.msdk.video.dynview.p328i.p330b;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.mbridge.msdk.foundation.tools.C16494ak;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.i.b.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C17271a {
    /* JADX INFO: renamed from: a */
    public static void m115226a(View view, float f3, float f4, String str, String[] strArr, GradientDrawable.Orientation orientation) {
        if (view == null || strArr == null) {
            return;
        }
        int[] iArr = new int[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            iArr[i3] = Color.parseColor(strArr[i3]);
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(C16494ak.m113019a(view.getContext(), f4));
        gradientDrawable.setStroke(C16494ak.m113019a(view.getContext(), f3), Color.parseColor(str));
        view.setBackground(gradientDrawable);
    }
}
