package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class j31 {
    /* JADX INFO: renamed from: a */
    public static long m137680a(@NotNull C21976l7 adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        EnumC21747hq enumC21747hqM138425n = adResponse.m138425n();
        Long lM138432u = adResponse.m138432u();
        if (lM138432u == null) {
            lM138432u = enumC21747hqM138425n == EnumC21747hq.f153293f ? Long.valueOf(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) : 0L;
        }
        return lM138432u.longValue();
    }
}
