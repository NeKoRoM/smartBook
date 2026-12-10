package com.yandex.mobile.ads.impl;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class st1 {
    /* JADX INFO: renamed from: a */
    public static final float m140870a(@NotNull ot1 ot1Var, @NotNull RectF view, @NotNull RectF image) {
        Intrinsics.m151744j(ot1Var, "<this>");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(image, "image");
        float fHeight = view.height();
        float fWidth = view.width();
        float fHeight2 = image.height();
        float fWidth2 = image.width();
        if (fHeight == 0.0f || fWidth == 0.0f || fHeight2 == 0.0f || fWidth2 == 0.0f) {
            return Float.MAX_VALUE;
        }
        float fMin = Math.min(1.0f, fWidth2 / fHeight2 > fWidth / fHeight ? fHeight / fHeight2 : fWidth / fWidth2);
        if (fWidth < ((int) (ot1Var.m139538c() * fMin)) || fHeight < ((int) (ot1Var.m139537b() * fMin))) {
            return Float.MAX_VALUE;
        }
        return Math.abs(fHeight - (ot1Var.m139537b() * fMin)) + Math.abs(fWidth - (ot1Var.m139538c() * fMin));
    }
}
