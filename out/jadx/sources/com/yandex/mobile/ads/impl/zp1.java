package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class zp1 implements iz1 {
    @Override // com.yandex.mobile.ads.impl.iz1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final hz1 mo137631a(@NotNull dy0 noticeTrackingManager, @NotNull ii1 renderTrackingManager, @NotNull pg0 indicatorManager, @NotNull ib1 phoneStateTracker) {
        Intrinsics.m151744j(noticeTrackingManager, "noticeTrackingManager");
        Intrinsics.m151744j(renderTrackingManager, "renderTrackingManager");
        Intrinsics.m151744j(indicatorManager, "indicatorManager");
        Intrinsics.m151744j(phoneStateTracker, "phoneStateTracker");
        return new yp1(noticeTrackingManager, renderTrackingManager, indicatorManager, phoneStateTracker);
    }
}
