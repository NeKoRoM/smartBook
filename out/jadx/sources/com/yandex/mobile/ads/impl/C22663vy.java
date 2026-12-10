package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.util.TypedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vy */
/* JADX INFO: loaded from: classes5.dex */
public final class C22663vy {
    /* JADX INFO: renamed from: a */
    public static int m142267a(@NotNull Context context, float f3) {
        Intrinsics.m151744j(context, "context");
        return MathKt.m151831d(TypedValue.applyDimension(1, f3, context.getResources().getDisplayMetrics()));
    }
}
