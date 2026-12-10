package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class gh1 implements InterfaceC22004lh {
    @Override // com.yandex.mobile.ads.impl.InterfaceC22004lh
    /* JADX INFO: renamed from: a */
    public final int mo134035a(@NotNull Context context, int i3, @NotNull n91 orientation) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(orientation, "orientation");
        return MathKt.m151831d(RangesKt.m151902c(RangesKt.m151906g((i3 * 50.0f) / 320.0f, RangesKt.m151906g(100.0f, w92.m142366a(context, orientation) * 0.15f)), 50.0f));
    }
}
