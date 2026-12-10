package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jp */
/* JADX INFO: loaded from: classes12.dex */
public final class C21880jp implements InterfaceC22004lh {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22004lh
    /* JADX INFO: renamed from: a */
    public final int mo134035a(@NotNull Context context, int i3, @NotNull n91 orientation) {
        int iC;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(orientation, "orientation");
        float fG = RangesKt.m151906g(100.0f, w92.m142366a(context, orientation) * 0.15f);
        if (i3 > 655) {
            iC = MathKt.m151830c((((double) i3) / 728.0d) * 90.0d);
        } else if (i3 > 632) {
            iC = 81;
        } else if (i3 > 526) {
            iC = MathKt.m151830c((((double) i3) / 468.0d) * 60.0d);
        } else {
            iC = i3 > 432 ? 68 : MathKt.m151830c((((double) i3) / 320.0d) * 50.0d);
        }
        return RangesKt.m151903d(RangesKt.m151907h(iC, (int) fG), 50);
    }
}
