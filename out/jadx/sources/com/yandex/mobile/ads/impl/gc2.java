package com.yandex.mobile.ads.impl;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class gc2 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Rect m136668a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        Rect rect = new Rect();
        try {
            view.getWindowVisibleDisplayFrame(rect);
        } catch (NullPointerException unused) {
        }
        int[] iArr = {i, i};
        view.getRootView().getLocationOnScreen(iArr);
        int i3 = -iArr[0];
        int i4 = -iArr[1];
        rect.offset(i3, i4);
        return rect;
    }
}
