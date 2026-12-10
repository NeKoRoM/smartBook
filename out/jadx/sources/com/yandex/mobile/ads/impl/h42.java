package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h42 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m136898a(long j3, @NotNull e52 adPodInfo, @NotNull v32 videoAd) {
        Intrinsics.m151744j(adPodInfo, "adPodInfo");
        Intrinsics.m151744j(videoAd, "videoAd");
        int iM135698a = adPodInfo.m135698a();
        String strM141880g = videoAd.m141880g();
        if (strM141880g == null) {
            strM141880g = String.valueOf(oe0.m139413a());
        }
        return "ad_break_#" + j3 + "|position_" + iM135698a + "|video_ad_#" + strM141880g;
    }
}
