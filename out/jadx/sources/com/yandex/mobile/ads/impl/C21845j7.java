package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j7 */
/* JADX INFO: loaded from: classes6.dex */
public final class C21845j7 {
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final RelativeLayout.LayoutParams m137691a(@NotNull Context context, @Nullable C21976l7<?> c21976l7) {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.m151744j(context, "context");
        if (c21976l7 != null) {
            layoutParams = new RelativeLayout.LayoutParams(w92.m142364a(context, c21976l7.m138429r()), w92.m142364a(context, c21976l7.m138414c()));
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.addRule(13);
        return layoutParams;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static RelativeLayout.LayoutParams m137692a(@NotNull Context context, @Nullable ms1 ms1Var) {
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.m151744j(context, "context");
        if (ms1Var != null) {
            layoutParams = new RelativeLayout.LayoutParams(w92.m142364a(context, ms1Var.mo138967c(context)), w92.m142364a(context, ms1Var.mo138964a(context)));
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams.addRule(13);
        return layoutParams;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x004b  */
    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final RelativeLayout.LayoutParams m137693a(@NotNull Context context, @NotNull o90 anchorView) {
        boolean z2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(anchorView, "anchorView");
        int iM142364a = w92.m142364a(context, 25.0f);
        int iM142364a2 = w92.m142364a(context, 64.0f);
        int i3 = iM142364a2 >> 1;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM142364a2, iM142364a2);
        layoutParams.addRule(7, anchorView.getId());
        layoutParams.addRule(6, anchorView.getId());
        ViewGroup.LayoutParams layoutParams2 = anchorView.getLayoutParams();
        int i4 = layoutParams2.width;
        boolean z3 = true;
        if (i4 != -1) {
            int i5 = i4 + iM142364a;
            Intrinsics.m151744j(context, "context");
            if (i5 >= context.getResources().getDisplayMetrics().widthPixels) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        int i6 = layoutParams2.height;
        if (i6 != -1) {
            int i7 = i6 + iM142364a;
            Intrinsics.m151744j(context, "context");
            if (i7 < context.getResources().getDisplayMetrics().heightPixels) {
                z3 = false;
            }
        }
        int i8 = (iM142364a >> 1) - ((iM142364a2 - iM142364a) / 2);
        if (!z2 && !z3) {
            i8 = -i3;
        }
        layoutParams.setMargins(0, i8, i8, 0);
        return layoutParams;
    }
}
